# extract decisions.py（实体记录）
该脚本位于 `scripts/memory-pipeline`，是 Phase 2 从 Git 提交提取决策与分类记忆候选并经 ov CLI 写入和回读校验的工具。

## 定位与配置
- 路径为 `D:\repository\skills\scripts\memory-pipeline\extract_decisions.py`，argparse 描述为 "Phase 2 decision-memory extraction"；读取提交消息和变更文件并输出带 frontmatter 的 Markdown；导入 argparse/hashlib/json/re/subprocess/sys/tempfile/time/pathlib.Path/yaml，并从 write_memory 导入 ov/check/URI_PREFIX。
- 需要 PyYAML，缺失时退出码 2；ROOT 为脚本父目录，CFG 为 `config.yaml`（yaml.safe_load），STATE 为 `scripts/memory-pipeline/extract_state.json`；关键词来自 `keywords.decision_signals.en/zh`，skip 模式来自 config，决策 skip 模式排除 version、docs、formatting 提交。
- 复用 write_memory 的 ov()/check()/URI_PREFIX 及 config.yaml 的关键词/去重/增量设置，形成 Git 关键词召回、结构化草稿、ov 语义去重、确定性写入链路；2026-12-10 用户选择三个扩展分类，decision 路径与键保持不变。
- 参数为 --check、--selftest、--only（仓库名或 group/name）、--dry-run、--wait、--limit（int，默认 MAX_PER_REPO=20）、--cat（bug_fix/bug_root_cause/config/deploy_env/decision，默认全部）；非法 --cat 退出码 2，示例有 `--only <repo> --dry-run`、`--only <repo> --wait`、`--wait --limit 20`。
- 脚本层 --wait 表示实际执行写入，但内部 ov 写入不带 ov 的 --wait，以避免服务端语义处理造成的误超时并依赖 verify_written。

## 分类、去重与写入路径
- CAT_RULES 由 bug_fix、bug_root_cause、config、deploy_env 加单独的 decision 构成，各自 uri_prefix/signals/skip_patterns/limit 来自 config.yaml；`^chore\(version\)` 阻止版本 bump 被归为 config。
- classify_categories 允许一条提交多分类并排除 decision；extract_issue_ids 从 `bug #NNN`、ZenTao 视图 URL、中文任务/需求/缺陷引用中提取并按数值排序禅道 bug/task ID。
- dedup_key(subject, body) 取 subject+body[:200]，小写化，把标点/非 CJK 替换为空格，去掉 the/a/of/and/to/in/for/改为/决定 和单字，再对排序唯一词做 sha1(...).hexdigest()[:16]；docstring 称其为评审 P1 的主题+结论语义归一。
- 2026-12-12 自检发现 dedup_key 会过滤单字词（`len(w)>1`），以 C/D 单字区分的 subject 会折叠；无正文用例因此改用多字符区分 token。
- 跨分类去重按分类给键加前缀，相同文本会得到不同 bug_fix/config 键；`0 results` 与 `Ranked by relevance` 回显不算命中，_dedup_hit 丢弃以 `cmd:` 开头的行（该回显总含 dedup_key），只认结果体中 `dedup_key:` 行；_ov_search_dup 运行 `ov search dedup_key:{ck} --limit 3`，异常时返回 False。
- 只有 bug_root_cause 调 `_changed_files(path, sha)`：执行 `_git(cwd, "show", "--stat", "--format=", sha)`，最多列 12 个文件，rename 取新路径并重建 `{old => new}` 目录前缀，解析管道分隔 stat 行，Git 失败或无文件则告警并返回空，多个文件以逗号连接。
- process_repo(name, path, dry, limit, state, cats_filter=None, pending_uris=None) 用 `_git(path, "log", "--pretty=format:%H%x1f%ad%x1f%s%x1f%b%x1e", "--date=short")` 取日志并按 `\x1e`/`\x1f` 拆成 sha/date/subject/body；接受空 cats_filter/pending_uris 默认值，跳过 done_sha，每仓最多 200 条，非 dry-run 才保存状态；decision 路径仅 want_decision 且 is_decision(msg) 时进入，分类路径处理非 decision 提交并按 cats_filter 过滤，空分类则 continue。
- 2026-12-12 无正文记录解析修复：`rec.strip()` 已去掉尾部 `\x1f`（Python 视其为空白），空正文带尾空段成 4 段、无尾空段成 3 段；:296 改为 `parts = rec.split("\x1f", 3)`，`len(parts)<3` 才 continue（解析残片不计 skipped），`len(parts)==3` 追加空 body 补齐 4 段，不再对 parts[3] 做 rstrip。
- decision 路径用 dedup_key，命中 state["decisions"] 或 _ov_search_dup 时记 done_sha 并 skipped；make_memory 后 check 失败 skipped；dry-run 打印 ov write；非 dry 写 `{URI_PREFIX}{did}.md`，_write_commit 返回 "failed" 时 skipped 且不标 done 以便下轮重试，否则加入 pending_uris、done_sha、decisions[ck]。
- 分类路径提取 issue 并生成 `src_issue`（逗号连接或 None），逐类用 marker=`f"{sha}:{cat}"`、cck=`f"{cat}:{dedup_key(subject, body)}"` 去重；check 失败 skipped；dry-run 打印 uri；非 dry 写 `{rule['uri']}{did}.md`，失败不标 category_done，成功加入 pending_uris、category_done[marker]、category_keys[cck]；decision 达 limit 时 break，分类达 limit 时直接 return。

