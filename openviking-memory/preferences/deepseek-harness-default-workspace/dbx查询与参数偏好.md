---
audit_status: valid
last_checked: 2026-11-28T14:20:17+08:00
verdict_note: skills/zentao-analyzer/zentao-resolve.mjs 存在，印证记忆所述封装；其余为 DBX 操作约定，无相反证据。
---
- DBX 查询前先查数据字典：ALL_TABLES / ALL_TAB_COLUMNS 各一次，替代多次表名/列名试错；Dameng 上 dbx_list_tables 的 pattern 参数会被忽略，直接查目录 SQL（SELECT TABLE_NAME FROM USER_TABLES WHERE TABLE_NAME LIKE '%X%'；列信息查 ALL_TAB_COLUMNS WHERE OWNER='<schema>' AND TABLE_NAME='<t>'）。
- dbx_execute_query 即使传了 session_id 仍必须传 connection_id，且首次调用也必须带 connection_id，否则 CONNECTION_NOT_FOUND；INSERT zt_action 严格照抄 14 列（files 列用 NULL 占位，列数不匹配是高频错误）。
- dbx_query 的参数名是 `sql` 而非 `query`；传 `query` 会报 failed to deserialize parameters: missing field `sql`（2026-12-08 实证），改用 `sql` 后查询正常返回。
- DBX connection_name 第三次复发（2026-11-10）证明文档约束对「顺手省略参数」行为无效；用户偏好用脚本或参数校验机制替代文档提醒（已封装 zentao-resolve.mjs）。
- DBX steps/comment 字段被 MCP 按 cell 200 字截断，应使用 UNION ALL 每段一行或 dbx_execute_and_show 拿全量，避免 SUBSTRING 分段仍不全。
- OpenViking detail 配置仅支持 mode=context；配 mode=list 会报 INVALID_ARGUMENT。
- In DBX transaction writes, every dbx_execute call also needs connection_id together with session_id, not only query calls.
- On Dameng, `left` is a reserved word; wrap it in backticks when used as a column alias or other SQL identifier.
- DBX transactions block aggregate queries such as SUM/CASE; review rows one by one inside the transaction and verify counts and sums with an independent connection after commit.

<!-- MEMORY_FIELDS
{
  "user": "deepseek-harness-default-workspace",
  "topic": "DBX查询与参数偏好",
  "source_extraction_id": "c38e35249c904b7c9596ce681676718e",
  "version": 4,
  "memory_type": "preferences"
}
-->