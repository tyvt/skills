#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""OpenViking 错误记忆「当场标记 + 每周修正队列」工具.

子命令:
  mark       发现召回记忆错误时当场调用: 快照原文 -> 入队(reserved) -> 改 frontmatter -> pending
  list       列出队列条目(可按 --status 过滤)
  process    每周处理 pending: 自愈 -> 哈希校验 -> delete/overwrite -> 回读 -> 计数 + 清 pending
  restore    从快照回滚某条(置 restored, 不再被 process 处理)
  requeue    将 restored/failed 条目显式改回 pending
  stats      队列状态分布

设计约束(来自 plan_review 审核通过版 v4):
  - body_sha256 只对「去除 frontmatter 后的正文」计算(mark 改 frontmatter 不影响校验)
  - 删除/覆盖前把完整原文+原 frontmatter 落快照, OV 侧删除不受 git 管理, 这是唯一回滚依据
  - mark 严格顺序: 快照 -> 算哈希 -> 入队 reserved -> 写 OV -> 回读校验 -> pending
  - 队列 JSONL: 新增 append, 更新走唯一临时文件原子替换; 文件锁防并发坏行
  - process 启动做自愈扫描(correction_pending 元数据 vs 队列), 冲突 refuse 不覆盖
  - 只处理 viking://user/default/memories 域下的单文件 .md, 禁目录/递归
