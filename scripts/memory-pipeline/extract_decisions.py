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

# 扩展分类（用户 2026-12-10 选定三类）；decision 路径/键完全不变。
_CATS = CFG.get("categories", {})
ISSUE_PATTERNS = [re.compile(p) for p in _CATS.get("issue_id_patterns", [])]
CAT_RULES = {}
for _cat, _cfg in _CATS.items():
    if _cat == "issue_id_patterns":
        continue
    _sig = _cfg.get("signals", {})
    CAT_RULES[_cat] = {
        "uri": _cfg["uri_prefix"],
        "en": [w.lower() for w in _sig.get("en", [])],
        "zh": list(_sig.get("zh", [])),
        "skip": [re.compile(p) for p in _cfg.get("skip_patterns", [])],
        "limit": int(_cfg.get("limit", 5)),
    }


def extract_issue_ids(text):
    """从 commit message 抽取禅道 bug/task id，按数值排序去重。"""
    found = []
    for rx in ISSUE_PATTERNS:
        found.extend(rx.findall(text))
    return sorted(set(found), key=lambda x: int(x))


def classify_categories(subject, body):
    """一条 commit 可命中多类；decision 由既有路径单独处理，不在此返回。"""
    text = subject + " " + body
    out = []
    for cat, rule in CAT_RULES.items():
        if any(rx.match(subject) for rx in rule["skip"]):
            continue
        if (any(w in text.lower() for w in rule["en"])
                or any(w in text for w in rule["zh"])):
            out.append(cat)
    return out


def _state_load():
    s = {}
    if STATE.exists():
        try:
            s = json.loads(STATE.read_text(encoding="utf-8"))
        except Exception:
            pass
    # decision 两键语义不变；分类状态用独立键，不污染历史 decision 幂等。
    s.setdefault("done_sha", [])
    s.setdefault("decisions", {})
    s.setdefault("category_done", [])    # 元素 f"{sha}:{cat}"：每 sha 每类只写一次
    s.setdefault("category_keys", {})    # 元素 f"{cat}:{dedup_key}" -> did，跨类隔离
    return s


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


def _changed_files(cwd, sha):
    """列出 sha 变更文件（前 12 个）；重命名取新路径，异常回退空串并告警。"""
    try:
        out = _git(cwd, "show", "--stat", "--format=", sha)
    except Exception as e:
        out = ""
        print(f"[changed-files] warn: git failed for {cwd.name}@{sha[:8]}: {e}", file=sys.stderr)
    files = []
    for line in out.splitlines():
        if "=>" in line:                      # rename：new path 取 => 右侧
            left, right = line.split("=>", 1)
            right = right.split("|", 1)[0].strip().strip("{} ").strip()
            brace = left.rfind("{")           # {old => new} 形态补回目录前缀
            if brace >= 0:
                prefix = left[:brace].strip()
                if prefix:
                    right = prefix + right
            files.append(right)
        elif "|" in line:
            files.append(line.split("|", 1)[0].strip())
    files = [f for f in files if f][:12]
    if not files:
        print(f"[changed-files] warn: no file list for {cwd.name}@{sha[:8]}", file=sys.stderr)
    return ",".join(files)


def parse_cat_filter(raw):
    """解析逗号分隔 --cat 并校验白名单；返回 list 或 None，非法值抛 ValueError。"""
    if not raw:
        return None
    allowed = set(CAT_RULES) | {"decision"}
    cats = [c.strip() for c in raw.split(",") if c.strip()]
    bad = [c for c in cats if c not in allowed]
    if bad:
        raise ValueError(f"--cat 非法值: {', '.join(bad)}；可选: {', '.join(sorted(allowed))}")
    return cats


