# Summary
On 2026-12-10, the peer extended scripts/memory-pipeline/extract_decisions.py with classification categories (bug_fix, bug_root_cause, config, deploy_env), Zentao issue-ID extraction, cross-category dedup isolation, new state keys (category_done, category_keys), config skip_patterns handling, and expanded selftests; the file was updated successfully through several edits and work continued on adding offline stub assertions.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: assert not is_decision("chore(version): bump 1.2.3"), "跳过模式失效"
    assert dedup_key("决定改为幂等", "因为重复投递") == dedup_key("决定改为幂等！", "因为重复投递。"), "去重归一失效"
    _, content = make_memory("r", "a" * 40, "决定", "因为权衡后改为 X" * 3, "2026-12-10", "k")
    _, errs = check(content)
    assert not errs, errs
    bad = content.replace("因为权衡后改为 X", "password='[REDACTED]'")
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
    print("selftest OK: 原六项 + 三类召回/禅道id/跨类隔离/decision键不变/分类字段/state 通过")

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
[token-guard] 结果已截断；logRef=f9bdc790f8384be2a107047b1d69d605，用 p0_log_read 窄读（2000字符/40行）。
**user [peer=github.com-tyvt-skills]**: repos = discover(a.only)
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
**assistant [peer=github.com-tyvt-skills]**: Let me read the main() body section I missed (lines 388-408).
**user [peer=github.com-tyvt-skills]**: if a.selftest:
        selftest()
        return
    if a.check:
        assert EN and ZH, "关键词表为空"
        repos = discover(a.only)
        print(f"check OK: repos={len(repos)} keywords en={len(EN)} zh={len(ZH)} skip={len(SKIP)} cats={len(CAT_RULES)} issuerx={len(ISSUE_PATTERNS)}")
        print("分类:", ", ".join(CAT_RULES))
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
**assistant [peer=github.com-tyvt-skills]**: Now I have the full file picture. Let me verify `check()` accepts the new frontmatter field and confirm config cat names before editing.
**user [peer=github.com-tyvt-skills]**: check at line 49
def check(text):
    fm, body = parse_frontmatter(text)
    errors = []
    if fm is None:
        return None, ["缺少 frontmatter (--- ... ---)"]
    for k in REQUIRED:
        if not fm.get(k):
            errors.append(f"frontmatter 缺必需字段: {k}")
    for name, rx in SENSITIVE:
        if rx.search(text):
            errors.append(f"疑似敏感信息({name})：请改用 {{{{ov_privacy:...}}}} 引用，勿写真实值")
    if len(body.strip()) < 20:
        errors.append("正文过短，疑似空记忆")
    return fm, errors

def main():
    ap = argparse.ArgumentParser(description="Phase0 决策记忆确定性写入")
    ap.add_argument("md", help="带 frontmatter 的决策记忆 markdown 文件")
    ap.add_argument("--check", action="store_true", help="只校验，不写入")
    ap.add_argument("--dry-run", action="store_true", help="打印 ov 命令，不执行")
    args = ap.parse_args()

    text = Path(args.md).read_text(encoding="utf-8")
    fm, errors = check(text)
    if errors:
        print("校验未通过：", file=sys.stderr)
        for e in errors:
            print("  -", e, file=sys.stderr)
        sys.exit(1)
===CONFIG CATEGORIES===
categories:
  issue_id_patterns:          # 抽样自 estate-manage-v3/skills 的 commit message
    - '(?i)\bbug\s*#?\s*(\d{3,6})\b'
    - 'zentao\.zhi\.com/(?:bug|task|story)-view-(\d+)'
    - '禅道(?:任务|需求|bug)\s*#?\s*(\d{3,6})'
  bug_fix:
    uri_prefix: "viking://user/default/memories/entities/bug_fix/"
    signals: {en: [fix, fixed, bug, regression, hotfix, crash], zh: [修复, 修好, 报错, 异常, 崩溃, 缺陷]}
    skip_patterns: []
    limit: 5
  bug_root_cause:
    uri_prefix: "viking://user/default/memories/entities/bug_root_cause/"
    signals: {en: ["root cause", "caused by", race, deadlock], zh: [根因, 原因是, 由于, 竞态, 死锁]}
    skip_patterns: []
    limit: 5
  config:
    uri_prefix: "viking://user/default/memories/entities/config/"
    signals: {en: [config, configure, env, nginx, port, gateway], zh: [配置, 环境变量, 端口, 网关, 域名]}
    skip_patterns: ['^chore\(version\)']
    limit: 5
  deploy_env:
    uri_prefix: "viking://user/default/memories/entities/deploy_env/"
    signals: {en: [deploy, deployment, release], zh: [部署, 上线, 发布, 环境]}
    skip_patterns: []
    limit: 5
