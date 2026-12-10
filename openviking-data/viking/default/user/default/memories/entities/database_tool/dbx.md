# 记录 DBX（实体记录）


# DBX
DBX 是通过 `dbx` MCP 工具访问的数据库查询与回写层。

## 访问
- 仅在列举工具时对 `mcp_gateway` 使用 `server: "dbx"`；执行需带 `tool`、`arguments` 以及作为 `sql` 的 SQL。
- 每次 `dbx_execute_query` 都要带 `connection_name` 或 `connection_id`；标准连接是 `新禅道`。
- 使用 `tool: "query"` 无效；应使用 `tool: "dbx_execute_query"` 并配 `arguments.sql`。
- 在达梦上，用 schema owner 通过 `ALL_TABLES` 找表、通过 `ALL_TAB_COLUMNS` 找列。
- 在新禅道 MySQL 上，用 `information_schema.COLUMNS` 检查列。

## 查询行为
- `dbx_execute_query` 支持分号分隔的多语句 SQL。
- URL 映射到表：bug 视图对应 `zt_bug`，task 视图对应 `zt_task`，story 视图对应 `zt_story` 加 `zt_storyspec`。
- 较长的 `steps` 和 `comment` 单元格在单元格输出中可能被截断。
- `dbx_describe_table` 需要显式 owner；可用时优先用 `ALL_TAB_COLUMNS`。

## 回写行为
- 写入需要事务：开启启用事务的会话、begin、写入、用 SELECT 验证、commit 或 rollback，然后关闭。
- commit 后再在无会话状态下复核一次。
- `INSERT zt_action` 恰好使用 14 列，`files` 设为 NULL；`extra` 存解决结果，`read` 用反引号包住，`vision` 为 `rnd`。
- `product` 可为纯数字，也可为与该产品其他 bug 一致的逗号包裹值。
- 只读数据库连接会拒绝写入尝试。

<!-- MEMORY_FIELDS
{
  "category": "database_tool",
  "name": "dbx",
  "source_extraction_id": "4a4a1bb3532e4fef98132e327109731a",
  "version": 1,
  "memory_type": "entities"
}
-->