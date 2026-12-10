# DBX（实体记录）
DBX is the database query and write-back tool used by the zentao-analyzer skill.
## Invocation
- In mcp_gateway, server "dbx" only lists tools; execution requires tool and arguments, with SQL passed as the sql parameter.
- Use the fixed mcp_gateway template with tool "dbx_execute_query", connection_name "新禅道", and sql; tool "query" returns tool not found.
- Every dbx_execute_query call must include connection_name or connection_id; omitting it causes CONNECTION_NOT_FOUND.
## Queries
- For Dameng table discovery, use "SELECT OWNER, TABLE_NAME FROM ALL_TABLES WHERE TABLE_NAME LIKE '%<keyword>%'" instead of dbx_list_tables; for bug6369 and bug6401 the pattern is ignored, and querying business tables without schema reports an invalid table name.
- After finding the schema, use "SELECT COLUMN_NAME, DATA_TYPE FROM ALL_TAB_COLUMNS WHERE OWNER='<schema>' AND TABLE_NAME='<table>'"; prefer ALL_TAB_COLUMNS over dbx_describe_table, which needs an explicit owner or returns No columns found.
- Long steps/comment cells truncate at about 200 characters and SUBSTRING segmentation is incomplete; use UNION ALL rows or dbx_execute_and_show, then git log if still incomplete.
- Merge multiple queries for the same connection and object into one semicolon-separated multi-statement SQL call.
## Transactions
- Read-only connections reject writes; use dbx_open_session(enable_transactions=true), dbx_begin_transaction, write, recheck, then dbx_commit_transaction or rollback.
- During transactions, include the same session_id and connection for UPDATE and INSERT, and SELECT-recheck status, consumed, left, and assignedTo before commit.
- After commit, recheck once without a session and close the session.
## Debugging
- Each prohibition may be retried once; after the second failure, switch SQL or tool.
- Root-cause order is symptoms, then real data, then code; uncertainty about field names, enums, or return structures is a blocker, not a suggestion.
- Read commented actions before modifying a bug because they may contain requirement changes or backend notes; later comments override steps, and API paths, input parameters, and field names should be copied verbatim before checking code.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "tool",
  "name": "dbx",
  "source_extraction_id": "ce682d560890436c939c283f5a8f130b",
  "version": 1,
  "memory_type": "entities"
}
-->