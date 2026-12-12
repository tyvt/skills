# DBX.md
DBX.md 是 zentao-analyzer 技能下的 DBX 查询文档，位于 `D:\repository\skills\zentao-analyzer\DBX.md`。

## 审计状态
- `audit_status` 为 `valid`，`last_checked` 为 `2026-11-29T00:51:15+08:00`。
- 结论为 DBX.md 仍在 zentao-analyzer 但已改为指针，`dbx_execute_query`、`connection_name`、`CONNECTION_NOT_FOUND` 等规则在 `references/dbx.md` 中核实存在。

## 目的
- 规范 DBX 工具调用，避免执行侧翻车。

## 关键内容
- 2026-11-10 更新：固定调用模板要求 `dbx_execute_query` 必须带 `connection_name`（无论有无 `session_id`），并附反例错误原文。
- 反例 1：工具名误用 `"query"` 导致 `dbx: tool not found`，正确为 `dbx_execute_query`。
- 反例 2：仅传 `session_id` 漏 `connection_name` 导致 `CONNECTION_NOT_FOUND`。

## 关联
- 属于 zentao-analyzer 技能，与 `skills_repo` 同仓库；完整操作规则已拆分到 `dsh/skills/zentao-analyzer/references/dbx.md`，仅在 DBX 查询或回写时读取。


<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "dbx_md",
  "source_extraction_id": "768c9c4f884a4f19af50142263631755",
  "version": 3,
  "memory_type": "entities"
}
-->