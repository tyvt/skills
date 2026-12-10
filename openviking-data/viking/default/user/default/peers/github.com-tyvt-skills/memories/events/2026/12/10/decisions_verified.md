# Summary
On 2026-12-10, verification of the extract_decisions.py changes passed: py_compile and --selftest were green with offline stubs for renames, space paths, whitelist, dual-path cats filtering, pending collection, TimeoutExpired readback, and injected readback failures; a single-repo small batch on estate-manage/data-property with --cat bug_root_cause wrote 1 item with verify_failed=0 and MCP readback confirmed the changed_files frontmatter; memory_audit.py stats showed total 6241, invalid 0, coverage 89.5% with no regression; --cat bogus correctly exited 2.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...$env:PYTHONIOENCODING='utf-8'; python extract_decisions.py --help > $null 2>&1; python extract_decisions.py --only estate-manage/data-property --cat config --dry-run --limit 3 2>&1 | Select-Object -First 8; Write-Output "EXIT=$LASTEXITCODE"
...
**assistant [peer=github.com-tyvt-skills]**: ...- selftest 扩展离线 stub：rename/空格路径、白名单、cats 双路过滤、pending 收集、TimeoutExpired 交回读、回读失败注入

**验证证据**：
- `py_compile` + `--selftest` 全绿
- 单仓小批 `estate-manage/data-property --cat bug_root_cause`：written=1，**verify_failed=0**；MCP 回读确认 `changed_files: .../RLockUtil.java` frontmatter 落库
- `memory_audit.py stats`：total 6241 / invalid 0 / coverage 89.5%，无回归
- `--cat bogus` 正确报错退出（exit 2）

**一处偏差需说明**：计划的 `--cat config --dry-run` 因 `ov search` embedding 服务（LiteLLM/Ollama）不可用而挂起，按交接文档「禁止慢 dry-run、用本地 stub 代替」中止；...

<!-- MEMORY_FIELDS
{
  "event_name": "decisions_verified",
  "goal": "Verify extractor changes passed",
  "summary": "On 2026-12-10, verification of the extract_decisions.py changes passed: py_compile and --selftest were green with offline stubs for renames, space paths, whitelist, dual-path cats filtering, pending collection, TimeoutExpired readback, and injected readback failures; a single-repo small batch on estate-manage/data-property with --cat bug_root_cause wrote 1 item with verify_failed=0 and MCP readback confirmed the changed_files frontmatter; memory_audit.py stats showed total 6241, invalid 0, coverage 89.5% with no regression; --cat bogus correctly exited 2.",
  "ranges": "2-3,9-12",
  "source_extraction_id": "9ba8ec4aefae451faa1c4a4bbd4e760c",
  "version": 1,
  "memory_type": "events"
}
-->