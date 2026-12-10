# Summary
On 2026-12-10, the assistant completed wiring three changes into scripts/memory-pipeline/extract_decisions.py: main() now validates a --cat whitelist (invalid values exit 2), passes cats_filter and pending_uris, and runs verify_written readback after writing; only the bug_root_cause category path calls _changed_files(path, sha), whose git rename and {old => new} parsing was fixed with a git-failure warning; decision and category write URIs are collected into pending_uris.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: pwsh-a5194211982840c0 [pwsh] killed — cd 'D:\repository\skills\scripts\memory-pipeline' 2>$null; cd 'D:\repository\skills\scripts\memory-pipeline' -ErrorAction SilentlyContinue; cd 'D:\repository\skills\scripts\memory-pipeline' -ErrorAction SilentlyContinue; cd 'D:\repository\skills\scripts\memory-pipeline'; $env:PYTHONIOENCODING='utf-8'; python extract_decisions.py --help > $null 2>&1; python extract_decisions....
...
**assistant [peer=github.com-tyvt-skills]**: **链路终止（任务完成）—— 第4节未完成项已全部清空，不排下一跳。**

**完成判定对照**：三项改动接线完成 ✓ / selftest+单仓小批+stats 全绿 ✓ / commit + push origin/main ✓ / verify_failed=0 ✓

**关键改动**（`scripts/memory-pipeline/extract_decisions.py`）：
- `main()` 接入 `--cat` 白名单校验（非法值 exit 2）、传 `cats_filter`/`pending_uris`、末尾 `verify_written` 回读
- 分类路径仅 `bug_root_cause` 传 `_changed_files(path, sha)`；decision 与分类写入 URI 均收集进 `pending_uris`
- 修复 `_changed_files` rename/`{old => new}` 解析 + git 失败回退告警
- selftest 扩展离线 stub：rename/空格路径、白名单、cats 双路过滤、pending 收集、TimeoutExpired 交回读、回读失败注入

**验证证据**：
- `py_compile` + `--selftest` 全绿...

<!-- MEMORY_FIELDS
{
  "event_name": "decisions_cat_wiring",
  "goal": "Wire category filtering into extractor",
  "summary": "On 2026-12-10, the assistant completed wiring three changes into scripts/memory-pipeline/extract_decisions.py: main() now validates a --cat whitelist (invalid values exit 2), passes cats_filter and pending_uris, and runs verify_written readback after writing; only the bug_root_cause category path calls _changed_files(path, sha), whose git rename and {old => new} parsing was fixed with a git-failure warning; decision and category write URIs are collected into pending_uris.",
  "ranges": "0-2,6-9",
  "source_extraction_id": "9ba8ec4aefae451faa1c4a4bbd4e760c",
  "version": 1,
  "memory_type": "events"
}
-->