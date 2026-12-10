#!/usr/bin/env python3
"""Phase2 决策记忆提取：git log 关键词召回 -> 结构化草稿 -> ov 语义去重 -> 确定性写入。

复用 write_memory.py 的 ov()/check()/URI_PREFIX；config.yaml 的 keywords/dedup/incremental 段。
用法：
  python extract_decisions.py --check            # 自检：配置/关键词/仓库发现
  python extract_decisions.py --selftest         # 三项纯函数单测（召回/去重/脱敏）
  python extract_decisions.py --only <repo> --dry-run
  python extract_decisions.py --only <repo> --wait
  python extract_decisions.py --wait --limit 20
"""
import argparse
import hashlib
import json
import re
import subprocess
import sys
import tempfile
import time
from pathlib import Path

try:
    import yaml
except ImportError:
    sys.stderr.write("需要 PyYAML\n")
    sys.exit(2)

from write_memory import ov, check, URI_PREFIX

ROOT = Path(__file__).resolve().parent
CFG = yaml.safe_load((ROOT / "config.yaml").read_text(encoding="utf-8"))
STATE = ROOT / "extract_state.json"

_SIG = CFG["keywords"]["decision_signals"]
EN = [w.lower() for w in _SIG["en"]]
ZH = list(_SIG["zh"])
SKIP = [re.compile(p) for p in CFG["keywords"].get("skip_patterns", [])]
MAX_PER_REPO = 20


def _state_load():
    if STATE.exists():
        try:
            return json.loads(STATE.read_text(encoding="utf-8"))
        except Exception:
            pass
    return {"done_sha": [], "decisions": {}}


def _state_save(s):
    STATE.write_text(json.dumps(s, ensure_ascii=False, indent=2), encoding="utf-8")


def _git(cwd, *args):
    p = subprocess.run(["git", *args], cwd=str(cwd), capture_output=True,
                       text=True, encoding="utf-8", errors="replace")
    return p.stdout if p.returncode == 0 else ""


def discover(only=None):
    """子模块优先：有子模块展开子模块，无子模块仓导主仓；排除 worktree/ignore 目录。"""
    root = Path(CFG["discovery"]["root"])
    excl = set(CFG["discovery"].get("exclude_dirs", []))
    pats = [re.compile(p.replace("*", ".*")) for p in CFG["discovery"].get("exclude_patterns", [])]
    repos = []
    if not root.exists():
        return repos
    for gd in sorted(root.iterdir()):
        if not gd.is_dir() or gd.name in excl or any(p.match(gd.name) for p in pats):
            continue
        subs = [sd for sd in sorted(gd.iterdir())
                if sd.is_dir() and (sd / ".git").exists() and not any(p.match(sd.name) for p in pats)]
        for sd in subs:
            key = f"{gd.name}/{sd.name}"
            if not only or only in (sd.name, key):
                repos.append((key, sd))
        if (not subs or CFG["discovery"].get("import_no_submodule_repo")) and (gd / ".git").exists():
            if not only or only == gd.name:
                repos.append((gd.name, gd))
    return repos


def is_decision(msg):
    """中英关键词召回：命中决策信号且不含跳过模式。仅候选召回，不做硬门槛。"""
    if any(p.match(msg) for p in SKIP):
        return False
    return any(w in msg.lower() for w in EN) or any(w in msg for w in ZH)


def dedup_key(subject, body):
    """topic+conclusion 语义归一的轻量归一：去标点/停用词/排序后 hash（评审修订 P1）。"""
    t = (subject + " " + body[:200]).lower()
    t = re.sub(r"[^\w\u4e00-\u9fff]+", " ", t)
    stop = {"the", "a", "of", "and", "to", "in", "for", "改为", "决定"}
    words = [w for w in t.split() if w not in stop and len(w) > 1]
    return hashlib.sha1(" ".join(sorted(set(words))).encode("utf-8")).hexdigest()[:16]


def make_memory(repo, sha, subject, body, date, ck):
    did = f"{re.sub(r'[^A-Za-z0-9_/-]+', '-', repo)}-{sha[:8]}"
    signals = [w for w in EN if w in subject.lower()] + [w for w in ZH if w in subject]
    line = ("决策背景：命中决策信号 " + ",".join(signals[:4]) + "。") if signals else ""
    content = (
        f"---\n"
        f"decision_id: {did}\n"
        f"source_repo: {repo}\n"
        f"commit_sha: {sha}\n"
        f"created: {date}\n"
        f"dedup_key: {ck}\n"
        f"---\n\n"
        f"# {subject}\n\n{line}\n\n{body[:1200]}\n"
    )
    return did, content


def _dedup_hit(out, ck):
    """从 ov search 输出判断 ck 命中；剔除首行 `cmd:` CLI 回显（必含 ck，否则恒真误判）。"""
    body = "\n".join(line for line in out.splitlines() if not line.startswith("cmd:"))
    return ck in body


