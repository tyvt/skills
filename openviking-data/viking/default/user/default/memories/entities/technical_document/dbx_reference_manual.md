
# DBX 数据库工具 参考手册
The DBX reference manual is a Zentao Analyzer reference file for DBX queries and write-back work.

## 位置与工具
- Path: `D:\repository\skills\zentao-analyzer\references\dbx.md` (also `dsh/skills/zentao-analyzer/references/dbx.md`; `.dsh` is a symlink to that directory). Split from `SKILL.md`; read only for DBX query/write-back work, not the entry skill. Each forbidden pattern can be retried once; after a second failure switch SQL or tool.
- Dameng tables: `SELECT OWNER,TABLE_NAME FROM ALL_TABLES WHERE TABLE_NAME LIKE '%<keyword>%'`; `dbx_list_tables` ignores patterns and unqualified business tables give an invalid table name. Columns: `SELECT COLUMN_NAME,DATA_TYPE FROM ALL_TAB_COLUMNS WHERE OWNER='<schema>' AND TABLE_NAME='<table>'`; `dbx_describe_table` needs explicit owner or returns `No columns found`, so prefer `ALL_TAB_COLUMNS`; order by `COLUMN_ID`, sample rows with `ROWNUM=1` or `LIMIT 1`.
- Every `dbx_execute_query` needs `connection_name` or `connection_id`, even with `session_id`; missing `connection_name` causes `CONNECTION_NOT_FOUND`. With `mcp_gateway`, `server:"dbx"` only lists tools; execution must pass `tool` and `arguments` with SQL parameter `sql`, e.g. `mcp_gateway {"server":"dbx","tool":"dbx_execute_query","arguments":{"connection_name":"新禅道","sql":"<SQL>"}}`; `tool:"query"` reports `tool not found`.
- Merge multiple queries for the same connection and object into one semicolon-separated multi-statement, not several probes.

## Reading Details and Root Cause
- Link maps: `m=bug&f=view&bugID=` to `zt_bug`, `m=task&f=view&id=` to `zt_task`, and `m=story&f=view&storyID=` to `zt_story` plus `zt_storyspec`.
- `steps`/`comment` cells truncate near 200 chars; check `LENGTH`, read segments via `ceil(L/500)`, `UNION ALL` one row per segment, or `dbx_execute_and_show`; use `git log` if incomplete.
- `action='commented'` entries are requirement changes or backend notes; read fully, prioritize comments later than opening over `steps`, and copy interface paths, parameters, field names verbatim before reading code.
- Child tasks with `parent>0` or empty bodies: check parent tasks and `zt_storyspec.spec`; cross-project reuse: `git log --grep=<keyword>`.
- Root-cause order: symptom, real data, code. bug6369 was stuck on `SELECT PLAN_FILE_URL`; verify field names, enums, return structures with `SELECT` before reasoning.

## Write-back Rules
- Task write-back cannot only comment: complete task, fill work hours, assign creator; `zentao-resolve.mjs` handles only bugs (`objectType='bug'`); tasks need independent transaction SQL or a new script requiring `plan_review` and manual confirmation.
- Task completion uses `status='done'` from `wait/doing/done/closed/cancel/pause`, not `finished`; write `finishedBy`, `finishedDate`, `left=0`, `consumed`.
- Work hours update `zt_task.consumed/left/estimate` and `zt_taskestimate(task,date,left,consumed,account,work,order)` (`account`=operator, `work`=content); assign via `assignedTo=openedBy` and sync `assignedDate`. `zt_action` with `objectType='task'` uses `finished`/`recordworkhour`/`assigned`; `commented` cannot substitute; before submission recheck `status`/`consumed`/`left`/`assignedTo`.
- `zt_bug` fields: `id,title,status,severity,openedBy,openedDate,resolvedBy,resolvedDate,resolution,resolvedBuild,assignedTo,product,project,execution`; has `resolvedBuild`, no `build`; status `active -> resolved -> closed`; resolutions `bydesign`, `duplicate`, `external`, `fixed`, `notrepro`, `postponed`, `willnotfix`, `productized`.

## Emergency SQL
- Writes require a transaction: `dbx_open_session(enable_transactions=true)`, `dbx_begin_transaction`, write, verify with `SELECT`, commit or rollback.
- Appendix A is only when `zentao-resolve.mjs` is missing and must not be skipped: `dbx_open_session(enable_transactions=true)`, `dbx_begin_transaction`, `UPDATE` plus `INSERT` in one session, `SELECT` verification inside transaction, `commit`, then close after verification without a session.
- `INSERT zt_action` must use exactly 14 columns with `files` as `NULL`; column-count mismatches caused bug6369/bug6401.
- Bug resolution SQL writes `extra=resolution`, `vision='rnd'`, backticks around `read`, allows `product` numeric or comma-wrapped, and uses a 14-column HTML comment covering root cause, fix, and verification evidence such as build time, deployment site, and commit.


<!-- MEMORY_FIELDS
{
  "category": "technical_document",
  "name": "dbx_reference_manual",
  "source_extraction_id": "93ec864d896e471999c3b045dd89bb13",
  "source_extraction_ids": [
    "19af9422145b44578c40933c04808c26",
    "699eb953d2354197a20069c1f0c23fd2"
  ],
  "version": 4,
  "memory_type": "entities"
}
-->