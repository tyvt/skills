# change plan gate（实体记录）
全局编排规则：编码或样式改动在落盘前必须先制定计划并通过 `todo_write` 列出待办，否则会被编排门禁拒绝。

## 规则
- 编码或样式改动必须先出计划，再落盘。
- 首次改动前必须调用 `todo_write` 列出本轮任务，多步改动标记为 `in_progress` 或 `pending`，随后重试编辑。
- 规则为全项目覆盖：适用于任何项目和任何工作目录，不限于 estate-manage 仓库。

## 应用记录
- 2026-12-09，门禁阻止写入 `D:\plan\estate-manage\self-decision-range-compat-20261209.md`，直到提供计划和 `todo_write`。
- 对于 estate-manage 等 Java 项目，编译基线为 Maven（`mvn.cmd -pl zhi2-autonomy/zhi2-autonomy-server -am install -DskipTests`），而非 npm。


<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "change_plan_gate",
  "source_extraction_id": "9ececa41772a4b28a7a366b8b47b41a1",
  "version": 4,
  "memory_type": "entities"
}
-->