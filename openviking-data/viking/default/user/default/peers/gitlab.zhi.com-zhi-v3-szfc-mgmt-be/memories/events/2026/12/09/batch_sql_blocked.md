# Summary
On 2026-12-09, an attempt to call dbx_execute_batch failed with SQL_BLOCKED because high-risk SQL is disabled in DBX MCP settings.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: Error: dbx/dbx_execute_batch reported an error:
Error [SQL_BLOCKED]: High-risk SQL is disabled in DBX MCP settings.

<!-- MEMORY_FIELDS
{
  "event_name": "batch_sql_blocked",
  "goal": "Record batch SQL failure",
  "summary": "On 2026-12-09, an attempt to call dbx_execute_batch failed with SQL_BLOCKED because high-risk SQL is disabled in DBX MCP settings.",
  "ranges": "18",
  "source_extraction_id": "9ec7eb626aaa4bf9830ac84b9372aeb3",
  "version": 1,
  "memory_type": "events"
}
-->