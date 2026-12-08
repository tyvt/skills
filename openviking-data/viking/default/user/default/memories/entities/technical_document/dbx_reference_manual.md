# DBX Reference Manual
The DBX reference manual is a Zentao Analyzer reference file for DBX queries and write-back work.

## Location and Tools
- It is located at `D:\repository\skills\zentao-analyzer\references\dbx.md` (also `dsh/skills/zentao-analyzer/references/dbx.md`, where `.dsh` is a symlink to that directory), was split from `SKILL.md`, and is readable only for DBX query or write-back work, not with the entry skill; each forbidden pattern may be retried once, and after a second failure switch SQL or tool.
- For Dameng table discovery, query `SELECT OWNER,TABLE_NAME FROM ALL_TABLES WHERE TABLE_NAME LIKE '%<keyword>%'`; `dbx_list_tables` ignores patterns and unqualified business tables give an invalid table name. For columns, use `SELECT COLUMN_NAME,DATA_TYPE FROM ALL_TAB_COLUMNS WHERE OWNER='<schema>' AND TABLE_NAME='<table>'`; `dbx_describe_table` needs an explicit owner or returns `No columns found`, so prefer `ALL_TAB_COLUMNS`; order structure by `COLUMN_ID` and sample rows with `ROWNUM=1` or `LIMIT 1`.
- Every `dbx_execute_query` needs `connection_name` or `connection_id`, even with `session_id`; missing `connection_name` causes `CONNECTION_NOT_FOUND`. With `mcp_gateway`, `server:"dbx"` only lists tools, so execution must pass `tool` and `arguments` with the SQL parameter named `sql`, for example `mcp_gateway {"server":"dbx","tool":"dbx_execute_query","arguments":{"connection_name":"新禅道","sql":"<SQL>"}}`; setting `tool` to `query` reports `tool not found`.
- Merge multiple queries for the same connection and object into one semicolon-separated multi-statement instead of several small probes.

## Reading Details and Root Cause
- Zentao detail links map `m=bug&f=view&bugID=` to `zt_bug`, `m=task&f=view&id=` to `zt_task`, and `m=story&f=view&storyID=` to `zt_story` plus `zt_storyspec`.
- `steps`/`comment` cells truncate near 200 characters; check `LENGTH` and read segments with `ceil(L/500)`, `UNION ALL` one row per segment, or `dbx_execute_and_show`, then use `git log` if still incomplete.
- `action='commented'` entries are requirement changes or backend notes; read them fully, prioritize comments later than opening over `steps`, and copy interface paths, parameters, and field names verbatim before reading code.
- For child tasks with `parent>0` or empty bodies, check parent tasks and `zt_storyspec.spec`; for cross-project reuse, use `git log --grep=<keyword>`.
- Root-cause order is symptom, then real data, then code; bug6369 was stuck on `SELECT PLAN_FILE_URL`, so verify field names, enums, and return structures with `SELECT` before reasoning.

## Write-back Rules
- Task write-back cannot only write a comment: complete the task, fill work hours, and assign the creator; `zentao-resolve.mjs` handles only bugs (`objectType='bug'`), while tasks require independent transaction SQL or a new script needing `plan_review` and manual confirmation.
- Task completion uses `status='done'` from `wait/doing/done/closed/cancel/pause`, not `finished`; write `finishedBy`, `finishedDate`, `left=0`, and `consumed`.
- Work hours update `zt_task.consumed/left/estimate` and `zt_taskestimate(task,date,left,consumed,account,work,order)`, where `account` is the operator and `work` is the content; assign to the creator via `assignedTo=openedBy` and sync `assignedDate`; `zt_action` with `objectType='task'` uses `finished`/`recordworkhour`/`assigned`, `commented` cannot substitute, and before submission recheck `status`/`consumed`/`left`/`assignedTo`.
- `zt_bug` fields include `id,title,status,severity,openedBy,openedDate,resolvedBy,resolvedDate,resolution,resolvedBuild,assignedTo,product,project,execution` (it has `resolvedBuild` but no `build` column); status flows `active -> resolved -> closed`; resolutions are `bydesign`, `duplicate`, `external`, `fixed`, `notrepro`, `postponed`, `willnotfix`, and `productized`.

## Emergency SQL
- Writes require a transaction: `dbx_open_session(enable_transactions=true)`, `dbx_begin_transaction`, write, verify with `SELECT`, then commit or rollback.
- Appendix A is only for when `zentao-resolve.mjs` is missing and must not be skipped: `dbx_open_session(enable_transactions=true)`, `dbx_begin_transaction`, `UPDATE` plus `INSERT` in the same session, `SELECT` verification inside the transaction, `commit`, then close after verification without a session.
- `INSERT zt_action` must use exactly 14 columns with `files` as `NULL`; column count mismatches caused bug6369/bug6401.
- Bug resolution SQL writes `extra=resolution`, `vision='rnd'`, backticks around `read`, allows `product` to be numeric or comma-wrapped, and uses a 14-column HTML comment covering root cause, fix, and verification evidence such as build time, deployment site, and commit.

<!-- MEMORY_FIELDS
{
  "category": "technical_document",
  "name": "dbx_reference_manual",
  "source_extraction_id": "01bfaafe6b6446599498ebf709d62fbc",
  "version": 2,
  "memory_type": "entities"
}
-->