def _ov_search_dup(ck):
    """ov 语义查重；命中 dedup_key 视为重复。失败时保守返回 False，不阻断写入。"""
    try:
        out = ov(["search", f"dedup_key:{ck}", "--limit", "3"])
        return _dedup_hit(out, ck)
    except Exception:
        return False


def _write_with_retry(uri, tmp, retries=3, delay=2):
    """写入记忆；仅对瞬时 API Error 重试，避免掩盖参数/权限错误。"""
    for attempt in range(1, retries + 1):
        try:
            ov(["write", uri, "--from-file", tmp, "--wait"])
            return
        except RuntimeError as e:
            msg = str(e)
            transient = "OpenViking API Error" in msg or "timeout" in msg.lower()
            if not transient or attempt == retries:
                raise
            print(f"[retry] uri={uri} attempt={attempt}/{retries} delay={delay}s err={msg[-160:]}",
                  file=sys.stderr)
            time.sleep(delay)


def process_repo(name, path, dry, limit, state):
    written = skipped = 0
    log = _git(path, "log", "--pretty=format:%H%x1f%ad%x1f%s%x1f%b%x1e",
               "--date=short", "-n", "200")
    for rec in log.split("\x1e"):
        rec = rec.strip()
        if not rec:
            continue
        parts = rec.split("\x1f", 3)
        if len(parts) < 4:
            continue
        sha, date, subject, body = parts[0], parts[1], parts[2], parts[3]
        if sha in state["done_sha"] or not is_decision(subject + " " + body):
            continue
        ck = dedup_key(subject, body)
        if ck in state["decisions"] or _ov_search_dup(ck):
            state["done_sha"].append(sha)
            skipped += 1
            continue
        did, content = make_memory(name, sha, subject, body, date, ck)
        _, errs = check(content)
        if errs:
            skipped += 1
            continue
        if dry:
            print(f"[dry-run] ov write {URI_PREFIX}{did}.md  (repo={name} sha={sha[:8]} key={ck})")
            written += 1
            continue
        with tempfile.NamedTemporaryFile("w", suffix=".md", delete=False, encoding="utf-8") as tf:
            tf.write(content)
            tmp = tf.name
        try:
            _write_with_retry(f"{URI_PREFIX}{did}.md", tmp)
        finally:
            Path(tmp).unlink(missing_ok=True)
        state["done_sha"].append(sha)
        state["decisions"][ck] = did
        written += 1
        if written >= limit:
            break
    return written, skipped


def selftest():
    assert is_decision("改为幂等处理 because race"), "召回漏判"
    assert not is_decision("chore(version): bump 1.2.3"), "跳过模式失效"
    assert dedup_key("决定改为幂等", "因为重复投递") == dedup_key("决定改为幂等！", "因为重复投递。"), "去重归一失效"
    _, content = make_memory("r", "a" * 40, "决定", "因为权衡后改为 X" * 3, "2026-12-10", "k")
    _, errs = check(content)
    assert not errs, errs
    bad = content.replace("因为权衡后改为 X", "password='secret123456'")
    _, errs = check(bad)
    assert errs, "脱敏应拒绝明文密码"
    cue = "k" * 16
    echo = f'cmd: ov search --uri= -n 3 "dedup_key:{cue}"\n[0 results]\nRanked by relevance'
    assert not _dedup_hit(echo, cue), "CLI 回显行不得算作查重命中"
    real = f'cmd: ov search --uri= -n 3 "dedup_key:{cue}"\n1. memory ...\n   dedup_key: {cue}\n'
    assert _dedup_hit(real, cue), "结果正文命中应判为重复"
    print("selftest OK: 召回/跳过/去重归一/frontmatter/脱敏/查重回显过滤 六项通过")


def main():
    ap = argparse.ArgumentParser(description="Phase2 决策记忆提取")
    ap.add_argument("--check", action="store_true", help="自检配置与关键词，不写")
    ap.add_argument("--selftest", action="store_true", help="纯函数单测")
    ap.add_argument("--only", help="只处理指定仓 name 或 group/name")
    ap.add_argument("--dry-run", action="store_true", help="只打印将写命令")
    ap.add_argument("--wait", action="store_true", help="实际执行写入")
    ap.add_argument("--limit", type=int, default=MAX_PER_REPO, help="每仓最多决策数")
    a = ap.parse_args()

    if a.selftest:
        selftest()
        return
    if a.check:
        assert EN and ZH, "关键词表为空"
        repos = discover(a.only)
        print(f"check OK: repos={len(repos)} keywords en={len(EN)} zh={len(ZH)} skip={len(SKIP)}")
        print("样例:", ", ".join(n for n, _ in repos[:5]))
        return

    state = _state_load()
    repos = discover(a.only)
    if not repos:
        print("未发现目标仓库", file=sys.stderr)
        sys.exit(1)
    tw = ts = 0
    for name, path in repos:
        w, s = process_repo(name, path, a.dry_run, a.limit, state)
        tw += w
        ts += s
        print(f"[{name}] written={w} skipped={s}")
        if not a.dry_run:
            _state_save(state)
    print(f"[summary] repos={len(repos)} written={tw} skipped={ts}")


if __name__ == "__main__":
    main()