**user [peer=github.com-tyvt-skills]**: for name, path in repos:
        w, s = process_repo(name, path, a.dry_run, a.limit, state)
        tw += w
        ts += s
        print(f"[{name}] written={w} skipped={s}")
        if not a.dry_run:
            _state_save(state)
    print(f"[summary] repos={len(repos)} written={tw} skipped={ts}")

if __name__ == "__main__":
    main()
**assistant [peer=github.com-tyvt-skills]**: I need the few lines between selftest branch and the repo loop to place the wiring correctly.
**user [peer=github.com-tyvt-skills]**: print("分类:", ", ".join(CAT_RULES))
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
**assistant [peer=github.com-tyvt-skills]**: I have the full picture. Now making the edits. First, fix `_changed_files` parsing (new selftest will expose the rename-stat bug) and add a testable `--cat` parser.
**user [peer=github.com-tyvt-skills]**: The file D:\repository\skills\scripts\memory-pipeline\extract_decisions.py has been updated successfully.
**assistant [peer=github.com-tyvt-skills]**: The build-gate npm build doesn't apply — this is a pure Python project (handoff/plan both state "build 不适用（纯 Python）"). I'll use `py_compile` as the equivalent check. Continuing edits.
**user [peer=github.com-tyvt-skills]**: The file D:\repository\skills\scripts\memory-pipeline\extract_decisions.py has been updated successfully.
**assistant [peer=github.com-tyvt-skills]**: Now the category path — add `cats_filter` filtering, `changed_files` for root-cause, and URI collection.
**user [peer=github.com-tyvt-skills]**: The file D:\repository\skills\scripts\memory-pipeline\extract_decisions.py has been updated successfully.
**user [peer=github.com-tyvt-skills]**: The file D:\repository\skills\scripts\memory-pipeline\extract_decisions.py has been updated successfully.
**user [peer=github.com-tyvt-skills]**: The file D:\repository\skills\scripts\memory-pipeline\extract_decisions.py has been updated successfully.
**assistant [peer=github.com-tyvt-skills]**: Now update `main()`. Let me read the exact block first.
**user [peer=github.com-tyvt-skills]**: assert classify_categories("chore(version): bump 1.2.3", "env config") == [], "config skip_patterns 失效"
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
    print("selftest OK: 原六项 + 三类召回/禅道id/跨类隔离/decision键不变/分类字段/state 通过")
**user [peer=github.com-tyvt-skills]**: assert all(k in st for k in ("done_sha", "decisions", "category_done", "category_keys")), "state 键缺失"
    print("selftest OK: 原六项 + 三类召回/禅道id/跨类隔离/decision键不变/分类字段/state 通过")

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
        print(f"check OK: repos={len(repos)} keywords en={len(EN)} zh={len(ZH)} skip={len(SKIP)} cats={len(CAT_RULES)} issuerx={len(ISSUE_PATTERNS)}")
        print("分类:", ", ".join(CAT_RULES))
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
**user [peer=github.com-tyvt-skills]**: The file D:\repository\skills\scripts\memory-pipeline\extract_decisions.py has been updated successfully.
**user [peer=github.com-tyvt-skills]**: The file D:\repository\skills\scripts\memory-pipeline\extract_decisions.py has been updated successfully.
**assistant [peer=github.com-tyvt-skills]**: Now extend `selftest()` with offline stub assertions (item 3).

<!-- MEMORY_FIELDS
{
  "event_name": "category_extraction_implemented",
  "goal": "Implement category extraction pipeline",
  "summary": "On 2026-12-10, the peer extended scripts/memory-pipeline/extract_decisions.py with classification categories (bug_fix, bug_root_cause, config, deploy_env), Zentao issue-ID extraction, cross-category dedup isolation, new state keys (category_done, category_keys), config skip_patterns handling, and expanded selftests; the file was updated successfully through several edits and work continued on adding offline stub assertions.",
  "ranges": "0-101",
  "source_extraction_id": "332e369bf5ca4911a5443bdf9f79858a",
  "version": 1,
  "memory_type": "events"
}
-->