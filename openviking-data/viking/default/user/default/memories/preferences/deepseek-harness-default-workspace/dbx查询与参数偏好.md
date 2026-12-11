- Wants DBX data dictionary queries to come first: ALL_TABLES and ALL_TAB_COLUMNS once each, instead of repeated table or column name trial and error.
- On Dameng, treats dbx_list_tables pattern as ignored and uses catalog SQL directly: `SELECT TABLE_NAME FROM USER_TABLES WHERE TABLE_NAME LIKE '%X%'` and queries ALL_TAB_COLUMNS WHERE OWNER='<schema>' AND TABLE_NAME='<t>' for columns.
- Always passes connection_id with session_id for dbx_execute_query and every dbx_execute call in transaction writes, including the first call; otherwise CONNECTION_NOT_FOUND occurs.
- For INSERT zt_action, copies the 14 columns exactly and uses NULL for the files column; column-count mismatch is a frequent error.
- Uses `sql`, not `query`, as the dbx_query parameter; `query` causes "failed to deserialize parameters: missing field `sql`", while `sql` returns normally.
- After a third recurrence of omitted DBX connection_name, documentation reminders are considered ineffective; prefers scripts or parameter validation, already encapsulated in `skills/zentao-analyzer/zentao-resolve.mjs`.
- For DBX steps/comment fields truncated by MCP at 200 characters per cell, uses UNION ALL with one row per segment or dbx_execute_and_show for full content; SUBSTRING segmentation remains incomplete.
- Uses OpenViking detail with mode=context only; mode=list causes INVALID_ARGUMENT.
- On Dameng, wraps `left` in backticks when used as a column alias or other SQL identifier because it is reserved.
- In DBX transactions, avoids aggregate queries such as SUM/CASE; reviews rows one by one and verifies counts and sums with an independent connection after commit.

<!-- MEMORY_FIELDS
{
  "user": "deepseek-harness-default-workspace",
  "topic": "DBX查询与参数偏好",
  "source_extraction_id": "5b770279babb48a7a728f421a7640c96",
  "version": 5,
  "memory_type": "preferences"
}
-->