def make_memory(repo, sha, subject, body, date, ck, memory_type=None, source_issue=None,
                changed_files=None):
    did = f"{re.sub(r'[^A-Za-z0-9_/-]+', '-', repo)}-{sha[:8]}"
    signals = [w for w in EN if w in subject.lower()] + [w for w in ZH if w in subject]
    line = ("决策背景：命中决策信号 " + ",".join(signals[:4]) + "。") if signals else ""
    extra = ""
    if memory_type:
        # 类别 did 带类后缀：同一 commit 命中多类时 URI 不冲突；decision 路径不传此参数。
        did = f"{did}-{memory_type}"
        extra += f"memory_type: {memory_type}\n"
        if source_issue:
            extra += f"source_issue: {source_issue}\n"
        if changed_files:
            extra += f"changed_files: {changed_files}\n"
    content = (
        f"---\n"
        f"decision_id: {did}\n"
        f"source_repo: {repo}\n"
        f"commit_sha: {sha}\n"
        f"created: {date}\n"
        f"dedup_key: {ck}\n"
        f"{extra}"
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
    """写入记忆（不带 --wait，规避服务端语义处理假超时）。
    三态返回："ok"=提交成功；"pending"=超时交回读判定；"failed"=硬失败/重试耗尽。
    硬失败不抛异常、交调用方跳过且不记 done，避免中断整批与静默误标。"""
    for attempt in range(1, retries + 1):
        try:
            ov(["write", uri, "--from-file", tmp])   # 去 --wait：提交即返回，落库由 verify_written 校验
            return "ok"
        except subprocess.TimeoutExpired:
            # 提交可能已到达服务端；不视为成功也不中断，交回读判定。
            print(f"[pending] uri={uri} write timeout -> defer to readback", file=sys.stderr)
            return "pending"
        except RuntimeError as e:
            msg = str(e)
            transient = "OpenViking API Error" in msg or "timeout" in msg.lower()
            if transient and attempt < retries:
                print(f"[retry] uri={uri} attempt={attempt}/{retries} delay={delay}s err={msg[-160:]}",
                      file=sys.stderr)
                time.sleep(delay)
                continue
            # 非 transient 或重试耗尽：告警并交调用方跳过；打印 uri 便于二次补跑定位。
            print(f"[hard-fail] uri={uri} attempt={attempt}/{retries} err={msg[-160:]} -> skip (not marked done)",
                  file=sys.stderr)
            return "failed"


def verify_written(uris, retries=3, delay=2):
    """分批回读 URI 校验落库；失败项有限重试，最终失败记入 verify_failed 返回。"""
    failed = []
    for i in range(0, len(uris), 20):
        batch = uris[i:i + 20]
        for uri in batch:
            ok = False
            for attempt in range(1, retries + 1):
                try:
                    out = ov(["read", uri])
                    if out and "NOT_FOUND" not in out and "not found" not in out.lower():
                        ok = True
                        break
                except Exception:
                    pass
                if attempt < retries:
                    time.sleep(delay)
            if not ok:
                failed.append(uri)
                print(f"[verify-failed] uri={uri} 经 {retries} 次回读未确认落库", file=sys.stderr)
    if failed:
        print(f"[verify-summary] failed={len(failed)} / total={len(uris)}", file=sys.stderr)
    return failed


def _write_commit(content, uri):
    """把一条 memory 正文写入 uri；返回提交是否成功。临时文件落在系统 tmp。"""
    with tempfile.NamedTemporaryFile("w", suffix=".md", delete=False, encoding="utf-8") as tf:
        tf.write(content)
        tmp = tf.name
    try:
        return _write_with_retry(uri, tmp)
    finally:
        Path(tmp).unlink(missing_ok=True)


SKIP_REASONS = {"dup": 0, "check_fail": 0, "write_failed": 0, "no_signal": 0}


def process_repo(name, path, dry, limit, state, cats_filter=None, pending_uris=None):
    written = skipped = 0
    for _k in SKIP_REASONS:
        SKIP_REASONS[_k] = 0
    if pending_uris is None:
        pending_uris = []
    want_decision = cats_filter is None or "decision" in cats_filter
    log = _git(path, "log", "--pretty=format:%H%x1f%ad%x1f%s%x1f%b%x1e",
               "--date=short")
    for rec in log.split("\x1e"):
        rec = rec.strip()
        if not rec:
            continue
        parts = rec.split("\x1f", 3)
        if len(parts) < 3:
            continue
        if len(parts) == 3:
            parts.append("")
        parts[3] = parts[3].rstrip("\x1f")
        sha, date, subject, body = parts[0], parts[1], parts[2], parts[3]
        msg = subject + " " + body
        if sha in state["done_sha"]:
            continue

        # ---- decision 路径：原逻辑完全不变；命中即优先，不再写该 commit 的分类 ----
        if want_decision and is_decision(msg):
            ck = dedup_key(subject, body)
            if ck in state["decisions"] or _ov_search_dup(ck):
                state["done_sha"].append(sha)
                skipped += 1
                SKIP_REASONS["dup"] += 1
                continue
            did, content = make_memory(name, sha, subject, body, date, ck)
            _, errs = check(content)
            if errs:
                skipped += 1
                SKIP_REASONS["check_fail"] += 1
                continue
            if dry:
                print(f"[dry-run] ov write {URI_PREFIX}{did}.md  (repo={name} sha={sha[:8]} key={ck})")
                written += 1
                continue
            uri = f"{URI_PREFIX}{did}.md"
            wr = _write_commit(content, uri)
            if wr == "failed":                # 硬失败：跳过且不标 done，下一轮可重试
                skipped += 1
                SKIP_REASONS["write_failed"] += 1
                continue
            pending_uris.append(uri)          # 提交即返回，URI 交回读统一校验
            state["done_sha"].append(sha)
            state["decisions"][ck] = did
            written += 1
            if written >= limit:
                break
            continue

        # ---- 分类路径：仅非 decision commit；多标签各写一条，键/state 与 decision 隔离 ----
        cats = classify_categories(subject, body)
        if cats_filter is not None:           # --cat 仅列分类时，未选中的类不写
            cats = [c for c in cats if c in cats_filter]
        if not cats:
            skipped += 1
            SKIP_REASONS["no_signal"] += 1
            continue
        issues = extract_issue_ids(msg)
        src_issue = ",".join(issues) if issues else None
        for cat in cats:
            rule = CAT_RULES[cat]
            marker = f"{sha}:{cat}"
            if marker in state["category_done"]:
                continue
            cck = f"{cat}:{dedup_key(subject, body)}"
            if cck in state["category_keys"] or _ov_search_dup(cck):
                state["category_done"].append(marker)
                skipped += 1
                SKIP_REASONS["dup"] += 1
                continue
            cf = _changed_files(path, sha) if cat == "bug_root_cause" else None
            did, content = make_memory(name, sha, subject, body, date, cck,
                                       memory_type=cat, source_issue=src_issue,
                                       changed_files=cf)
            _, errs = check(content)
            if errs:
                skipped += 1
                SKIP_REASONS["check_fail"] += 1
                continue
            uri = f"{rule['uri']}{did}.md"
            if dry:
                print(f"[dry-run] ov write {uri}  (repo={name} sha={sha[:8]} cat={cat} key={cck} issue={src_issue or '-'})")
                written += 1
                continue
            wr = _write_commit(content, uri)
            if wr == "failed":                # 硬失败：跳过且不标 done，下一轮可重试
                skipped += 1
                SKIP_REASONS["write_failed"] += 1
                continue
            pending_uris.append(uri)          # 提交即返回，URI 交回读统一校验
            state["category_done"].append(marker)
            state["category_keys"][cck] = did
            written += 1
            if written >= limit:
                assert skipped == sum(SKIP_REASONS.values()), "skipped 与 SKIP_REASONS 不一致"
                return written, skipped
    assert skipped == sum(SKIP_REASONS.values()), "skipped 与 SKIP_REASONS 不一致"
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
    # --- 扩展分类断言 ---
    assert "bug_fix" in classify_categories("fix login crash", "修复报错 regression"), "bug_fix 召回漏判"
    assert "bug_root_cause" in classify_categories("root cause is race", "由于死锁"), "root cause 召回漏判"
    assert "config" in classify_categories("update nginx config", "端口 gateway"), "config 召回漏判"
    assert "deploy_env" in classify_categories("deploy to prod", "上线发布"), "deploy_env 召回漏判"
    assert classify_categories("chore(version): bump 1.2.3", "env config") == [], "config skip_patterns 失效"
    assert extract_issue_ids("bug #40438 and zentao.zhi.com/bug-view-40866.html and 禅道任务 34370") == ["34370", "40438", "40866"], "禅道 id 抽取失效"
    assert extract_issue_ids("no issue here") == [], "无 id 应返回空"
    # 跨类去重隔离：同一 commit 正文，不同类的 cck 必须不同，且与 decision ck 不同。
    base = dedup_key("修复登录报错", "由于竞态死锁 config nginx")
    assert f"bug_fix:{base}" != f"config:{base}" != base, "跨类去重键未隔离"
    # decision 键不变：不传 memory_type 时 did/content 与旧格式逐字一致（5 字段、无可选字段）。
    did_d, content_d = make_memory("r", "a" * 40, "决定", "因为权衡后改为 X" * 3, "2026-12-10", "k")
    assert did_d == "r-aaaaaaaa", "decision did 变形"
    assert "memory_type:" not in content_d and "source_issue:" not in content_d, "decision 路径混入分类字段"
    did_c, content_c = make_memory("r", "a" * 40, "修复 bug", "由于竞态导致崩溃" * 3, "2026-12-10", "k", "bug_fix", "40438")
    assert did_c == "r-aaaaaaaa-bug_fix" and "memory_type: bug_fix" in content_c and "source_issue: 40438" in content_c, "分类字段注入失败"
    _, errs = check(content_c)
    assert not errs, errs
    # 分类 state 默认值存在且 decision 两键不被污染。
    st = _state_load()
    assert all(k in st for k in ("done_sha", "decisions", "category_done", "category_keys")), "state 键缺失"
    # --- v3 扩展断言（离线 stub，不联网、不写磁盘状态）---
    import contextlib, io
    _keys = ("_git", "ov", "is_decision", "classify_categories",
             "_ov_search_dup", "check", "_write_commit")
    _saved = {k: globals()[k] for k in _keys}
    try:
        # 1) _changed_files 解析：rename / 空格路径 / 合并空输出 / git 失败回退
        def fake_git(cwd, *args):
            return fake_git.out
        fake_git.out = (" src/{old.py => new.py}   | 2 +-\n"
                        " some dir/a b.py          | 3 +\n"
                        " old2.py => new2.py       | 1 +")
        globals()["_git"] = fake_git
        cf = _changed_files(Path("r"), "a" * 40)
        assert "src/new.py" in cf and "some dir/a b.py" in cf and "new2.py" in cf, f"rename/空格路径解析失效: {cf}"
        fake_git.out = ""                          # 合并提交：git show 无输出
        assert _changed_files(Path("r"), "a" * 40) == "", "合并空输出应回退空串"
        def boom(cwd, *args):
            raise RuntimeError("git fail")
        globals()["_git"] = boom
        assert _changed_files(Path("r"), "a" * 40) == "", "git 失败应回退空串并告警"

        # 2) --cat 白名单校验
        assert parse_cat_filter(None) is None
        assert parse_cat_filter("bug_fix, config") == ["bug_fix", "config"]
        assert parse_cat_filter("decision") == ["decision"]
        try:
            parse_cat_filter("bogus")
            assert False, "非法 --cat 未抛错"
        except ValueError:
            pass

        # 3) cats_filter 双路过滤 + pending_uris 收集 + decision dry-run 快照
        A, B = "a" * 40, "b" * 40
        log = (f"{A}\x1f2026-12-10\x1fDEC 决定\x1fbecause race\x1e"
               f"{B}\x1f2026-12-10\x1fCAT fix\x1fbecause bug\x1e")
        globals()["_git"] = lambda cwd, *args: log
        globals()["is_decision"] = lambda m: "DEC" in m
        globals()["classify_categories"] = lambda s, b: ["bug_fix"] if "CAT" in s else []
        globals()["_ov_search_dup"] = lambda ck: False
        globals()["check"] = lambda content: ({}, [])
        captured = []
        globals()["_write_commit"] = lambda content, uri: captured.append(uri) or "ok"
        def fresh():
            return {"done_sha": [], "decisions": {}, "category_done": [], "category_keys": {}}
        captured.clear(); p = []
        process_repo("r", Path("r"), False, 20, fresh(), cats_filter=["decision"], pending_uris=p)
        assert len(captured) == 1 and captured[0].startswith(URI_PREFIX) and len(p) == 1, "仅 decision 过滤失效"
        captured.clear(); p = []
        process_repo("r", Path("r"), False, 20, fresh(), cats_filter=["bug_fix"], pending_uris=p)
        assert len(captured) == 1 and "-bug_fix.md" in captured[0] and len(p) == 1, "仅分类过滤失效"
        captured.clear(); p = []
        process_repo("r", Path("r"), False, 20, fresh(), cats_filter=None, pending_uris=p)
        assert len(captured) == 2 and len(p) == 2, "默认全类应写两条"
        buf = io.StringIO()
        with contextlib.redirect_stdout(buf):
            process_repo("r", Path("r"), True, 20, fresh(), cats_filter=["decision"], pending_uris=[])
        snap = buf.getvalue()
        assert URI_PREFIX in snap and "changed_files" not in snap, f"decision dry-run 快照变化: {snap}"

        # 3b) 无正文两形态：带尾部 \x1f 与 len==3 残片。独立用例避免扰动 3) 的过滤计数断言
        C, D, E = "c" * 40, "d" * 40, "e" * 40
        log_nb = (f"{C}\x1f2026-12-10\x1fCAT no body Charlie\x1f\x1e"
                  f"{D}\x1f2026-12-10\x1fCAT no body Delta\x1e")
        globals()["_git"] = lambda cwd, *args: log_nb
        globals()["is_decision"] = lambda m: False
        globals()["classify_categories"] = lambda s, b: ["bug_fix"] if "CAT" in s else []
        globals()["_ov_search_dup"] = lambda ck: False
        globals()["check"] = lambda content: ({}, [])
        bodies, captured_nb, p_nb = [], [], []
        _real_make_memory = globals()["make_memory"]
        def spy_make(repo, sha, subject, body, date, ck, **kw):
            bodies.append(body)
            return _real_make_memory(repo, sha, subject, body, date, ck, **kw)
        globals()["make_memory"] = spy_make
        globals()["_write_commit"] = lambda content, uri: (captured_nb.append(uri) or "ok")
        w_nb, s_nb = process_repo("r", Path("r"), False, 20, fresh(), cats_filter=None, pending_uris=p_nb)
        assert w_nb == 2 and len(captured_nb) == 2 and len(p_nb) == 2, f"无正文两条应各写一条: w={w_nb} cap={len(captured_nb)} p={len(p_nb)}"
        assert bodies == ["", ""], f"无正文 body 应为空: {bodies!r}"
        assert all("\x1f" not in b for b in bodies), f"body 不应含 \\x1f: {bodies!r}"
        assert any(f"-{C[:8]}-bug_fix.md" in u for u in captured_nb) and any(f"-{D[:8]}-bug_fix.md" in u for u in captured_nb), f"URI 未对应 C/D sha: {captured_nb}"
        assert len(set(captured_nb)) == 2, "C/D URI 不应重复"
        assert s_nb == sum(SKIP_REASONS.values()), "无正文用例 skipped/reasons 不一致"
        globals()["_git"] = lambda cwd, *args: f"{E}\x1f2026-12-10\x1fchore nothing\x1f\x1e"
        w_ns, s_ns = process_repo("r", Path("r"), False, 20, fresh(), cats_filter=None, pending_uris=[])
        assert SKIP_REASONS["no_signal"] > 0 and s_ns == sum(SKIP_REASONS.values()), f"no_signal 未触达/不一致: {SKIP_REASONS} s={s_ns}"
        globals()["make_memory"] = _real_make_memory

        # 4) 三态返回：TimeoutExpired->pending、硬失败->failed、正常->ok，均不抛
        globals()["ov"] = lambda args: (_ for _ in ()).throw(subprocess.TimeoutExpired(args, 1))
        assert _write_with_retry("u", "/tmp/x") == "pending", "TimeoutExpired 应返回 pending 交回读"
        def hard_fail(args):
            raise RuntimeError("ov 失败: write :: [INVALID_ARGUMENT] Content contains a Privacy value")
        globals()["ov"] = hard_fail
        assert _write_with_retry("u", "/tmp/x") == "failed", "硬失败应返回 failed 不抛"
        globals()["ov"] = lambda args: "ok"
        assert _write_with_retry("u", "/tmp/x") == "ok", "正常提交应返回 ok"
        # _write_commit 透传三态（用真实函数，绕过本段 lambda mock）
        globals()["ov"] = hard_fail
        real_commit = _saved["_write_commit"]
        assert real_commit("---\nx: 1\n---\nbody", "u") == "failed", "_write_commit 应透传 failed"

        # 5) verify_written 失败注入与 verify_failed
        cnt = {"n": 0}
        def flaky(args):
            cnt["n"] += 1
            return "" if cnt["n"] <= 2 else "memory found"
        globals()["ov"] = flaky
        assert verify_written(["u1"], retries=3, delay=0) == [], "前两次失败应重试后成功"
        globals()["ov"] = lambda args: ""
        assert verify_written(["u1", "u2"], retries=2, delay=0) == ["u1", "u2"], "恒失败应记入 verify_failed"
    finally:
        globals().update(_saved)
    print("selftest OK: 原六项 + 三类召回/禅道id/跨类隔离/decision键不变/分类字段/state + v3(rename/白名单/cats双路/pending/timeout/回读) 通过")


def main():
    ap = argparse.ArgumentParser(description="Phase2 决策记忆提取")
    ap.add_argument("--check", action="store_true", help="自检配置与关键词，不写")
    ap.add_argument("--selftest", action="store_true", help="纯函数单测")
    ap.add_argument("--only", help="只处理指定仓 name 或 group/name")
    ap.add_argument("--dry-run", action="store_true", help="只打印将写命令")
    ap.add_argument("--wait", action="store_true", help="实际执行写入")
    ap.add_argument("--limit", type=int, default=MAX_PER_REPO, help="每仓最多决策数")
    ap.add_argument("--cat", help="按类过滤（逗号分隔）：bug_fix/bug_root_cause/config/deploy_env/decision；默认全类")
    a = ap.parse_args()

    try:
        cats_filter = parse_cat_filter(a.cat)
    except ValueError as e:
        ap.error(str(e))

    if a.selftest:
        selftest()
        return
    if a.check:
        assert EN and ZH, "关键词表为空"
        repos = discover(a.only)
        print(f"check OK: repos={len(repos)} keywords en={len(EN)} zh={len(ZH)} skip={len(SKIP)} cats={len(CAT_RULES)} issuerx={len(ISSUE_PATTERNS)}")
        print("分类:", ", ".join(list(CAT_RULES) + ["decision"]))
        print("样例:", ", ".join(n for n, _ in repos[:5]))
        return

    state = _state_load()
    repos = discover(a.only)
    if not repos:
        print("未发现目标仓库", file=sys.stderr)
        sys.exit(1)
    tw = ts = 0
    pending_uris = []
    for name, path in repos:
        w, s = process_repo(name, path, a.dry_run, a.limit, state,
                            cats_filter=cats_filter, pending_uris=pending_uris)
        tw += w
        ts += s
        print(f"[{name}] written={w} skipped={s} reasons=" +
              "/".join(f"{k}={v}" for k, v in SKIP_REASONS.items()))
        if not a.dry_run:
            _state_save(state)
    print(f"[summary] repos={len(repos)} written={tw} skipped={ts}")
    if not a.dry_run and pending_uris:
        failed = verify_written(pending_uris)
        print(f"[verify] pending_uris={len(pending_uris)} verify_failed={len(failed)}")
        for u in failed:
            print(f"[verify-failed-list] {u}")


if __name__ == "__main__":
    main()
