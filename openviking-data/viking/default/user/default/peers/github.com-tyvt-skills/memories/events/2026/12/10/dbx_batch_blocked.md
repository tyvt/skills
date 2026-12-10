# Summary
On 2026-12-09, a dbx_execute_batch call failed with SQL_BLOCKED because high-risk SQL was disabled in DBX MCP settings.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...8: - 主控只接收 ≤30 行的结论，并使用 offset/limit 做局部读取。
9: - 主控确需时的直接精确 read/pwsh 属于豁免情形。"""
10: T["107"] = r"""# 摘要
11: 2026-12-09，一次调用 dbx_execute_batch 的尝试失败并报 SQL_BLOCKED，原因是 DBX MCP 设置中禁用了高风险 SQL。
12: # 2026-12-09（星期三）聊天记录：
13: **user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: Error: dbx/dbx_execute_batch reported an error:...

<!-- MEMORY_FIELDS
{
  "event_name": "dbx_batch_blocked",
  "goal": "Record SQL block",
  "summary": "On 2026-12-09, a dbx_execute_batch call failed with SQL_BLOCKED because high-risk SQL was disabled in DBX MCP settings.",
  "ranges": "60-62",
  "source_extraction_id": "32acfde10f4e4158a02727513d967dac",
  "version": 1,
  "memory_type": "events"
}
-->