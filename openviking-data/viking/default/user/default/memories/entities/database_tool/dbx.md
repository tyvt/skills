# DBX
DBX 是通过 `dbx` MCP 工具访问的数据库查询与回写层，当前清单包含 20 个工具。

## 调用与连接
- 省略 `tool` 参数可列出工具；调用单个工具传 `tool=<名字>` 与 `arguments=<参数对象>`；经 `mcp_gateway` 时 `server:"dbx"` 只用于列工具，执行须带 `tool`/`arguments`，SQL 参数名 `sql`。
- `tool:"query"` 无效；每次 `dbx_execute_query` 都带 `connection_name` 或 `connection_id`，标准连接是 `新禅道`。
- 只读数据库连接会拒绝写入尝试。

## 工具能力
- 连接与会话：`dbx_add_connection` 新增连接，`dbx_duplicate_connection` 复制完整设置/凭据/隧道/侧栏组，`dbx_list_connections` 列 ID/名称/组路径/类型/端点/选中库/保存信息，`dbx_list_databases` 按白名单列库，`dbx_open_session` 开固定在单一后端的状态会话并返回 session_id，供 `dbx_execute_query` 执行 `USE`、`SET CATALOG`、会话变量和临时对象操作，`dbx_close_session` 关闭会话释放固定连接。
- 查询与浏览：`dbx_execute_query` 默认返回 100 行、`max_rows` 最多 1000 且更大值被钳制、支持 MongoDB shell 命令，`dbx_query` 仅单条只读 SQL（SELECT/SHOW/DESC/DESCRIBE/EXPLAIN/WITH ... SELECT）并拒绝 INSERT/UPDATE/DELETE，`dbx_execute_and_show` 在 DBX 桌面 UI 执行并显示结果且需 DBX 运行，`dbx_open_table` 在 DBX 桌面打开表且需 DBX 运行，`dbx_get_schema_context` 提供写 SQL 的紧凑表列上下文。
- 批量与搜索：`dbx_execute_batch` 用方言感知解析器拆分多语句并逐条返回结果，`dbx_search_schema` 在单 schema 表名/列名/数据库注释中不区分大小写搜索且最多 250 表，`dbx_list_tables` 列表/视图或 MongoDB 集合，`dbx_describe_table` 取列定义，`dbx_list_routines` 列存储过程/函数，`dbx_get_routine_source` 取完整源码。
- 事务：`dbx_begin_transaction` 在启用事务的原生 MySQL 会话开启事务，`dbx_commit_transaction` 仅在 MySQL 确认 COMMIT 后报告已提交，`dbx_rollback_transaction` 回滚活动事务且写策略撤销后清理仍可用。

## 查询行为
- `dbx_execute_query` 支持分号分隔多语句。
- 禅道链接映射：`m=bug&f=view&bugID=`→`zt_bug`，`m=task&f=view&id=`→`zt_task`，`m=story&f=view&storyID=`→`zt_story`+`zt_storyspec`。
- `steps`/`comment` 单元格可能按约 200 字截断，完整探查与分段规则见「禅道DBX应急SQL与查询优化」。


<!-- MEMORY_FIELDS
{
  "category": "database_tool",
  "name": "dbx",
  "source_extraction_id": "768c9c4f884a4f19af50142263631755",
  "version": 2,
  "memory_type": "entities"
}
-->