仅通过 `ov` CLI 子进程访问 OpenViking(与 memory_audit.py 同通道)。缓存落工作区外。
"""

import argparse
import contextlib
import datetime as dt
import hashlib
import json
import os
import re
import subprocess
import sys
import tempfile
import uuid
from pathlib import Path

MEM_ROOT = "viking://user/default/memories"
CACHE_DIR = Path(os.path.expanduser("~")) / ".dsh" / "cache" / "memory-correction"
QUEUE = CACHE_DIR / "queue.jsonl"
SNAP_DIR = CACHE_DIR / "snapshots"
AUDIT_LOG = CACHE_DIR / "audit.jsonl"
FM_FIELDS = ("correction_pending", "correction_verdict", "correction_queued_at", "correction_note")
FM_RE = re.compile(r"\A---\s*\n(.*?)\n---\s*\n?", re.S)
ACTIVE_STATUSES = {"reserved", "pending"}
DONE_STATUSES = {"done", "failed", "refuse", "restored"}

# 平台文件锁
try:
    import fcntl  # noqa: F401
    _LOCK_MOD = "fcntl"
except ImportError:  # Windows
    try:
        import msvcrt  # noqa: F401
        _LOCK_MOD = "msvcrt"
    except ImportError:
        _LOCK_MOD = None


def now_iso():
    return dt.datetime.now(dt.timezone(dt.timedelta(hours=8))).replace(microsecond=0).isoformat()


# ------------------------------ ov CLI 通道 ------------------------------

def ov_json(args):
    cmd = ["ov"] + args + ["--output", "json"]
    try:
        p = subprocess.run(cmd, capture_output=True, text=True, encoding="utf-8", timeout=120)
    except FileNotFoundError:
        print("ERROR: ov CLI 不在 PATH", file=sys.stderr)
        return None
    except subprocess.TimeoutExpired:
        print(f"ERROR: ov 超时: {' '.join(cmd[:3])}", file=sys.stderr)
        return None
    if p.returncode != 0:
        print(f"ERROR: ov 失败(rc={p.returncode}): {p.stderr[:200]}", file=sys.stderr)
        return None
    for line in p.stdout.splitlines():
        line = line.strip()
        if line.startswith("{"):
            try:
                return json.loads(line)
            except json.JSONDecodeError:
                continue
    return None


def ov_text(args):
    try:
        p = subprocess.run(["ov"] + args, capture_output=True, text=True, encoding="utf-8", timeout=120)
    except Exception as e:
        print(f"ERROR: ov 调用异常: {e}", file=sys.stderr)
        return None
    if p.returncode != 0:
        return None
    lines = p.stdout.splitlines()
    if lines and lines[0].strip().startswith("cmd:"):
        lines = lines[1:]
    return "\n".join(lines)


def read_full(uri):
    return ov_text(["read", uri, "--offset", "0", "--limit", "-1"])


def write_full(uri, content):
    """经 --from-file 写, 中文/特殊字符不经命令行转义."""
    fd, tmp = tempfile.mkstemp(suffix=".md", dir=str(CACHE_DIR))
    try:
        with os.fdopen(fd, "w", encoding="utf-8") as f:
            f.write(content)
        ov_json(["write", uri, "--from-file", tmp, "--wait"])
    finally:
        with contextlib.suppress(OSError):
            os.unlink(tmp)
    # 以回读为准判定成功(embedding 阶段可能报错但正文已落盘)
    return read_full(uri)


# ------------------------------ frontmatter / 哈希 ------------------------------

def parse_frontmatter(text):
    m = FM_RE.match(text or "")
    if not m:
        return {}, text or ""
    fm = {}
    for line in m.group(1).splitlines():
        if ":" in line:
            k, v = line.split(":", 1)
            fm[k.strip()] = v.strip()
    return fm, text[m.end():]


def build_frontmatter(existing, updates, drop=()):
    merged = dict(existing)
    for k in drop:
        merged.pop(k, None)
    merged.update(updates)
    lines = ["---"]
    for k, v in merged.items():
        lines.append(f"{k}: {v}")
    lines.append("---")
    return "\n".join(lines) + "\n"


def body_hash(body):
    # OV 回读会去掉末尾换行, 比较时统一 rstrip, 否则 overwrite 后验证误判 failed
    return hashlib.sha256((body or "").rstrip("\n").encode("utf-8")).hexdigest()[:16]


def valid_uri(uri):
    return bool(uri) and uri.startswith(MEM_ROOT + "/") and uri.endswith(".md")


# ------------------------------ 队列持久化(锁 + 原子替换) ------------------------------

def ensure_cache():
    CACHE_DIR.mkdir(parents=True, exist_ok=True)
    SNAP_DIR.mkdir(parents=True, exist_ok=True)


@contextlib.contextmanager
def queue_lock():
    ensure_cache()
    lock_path = CACHE_DIR / "queue.lock"
    with open(lock_path, "a+", encoding="utf-8") as fh:
        if _LOCK_MOD == "fcntl":
            import fcntl
            fcntl.flock(fh.fileno(), fcntl.LOCK_EX)
        elif _LOCK_MOD == "msvcrt":
            import msvcrt
            fh.seek(0)
            msvcrt.locking(fh.fileno(), msvcrt.LK_LOCK, 1)
        try:
            yield
        finally:
            if _LOCK_MOD == "fcntl":
                import fcntl
                fcntl.flock(fh.fileno(), fcntl.LOCK_UN)
            elif _LOCK_MOD == "msvcrt":
                import msvcrt
                fh.seek(0)
                with contextlib.suppress(OSError):
                    msvcrt.locking(fh.fileno(), msvcrt.LK_UNLCK, 1)


def load_queue():
    if not QUEUE.exists():
        return []
    items = []
    for line in QUEUE.read_text(encoding="utf-8").splitlines():
        line = line.strip()
        if not line:
            continue
        try:
            items.append(json.loads(line))
        except json.JSONDecodeError:
            continue  # 跳过坏行, 不伪造条目
    return items


def save_queue(items):
    """原子替换: 唯一临时文件写全量 -> os.replace."""
    ensure_cache()
    fd, tmp = tempfile.mkstemp(prefix="queue-", suffix=".jsonl", dir=str(CACHE_DIR))
    try:
        with os.fdopen(fd, "w", encoding="utf-8") as f:
            for it in items:
                f.write(json.dumps(it, ensure_ascii=False) + "\n")
            f.flush()
            os.fsync(f.fileno())
        os.replace(tmp, QUEUE)
    finally:
        with contextlib.suppress(OSError):
            os.unlink(tmp)


def append_item(item):
    with queue_lock():
        items = load_queue()
        items.append(item)
        save_queue(items)


def update_item(qid, **changes):
    with queue_lock():
        items = load_queue()
        hit = False
        for it in items:
            if it.get("id") == qid:
                it.update(changes)
                hit = True
        if hit:
            save_queue(items)
        return hit


def audit(event, uri, extra=None):
    ensure_cache()
    rec = {"at": now_iso(), "event": event, "uri": uri}
    if extra:
        rec.update(extra)
    with open(AUDIT_LOG, "a", encoding="utf-8") as f:
        f.write(json.dumps(rec, ensure_ascii=False) + "\n")


def new_id():
    return "mc-" + uuid.uuid4().hex[:12]


def save_snapshot(qid, raw):
    path = SNAP_DIR / f"{qid}.md"
    path.write_text(raw, encoding="utf-8")
    return str(path)


def load_snapshot(item):
    p = item.get("snapshot_path")
    if not p or not Path(p).exists():
        return None
    return Path(p).read_text(encoding="utf-8")


# ------------------------------ 子命令 ------------------------------

def cmd_mark(args):
    uri = args.uri
    if not valid_uri(uri):
        print(f"ERROR: URI 非法(须为 {MEM_ROOT}/ 下 .md 单文件): {uri}", file=sys.stderr)
        return 2
    if args.action == "overwrite":
        if not args.replacement_file or not Path(args.replacement_file).exists():
            print("ERROR: overwrite 必须提供存在的 --replacement-file", file=sys.stderr)
            return 2
        replacement = Path(args.replacement_file).read_text(encoding="utf-8")
        if not replacement.strip():
            print("ERROR: 替换正文为空, 拒绝 overwrite", file=sys.stderr)
            return 2
    else:
        replacement = None

    with queue_lock():
        items = load_queue()
        existing = next((it for it in items
                         if it.get("uri") == uri and it.get("status") in ACTIVE_STATUSES), None)
        if existing:
            print(f"SKIP: 已有活动条目 {existing['id']} (status={existing['status']})")
            return 0

        raw = read_full(uri)
        if raw is None:
            print(f"ERROR: 读取 OV 失败: {uri}", file=sys.stderr)
            return 3
        fm, body = parse_frontmatter(raw)
        qid = new_id()

        # ④ 先入队 reserved(落盘成功) 再写 OV —— 防 OV 已改队列缺条
        item = {
            "id": qid,
            "uri": uri,
            "verdict": args.verdict or "invalid",
            "evidence": args.evidence or "",
            "action": args.action,
            "replacement": replacement,
            "body_sha256_16": body_hash(body),
            "snapshot_path": "",
            "queued_at": now_iso(),
            "status": "reserved",
        }
        # ① 快照必须在改 OV 前落盘
        item["snapshot_path"] = save_snapshot(qid, raw)
        items.append(item)
        save_queue(items)
        audit("mark_reserved", uri, {"id": qid, "action": args.action})

    # ⑤ 改 frontmatter + 写 OV + 回读校验
    updates = {
        "correction_pending": "true",
        "correction_verdict": item["verdict"],
        "correction_queued_at": item["queued_at"],
        "correction_note": (args.evidence or "").replace("\n", " ").replace(":", "-")[:300],
    }
    new_raw = build_frontmatter(fm, updates) + body.lstrip("\n")
    back = write_full(uri, new_raw)
    if back is None:
        audit("mark_ov_write_failed", uri, {"id": qid})
        print(f"WARN: OV 写入/回读失败, 条目保留 reserved 待自愈: {qid}", file=sys.stderr)
        return 3
    back_fm, back_body = parse_frontmatter(back)
    if back_fm.get("correction_pending") != "true" or body_hash(back_body) != item["body_sha256_16"]:
        audit("mark_verify_mismatch", uri, {"id": qid})
        print(f"WARN: 回读校验不符, 条目保留 reserved 待自愈: {qid}", file=sys.stderr)
        return 3

    update_item(qid, status="pending")
    audit("mark_pending", uri, {"id": qid, "action": args.action})
    print(f"MARKED {qid} [{args.action}] {uri}")
    return 0


def cmd_list(args):
    items = load_queue()
    if args.status:
        items = [it for it in items if it.get("status") == args.status]
    if not items:
        print("(队列为空)")
        return 0
    for it in items:
        print(f"{it.get('id')}\t{it.get('status')}\t{it.get('action')}\t{it.get('uri')}")
        if args.verbose:
            print(f"    evidence: {it.get('evidence', '')[:120]}")
            print(f"    queued_at: {it.get('queued_at')}  sha16: {it.get('body_sha256_16')}")
    return 0


def cmd_stats(args):
    items = load_queue()
    counts = {}
    for it in items:
        s = it.get("status", "?")
        counts[s] = counts.get(s, 0) + 1
    print(f"total={len(items)}")
    for k in sorted(counts):
        print(f"  {k}={counts[k]}")
    return 0


def self_heal(items):
    """启动自愈: 队列 reserved 但 OV 已有元数据且校验通过 -> pending; 其余按决策表 refuse."""
    changed = False
    by_uri_pending = {it.get("uri"): it for it in items if it.get("status") in ACTIVE_STATUSES}
    for it in items:
        if it.get("status") != "reserved":
            continue
        uri = it.get("uri")
        raw = read_full(uri)
        if raw is None:
            # 队列有项但 OV 不可读 -> 保留 reserved, 报表
            audit("heal_ov_unreadable", uri, {"id": it.get("id")})
            continue
        fm, body = parse_frontmatter(raw)
        if fm.get("correction_pending") == "true" and body_hash(body) == it.get("body_sha256_16"):
            update_item(it["id"], status="pending")
            it["status"] = "pending"
            changed = True
            audit("heal_reserved_to_pending", uri, {"id": it.get("id")})
        elif fm.get("correction_pending") != "true":
            # 补写元数据 -> pending
            updates = {
                "correction_pending": "true",
                "correction_verdict": it.get("verdict", "invalid"),
                "correction_queued_at": it.get("queued_at", now_iso()),
                "correction_note": "heal_rebuild",
            }
            new_raw = build_frontmatter(fm, updates) + body.lstrip("\n")
            back = write_full(uri, new_raw)
            if back is not None:
                update_item(it["id"], status="pending")
                it["status"] = "pending"
                changed = True
                audit("heal_rebuild_fm", uri, {"id": it.get("id")})
            else:
                audit("heal_rebuild_failed", uri, {"id": it.get("id")})
        else:
            # 哈希/证据冲突 -> refuse 不覆盖
            update_item(it["id"], status="refuse", note="heal_hash_conflict")
            it["status"] = "refuse"
            changed = True
            audit("heal_refuse_conflict", uri, {"id": it.get("id")})

    # OV 有 correction_pending 但队列缺项 -> 报表 refuse(不删不覆盖)
    # 通过 grep 元数据列出候选; 失败仅告警不影响主流程
    g = ov_json(["grep", "correction_pending:", "-u", MEM_ROOT, "-n", "20000"])
    if g and isinstance(g.get("results"), list):
        for hit in g["results"]:
            uri = hit.get("uri") if isinstance(hit, dict) else None
            if uri and uri not in by_uri_pending:
                audit("orphan_correction_pending", uri, {"action": "refuse_until_rebuilt"})
    return changed


def cmd_process(args):
    ensure_cache()
    with queue_lock():
        items = load_queue()
        self_heal(items)
        items = load_queue()
    pending = [it for it in items if it.get("status") == "pending"]
    counts = {"done": 0, "failed": 0, "refuse": 0}

    for it in pending:
        qid, uri = it.get("id"), it.get("uri")
        if not valid_uri(uri):
            update_item(qid, status="refuse", note="invalid_uri")
            counts["refuse"] += 1
            audit("process_refuse", uri, {"id": qid, "reason": "invalid_uri"})
            continue
        raw = read_full(uri)
        if raw is None:
            update_item(qid, status="failed", note="reread_failed")
            counts["failed"] += 1
            audit("process_failed", uri, {"id": qid, "reason": "reread_failed"})
            continue
        fm, body = parse_frontmatter(raw)
        # 哈希不符 -> 并发改动, refuse 不覆盖
        if body_hash(body) != it.get("body_sha256_16"):
            update_item(qid, status="refuse", note="body_changed_since_mark")
            counts["refuse"] += 1
            audit("process_refuse", uri, {"id": qid, "reason": "body_changed_since_mark"})
            continue

        if args.dry_run:
            print(f"[DRY-RUN] would {it.get('action')} {uri}")
            continue

        if it.get("action") == "delete":
            ov_json(["rm", uri, "--wait"])
            back = read_full(uri)
            ok = back is None or not back.strip()
        else:
            replacement = it.get("replacement") or ""
            # 从快照的原始 frontmatter 保留非 correction_* 字段
            snap = load_snapshot(it)
            orig_fm, _ = parse_frontmatter(snap or "")
            clean_fm = {k: v for k, v in orig_fm.items() if k not in FM_FIELDS}
            # 原记忆无 frontmatter 时不要写出空的 ---\n---\n 块: FM_RE 无法解析空块,
            # 会导致回读把空块算进正文, body_hash 校验误判 failed
            new_raw = (build_frontmatter(clean_fm, {}) if clean_fm else "") + replacement.lstrip("\n")
            back = write_full(uri, new_raw)
            back_fm, back_body = parse_frontmatter(back or "")
            ok = (back is not None
                  and back_fm.get("correction_pending") is None
                  and body_hash(back_body) == body_hash(replacement))

        if ok:
            update_item(qid, status="done", processed_at=now_iso())
            counts["done"] += 1
            audit("process_done", uri, {"id": qid, "action": it.get("action")})
        else:
            update_item(qid, status="failed", note="verify_failed")
            counts["failed"] += 1
            audit("process_failed", uri, {"id": qid, "reason": "verify_failed"})

    left = [it for it in load_queue() if it.get("status") == "pending"]
    print(f"PROCESS {'DRY-RUN ' if args.dry_run else ''}done={counts['done']} "
          f"failed={counts['failed']} refuse={counts['refuse']} pending_left={len(left)}")
    print(f"audit_log={AUDIT_LOG}")
    return 0


def cmd_restore(args):
    items = load_queue()
    item = next((it for it in items if it.get("id") == args.id), None)
    if not item:
        print(f"ERROR: 未找到条目 {args.id}", file=sys.stderr)
        return 2
    uri = item.get("uri")
    snap = load_snapshot(item)
    if snap is None:
        print(f"ERROR: 快照缺失, 拒绝 restore: {item.get('snapshot_path')}", file=sys.stderr)
        return 2
    # 校验当前 OV 状态: 已 done 的条目需当前正文仍与快照 or done 记录一致才允许
    raw = read_full(uri)
    _sfm, sbody = parse_frontmatter(snap)
    expected_sha = item.get("body_sha256_16")
    if raw is not None:
        _cfm, cbody = parse_frontmatter(raw)
        cur_sha = body_hash(cbody)
        replacement_sha = body_hash(item.get("replacement") or "") if item.get("replacement") else None
        # 允许两种已知状态: mark 后原文快照状态 / process 已覆盖成 replacement 的状态
        known = (cur_sha == expected_sha) or (replacement_sha is not None and cur_sha == replacement_sha)
        if not known:
            print("ERROR: 当前 OV 正文与快照/done 记录不符, 拒绝 restore 以防覆盖新内容", file=sys.stderr)
            audit("restore_refuse", uri, {"id": args.id, "reason": "current_state_mismatch"})
            return 3
    back = write_full(uri, snap)
    if back is None:
        print("ERROR: restore 写回后回读失败", file=sys.stderr)
        return 3
    update_item(args.id, status="restored", restored_at=now_iso())
    audit("restore_ok", uri, {"id": args.id})
    print(f"RESTORED {args.id} {uri} (status=restored, 不再被 process 处理)")
    return 0


def cmd_requeue(args):
    with queue_lock():
        items = load_queue()
        hit = False
        for it in items:
            if it.get("id") == args.id and it.get("status") in DONE_STATUSES:
                it["status"] = "pending"
                it["body_sha256_16"] = it.get("body_sha256_16")  # 保持原哈希语义
                hit = True
        if hit:
            save_queue(items)
    if hit:
        audit("requeue", "", {"id": args.id})
        print(f"REQUEUED {args.id} -> pending")
        return 0
    print(f"ERROR: 未找到可重入条目 {args.id}", file=sys.stderr)
    return 2


def build_parser():
    p = argparse.ArgumentParser(description="OpenViking 错误记忆当场标记 + 每周修正队列")
    sub = p.add_subparsers(dest="cmd", required=True)

    m = sub.add_parser("mark", help="当场标记错误记忆并入队")
    m.add_argument("--uri", required=True)
    m.add_argument("--verdict", default="invalid")
    m.add_argument("--evidence", required=True, help="错误证据(文件:行号/接口返回)")
    m.add_argument("--action", required=True, choices=["delete", "overwrite"])
    m.add_argument("--replacement-file", help="overwrite 时的新正文文件")
    m.set_defaults(func=cmd_mark)

    l = sub.add_parser("list", help="列出队列")
    l.add_argument("--status", help="按状态过滤")
    l.add_argument("--verbose", action="store_true")
    l.set_defaults(func=cmd_list)

    pr = sub.add_parser("process", help="每周处理 pending")
    pr.add_argument("--dry-run", action="store_true", help="只打印不写 OV")
    pr.set_defaults(func=cmd_process)

    rs = sub.add_parser("restore", help="从快照回滚某条")
    rs.add_argument("id")
    rs.set_defaults(func=cmd_restore)

    rq = sub.add_parser("requeue", help="显式改回 pending")
    rq.add_argument("id")
    rq.set_defaults(func=cmd_requeue)

    st = sub.add_parser("stats", help="状态分布")
    st.set_defaults(func=cmd_stats)
    return p


def main():
    ensure_cache()
    args = build_parser().parse_args()
    return args.func(args)


if __name__ == "__main__":
    sys.exit(main())
