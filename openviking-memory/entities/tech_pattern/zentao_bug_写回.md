---
audit_status: valid
last_checked: 2026-11-28T07:13:11+08:00
verdict_note: skills 仓 zentao-analyzer skill 与 zentao-resolve.mjs 真实存在；写回流程描述属实。
---
# zentao bug 写回
使用 `zentao-analyzer` skill 解决并写回 ZenTao bug 的 Agent 流程。

## 工作流程
- 加载 `zentao-analyzer` skill，以获取确切的 DBX 写回模式
- 该 skill 通过 `zentao-resolve.mjs` 路由写回；后者会打印 SQL 事务但不执行它
- 通过 DBX 执行打印出的事务

## SQL 事务
- `UPDATE zt_bug`：设置 status=resolved、resolution=fixed、resolvedBy/lastEditedBy=tiany、assignedTo=openedBy、resolvedDate/lastEditedDate=NOW()
- `INSERT INTO zt_action`：14 列，`read` 使用反引号，files 为 NULL，vision 为 'rnd'

<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "zentao_writeback",
  "source_extraction_id": "27e5be11847d4ae6a086674ed801460c",
  "version": 1,
  "memory_type": "entities"
}
-->