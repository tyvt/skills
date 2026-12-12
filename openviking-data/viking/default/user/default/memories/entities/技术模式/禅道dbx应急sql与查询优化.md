# 禅道DBX应急SQL与查询优化
DBX 应急 SQL 用于脚本缺失时按受控事务回写禅道，减少长文本与多查询往返误差。

## 事务模板
- 附录 A 标为脚本缺失应急 SQL，仍禁止跳过脚本；先 `dbx_open_session(connection_id=<新禅道>, enable_transactions=true)` 拿 `session_id`。
- `dbx_begin_transaction(session_id=...)`；UPDATE/INSERT 均带同一 session_id 与 connection，事务内 SELECT 复核。
- `dbx_commit_transaction` 后再无 session 复核一次，最后 `dbx_close_session`。

## Bug应急SQL
- SELECT 先取 `id,status,assignedTo,openedBy,product,project,execution,resolution FROM zt_bug WHERE id=<id>`。
- UPDATE `zt_bug` 设 `status='resolved'`、`resolution='fixed'`、`resolvedBuild='trunk'`、`resolvedBy='tiany'`、`resolvedDate=NOW()`、`assignedTo='<openedBy>'`、`lastEditedBy='tiany'`、`lastEditedDate=NOW()`。
- INSERT `zt_action` 列 `(objectType,objectID,product,project,execution,actor,action,date,comment,files,extra,`read`,efforted,vision)`，值 `('bug',<id>,'<product>',<project>,<execution>,'tiany','resolved',NOW(),'<根因+修复+验证 HTML>',NULL,'fixed',0,0,'rnd')`。
- `product` 可写纯数字或逗号包裹并与同产品 bug 一致；`extra` 写 resolution、`vision` 写 `'rnd'`；comment 用 HTML 写根因、修复、验证证据（构建时间、部署站点、提交号）。

## 查询合并与长文本
- 同一连接同一对象多条查询合并成分号分隔多语句，`dbx_execute_query.sql` 支持；不做 4、5 次探查，每条禁忌最多重试一次，第二次换 SQL/工具。
- 长文本 steps/comment 按 cell 约 200 字截断；查 `LENGTH(steps)` 得 L，心算 `ceil(L/500)` 段按一条查询处理；仍不全可用 `dbx_execute_and_show` 或 `git log`，不要连续分段试。
- 已确认 bug6520 复盘 O4：量了 LENGTH=352 仍续读一次，禁止复现；后续原文被 token-guard 截断，未保存未知步骤。

## 达梦与根因探查
- 达梦找表：`SELECT OWNER,TABLE_NAME FROM ALL_TABLES WHERE TABLE_NAME LIKE '%<keyword>%'`；`dbx_list_tables` 忽略 pattern，未带 schema 查业务表会报无效表名。
- 列用 `SELECT COLUMN_NAME,DATA_TYPE FROM ALL_TAB_COLUMNS WHERE OWNER='<schema>' AND TABLE_NAME='<table>'`；`dbx_describe_table` 需显式 owner，优先 ALL_TAB_COLUMNS，按 COLUMN_ID 排序，样本用 ROWNUM=1/LIMIT 1。
- `action='commented'` 是需求变更/后端说明，读完并优先于 opening 后的 steps；接口路径、入参、字段名原文抄下再对代码。
- 子任务 `parent>0` 或正文空查父任务与 `zt_storyspec.spec`；跨项目用 `git log --grep=<keyword>`；根因顺序为症状→真实数据→代码，bug6369 因 `SELECT PLAN_FILE_URL` 空转。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "禅道DBX应急SQL与查询优化",
  "source_extraction_id": "f091c6384c8a4922acbb91243583ac4b",
  "version": 3,
  "memory_type": "entities"
}
-->