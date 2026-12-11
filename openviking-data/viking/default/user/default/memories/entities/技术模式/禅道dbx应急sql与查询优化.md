# 禅道DBX应急SQL与查询优化
禅道 DBX 应急 SQL 用于脚本缺失时按受控事务回写禅道，并减少长文本与多查询造成的往返误差。

## 事务模板
- 附录 A 标为脚本缺失时的应急 SQL，仍禁止跳过脚本；先 `dbx_open_session(connection_id=<新禅道>, enable_transactions=true)` 拿 `session_id`。
- `dbx_begin_transaction(session_id=...)`；UPDATE + INSERT 都带同一 session_id 与 connection，事务内 SELECT 复核。
- `dbx_commit_transaction` 后再无 session 复核一次，最后 `dbx_close_session`。

## Bug回写SQL
- SELECT 先取 `id,status,assignedTo,openedBy,product,project,execution,resolution FROM zt_bug WHERE id=<id>`。
- UPDATE `zt_bug` 设 `status='resolved'`, `resolution='fixed'`, `resolvedBuild='trunk'`, `resolvedBy='tiany'`, `resolvedDate=NOW()`, `assignedTo='<openedBy>'`, `lastEditedBy='tiany'`, `lastEditedDate=NOW()`。
- INSERT `zt_action` 列 `(objectType,objectID,product,project,execution,actor,action,date,comment,files,extra,`read`,efforted,vision)`，值 `('bug',<id>,'<product>',<project>,<execution>,'tiany','resolved',NOW(),'<根因+修复+验证 HTML>',NULL,'fixed',0,0,'rnd')`。
- `product` 可写纯数字或逗号包裹，与同产物其他 bug 一致；`extra` 写 resolution、`vision` 写 `'rnd'`；comment 用 HTML 写根因+修复+验证证据（构建时间、部署站点、提交号）。

## 查询优化
- 同一连接、同一对象的多条查询合并成一条多语句，`dbx_execute_query` 的 `sql` 支持分号分隔，减少往返与每步未命中；不要分 4、5 次各查一点。
- 长文本（steps/comment）固定动作，四步一次完成；bug6520 复盘 O4：量了 LENGTH=352 仍续读一次，禁止复现。
- 已确认步骤包括 `SELECT LENGTH(steps) FROM zt_bug WHERE id=<id>` 得 L、心算段数 `ceil(L/500)`，再按一条查询处理；后续原文被 token-guard 截断，未保存未知步骤。


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "禅道DBX应急SQL与查询优化",
  "source_extraction_id": "4242abeac8d94afaa47ac36212d41f1b",
  "version": 1,
  "memory_type": "entities"
}
-->