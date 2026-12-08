# DBX 工具集
DBX 数据库操作 MCP 服务提供的 18 个工具及其调用约定。

## 连接与会话
- dbx_add_connection 新增数据库连接；dbx_duplicate_connection 完整复制连接（设置、凭据、隧道、侧边栏分组）
- dbx_open_session 开启绑定到单一后端连接的有状态查询会话，返回 session ID，支持 USE、SET CATALOG、会话变量与临时对象；dbx_close_session 关闭会话并释放绑定的后端连接
- dbx_list_connections 列出已配置连接（ID、名称、分组路径、数据库类型、端点、所选数据库、已保存连接等）；dbx_list_databases 列出连接可用数据库名（有允许列表时仅返回允许的库）

## 查询与执行
- dbx_execute_query 在连接上执行 SQL（默认 100 行，max_rows 最多 1000 行，更大值截断；支持 MongoDB shell 命令）
- dbx_execute_batch 一次执行含多条语句的 SQL 脚本并逐条返回，按方言解析器拆分语句；dbx_execute_and_show 在 DBX 桌面应用 UI 执行 SQL 并展示结果（需 DBX 运行）
- dbx_open_table 在 DBX 桌面应用打开表（需 DBX 运行）

## 事务管理
- dbx_begin_transaction 在启用事务的原生 MySQL 会话上开启事务
- dbx_commit_transaction 提交活动事务，仅在 MySQL 确认 COMMIT 后才报告 committed；dbx_rollback_transaction 回滚活动事务，写策略撤销后仍可清理

## 元数据与调用
- dbx_describe_table 获取表的列定义；dbx_get_schema_context 获取紧凑表/列上下文以辅助写 SQL
- dbx_get_routine_source 获取存储过程或函数的完整源码；dbx_list_routines 列出数据库 schema 的存储过程和函数；dbx_list_tables 列出连接的表和视图
- 调用约定：传 tool=<工具名> 和 arguments=<参数对象>

<!-- MEMORY_FIELDS
{
  "peer_id": "deepseek-harness-default-workspace",
  "category": "工具",
  "name": "dbx工具集",
  "source_extraction_id": "9efc70912b014330ae13e8fba2d995cd",
  "version": 1,
  "memory_type": "entities"
}
-->