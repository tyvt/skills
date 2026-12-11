# DBX 数据库工具 参考手册
DBX 参考手册是 zentao-analyzer 的 DBX 查询与回写参考文件。

## 位置与读取
- 路径 `D:\repository\skills\zentao-analyzer\references\dbx.md`（亦 `dsh/skills/zentao-analyzer/references/dbx.md`；`.dsh` 为该目录符号链接）；从 `SKILL.md` 拆出，仅在 DBX 查询/回写时读，不与入口 skill 同载。
- 每条禁忌最多重试一次，第二次换 SQL/工具；同连接同对象的多个查询合并为一条分号分隔多语句，不做多次探查。

## 工具与调用
- dbx MCP 有 20 个工具；省略 `tool` 可列清单；执行须传 `tool`/`arguments`，SQL 参数名 `sql`；常用 `dbx_execute_query`、`dbx_query`、`dbx_list_connections`、`dbx_describe_table`、`dbx_open_session`、`dbx_execute_and_show`。
- 直接 `tool:"query"` 或仅写 server 执行会报 tool not found；`mcp_gateway` 的 `server:"dbx"` 只列工具。
- 每次 `dbx_execute_query` 都带 `connection_name`/`connection_id`（即使有 session_id），缺失报 CONNECTION_NOT_FOUND；模板为 `tool:"dbx_execute_query"` 配 `arguments:{"connection_name":"新禅道","sql":"<SQL>"}`。

## 查询与根因
- 禅道链接映射：`m=bug&f=view&bugID=`→`zt_bug`，`m=task&f=view&id=`→`zt_task`，`m=story&f=view&storyID=`→`zt_story`+`zt_storyspec`。
- 达梦找表：`SELECT OWNER,TABLE_NAME FROM ALL_TABLES WHERE TABLE_NAME LIKE '%<keyword>%'`；`dbx_list_tables` 忽略 pattern，未带 schema 查业务表报无效表名；列用 `SELECT COLUMN_NAME,DATA_TYPE FROM ALL_TAB_COLUMNS WHERE OWNER='<schema>' AND TABLE_NAME='<table>'`，`dbx_describe_table` 需显式 owner，优先 ALL_TAB_COLUMNS，按 COLUMN_ID 排序，样本用 ROWNUM=1/LIMIT 1。
- `steps`/`comment` 按 cell 约 200 字截断；查 LENGTH，`ceil(L/500)` 分段 `UNION ALL` 一行一段，或用 `dbx_execute_and_show`；仍不全用 `git log`，不要连续分段试。
- `action='commented'` 是需求变更/后端说明，读完并优先于 opening 后的 steps；接口路径、入参、字段名原文抄下再对代码。
- 子任务 `parent>0` 或正文空查父任务与 `zt_storyspec.spec`；跨项目 `git log --grep=<keyword>`；根因顺序症状→真实数据→代码，bug6369 因 `SELECT PLAN_FILE_URL` 空转，验证字段/枚举/返回结构用 SELECT 后再推理。

## 回写与 SQL
- 任务回写不能只 comment：要完成任务、填工时、指派创建者；`zentao-resolve.mjs` 仅处理 bug（`objectType='bug'`）；任务需独立事务 SQL（附录 A）或需 plan_review 与人工确认的专用脚本。
- 任务完成：`zt_task.status='done'`（枚举 `wait/doing/done/closed/cancel/pause`，不是 finished），写 `finishedBy`/`finishedDate`、`left=0`、`consumed`；工时更新 `zt_task.consumed/left/estimate` 与 `zt_taskestimate(task,date,left,consumed,account,work,order)`（`account`=操作者，`work`=内容）；指派 `assignedTo=openedBy` 并同步 `assignedDate`；`zt_action` objectType `task` 用 `finished`/`recordworkhour`/`assigned`，commented 不可替代；提交前 SELECT 复核 `status/consumed/left/assignedTo`。
- `zt_bug` 字段：`id,title,status,severity,openedBy,openedDate,resolvedBy,resolvedDate,resolution,resolvedBuild,assignedTo,product,project,execution`；有 `resolvedBuild` 无 `build`；status `active->resolved->closed`；resolution `bydesign,duplicate,external,fixed,notrepro,postponed,willnotfix,productized`。
- 写操作需事务：`dbx_open_session(enable_transactions=true)`→`dbx_begin_transaction`→写→SELECT 复核→commit/rollback；附录 A 仅在 `zentao-resolve.mjs` 缺失时不可跳过：同会话 UPDATE+INSERT、事务内 SELECT 验证、commit，验证后无会话再 close。
- `INSERT zt_action` 严格 14 列且 `files` 为 NULL（bug6369/bug6401 列数不匹配）；bug 解决 SQL 写 `extra=resolution`、`vision='rnd'`、`read` 加反引号、`product` 数字或逗号包裹，14 列 HTML comment 覆盖根因、修复、验证证据（构建时间、部署站点、提交）。

<!-- MEMORY_FIELDS
{
  "category": "technical_document",
  "name": "dbx_reference_manual",
  "source_extraction_id": "61d5fd35df5f477e937e8478f5b5b75a",
  "source_extraction_ids": [
    "19af9422145b44578c40933c04808c26",
    "699eb953d2354197a20069c1f0c23fd2"
  ],
  "version": 6,
  "memory_type": "entities"
}
-->