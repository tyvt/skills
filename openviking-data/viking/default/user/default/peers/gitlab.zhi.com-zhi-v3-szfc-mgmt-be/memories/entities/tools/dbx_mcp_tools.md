# DBX MCP Tools
The DBX MCP toolset exposes 20 database connection, query, schema, and transaction tools.

## Connections and Sessions
- `dbx_add_connection` adds a new database connection; `dbx_duplicate_connection` duplicates a connection with complete settings, credentials, tunnels, and sidebar group; `dbx_list_connections` lists configured connections with IDs, names, group paths, database types, endpoints, selected databases, and saved connection settings.
- `dbx_open_session` opens a stateful query session pinned to one backend connection and returns a session ID for `dbx_execute_query` with `USE`, `SET CATALOG`, session variables, and temp objects; `dbx_close_session` closes a stateful query session and releases its pinned backend connection.

## Query and Transactions
- `dbx_execute_query` runs a SQL query on a database connection, with a default of 100 rows, `max_rows` up to 1000 rows, larger values clamped, and MongoDB shell commands mentioned in its description.
- `dbx_query` runs a single read-only SQL statement; only `SELECT`, `SHOW`, `DESC`/`DESCRIBE`, `EXPLAIN`, and `WITH ... SELECT` are accepted, while `INSERT`/`UPDATE`/`DELETE` are not.
- `dbx_execute_batch` executes a SQL script with multiple statements in one call and returns a result per statement; statements are split with a database-dialect-aware parser.
- `dbx_execute_and_show` executes a SQL query in the DBX desktop app UI and shows results there, requiring DBX to be running; `dbx_open_table` opens a table in the DBX desktop app, also requiring DBX to be running.
- `dbx_begin_transaction` begins a transaction on a transaction-enabled native MySQL session; `dbx_commit_transaction` commits the active transaction and reports committed only after MySQL acknowledges COMMIT; `dbx_rollback_transaction` rolls back the active transaction and cleanup remains available after write-policy revocation.

## Schema and Metadata
- `dbx_describe_table` gets column definitions for a table; `dbx_get_schema_context` gets compact table and column context for writing SQL; `dbx_search_schema` searches one database schema case-insensitively in table names, column names, and database comments, up to 250 tables.
- `dbx_list_databases` lists database names available through a connection and honors the DBX MCP settings allowlist; `dbx_list_tables` lists tables and views, or collections for a MongoDB database; `dbx_list_routines` lists stored procedures and functions for a database schema; `dbx_get_routine_source` gets full source text of a stored procedure or function.

## Usage Facts
- To call a DBX tool, pass `tool=<name>` and `arguments=<parameter object>`.
- On 2026-12-09, `dbx_execute_batch` returned `SQL_BLOCKED` because high-risk SQL is disabled in DBX MCP settings.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "tools",
  "name": "dbx_mcp_tools",
  "source_extraction_id": "9ec7eb626aaa4bf9830ac84b9372aeb3",
  "version": 1,
  "memory_type": "entities"
}
-->