## 写入可靠性与校验
- _write_with_retry（自 2026-12-11）为 ok/pending/failed 三态：提交 `ov write --from-file` 不带 --wait 以避开误超时；TimeoutExpired=pending，输出 `[pending] uri=... write timeout -> defer to readback` 且不抛出；消息含 "OpenViking API Error" 或 "timeout" 的瞬时 RuntimeError 重试（retries=3、delay=2），最终失败或非瞬时错误抛出；2026-12-12 selftest 已三态覆盖：TimeoutExpired 返回 pending 并打印回读延迟提示，硬失败返回 failed 且不抛，正常提交返回 ok。
- verify_written 每批 20 个 URI 读取，重试 3 次、间隔 2 秒；输出无 NOT_FOUND/not found 视为成功，失败 URI 汇总并打印 `[verify-failed]` 与 `[verify-summary] failed=<n> / total=<n>` 后返回失败列表；selftest 证明抖动读可成功、恒定失败返回全部 URI；_write_commit 把 Markdown 写入 UTF-8 临时 .md（delete=False），调用 _write_with_retry，并在 finally 中 unlink；:316/:356 两个调用点现在只在 "failed" 时 skipped，"ok"/"pending" 保持原记账。
- 2026-12-12 新增模块级 `SKIP_REASONS`（4 键 dup/check_fail/write_failed/no_signal，分别记 decision+分类查重、两处 check() 拒绝、两处 _write_commit 写失败、classify_categories 无命中）；process_repo 入口按仓重置，两个 return 点断言 `skipped == sum(SKIP_REASONS.values())`，main 每仓打印 reasons=...；skipped 计跳过次数非 sha 数（同一 sha 命中多类查重可计多次）。

## 状态与格式
- --check 在发现仓库前断言中英关键词非空，报告仓库/关键词/skip/cats/issuerx 数量和前五个名称、分类列表，打印 `check OK: repos=... keywords en=... zh=... skip=... cats=... issuerx=...`；main 解析分类，selftest/check 提前返回，传入 cats_filter/pending_uris，非 dry 写后运行 verify_written，加载状态、发现并处理仓库，打印 written/skipped、reasons 与汇总，无仓库且 stderr 有内容时退出码 1。
- make_memory 由 sanitized repo+sha[:8] 生成 did：无分类保留 5 字段 decision 格式与 `r-aaaaaaaa`（无 memory_type/source_issue），有分类则追加后缀如 `-bug_fix` 并加 `memory_type: bug_fix`、提供时加 `source_issue: 40438` 与 changed_files，decision 路径不传 memory_type；check 拒绝密码等明文敏感值，密钥需用 ov_privacy 引用；state 键为 done_sha/decisions/category_done/category_keys，category_done 为 `f"{sha}:{cat}"`。

- 测试与提交历史见「决策提取测试历史」。
- 2026-12-12 自检验证：`py_compile` 通过；首次 selftest 因单字 token 折叠失败（实际 w=1/cap=1/p=1），改为多字符 token 后 `selftest OK`、`SELFTEST_EXIT=0`；预期 stderr 包含 changed-files 告警、pending、hard-fail 与 verify-failed 汇总日志。

<!-- MEMORY_FIELDS
{
  "category": "scripts",
  "name": "extract_decisions_py",
  "source_extraction_id": "c4f31b91b2724d38b1c32359c38d7f17",
  "peer_id": "github.com-tyvt-skills",
  "source_extraction_ids": [
    "6be1a7642a2d4ae18b62a6e0154b117c",
    "fbbba6cacc1e435e81bf7a2d040898cd"
  ],
  "version": 17,
  "memory_type": "entities"
}
-->