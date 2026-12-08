# DBX

DBX is a database tool exposing 20 tools, each invoked by passing `tool=<name>` and `arguments=<parameter object>`.

## Connection And Session Tools
- dbx_add_connection: Add a new database connection to DBX.
- dbx_duplicate_connection: Duplicate a DBX connection with its complete settings, credentials, tunnels, and sidebar group.
- dbx_list_connections: List configured database connections, returning connection IDs, names, group paths, database types, endpoints, selected databases, and saved connection settings.
- dbx_open_session: Open a stateful query session pinned to one backend connection and return a session ID for dbx_execute_query; supports USE, SET CATALOG, session variables, and temporary tables.
- dbx_close_session: Close a stateful query session and release its pinned backend connection.

## Query And Execution Tools
- dbx_execute_query: Execute a SQL query on a connection (default 100 rows; max_rows returns up to 1000 rows, larger values are clamped; MongoDB shell commands are supported).
- dbx_execute_batch: Execute a SQL script with multiple statements in one call and return a result per statement, splitting statements with a database-dialect-aware parser.
- dbx_execute_and_show: Execute a SQL query in the DBX desktop app UI and show results there; requires DBX to be running.
- dbx_query: Run a single read-only SQL statement, accepting only SELECT, SHOW, DESC/DESCRIBE, EXPLAIN, and WITH ... SELECT, not INSERT/UPDATE/DELETE.
- dbx_open_table: Open a table in the DBX desktop app; requires DBX to be running.

## Schema And Metadata Tools
- dbx_describe_table: Get column definitions for a table.
- dbx_get_schema_context: Get compact table and column context for writing SQL.
- dbx_list_databases: List database names available through a connection; when a database allowlist is configured, returns only databases allowed by DBX MCP settings.
- dbx_list_routines: List stored procedures and functions for a database schema.
- dbx_list_tables: List tables and views, or collections for a MongoDB database.

## Transaction, Routine And Search Tools
- dbx_begin_transaction: Begin a transaction on a transaction-enabled native MySQL session.
- dbx_commit_transaction: Commit the active transaction; committed is reported only after MySQL acknowledges COMMIT.
- dbx_rollback_transaction: Roll back the active transaction; cleanup remains available after write-policy revocation.
- dbx_get_routine_source: Get the full source text of a stored procedure or function.
- dbx_search_schema: Search one database schema for a case-insensitive keyword in table names, column names, and database comments, searching up to 250 tables.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "category": "database_tool",
  "name": "dbx",
  "source_extraction_id": "36fc1ed6644843dcb13c7428c390d9db",
  "version": 1,
  "memory_type": "entities"
}
-->