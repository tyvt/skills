# 编码改动计划门控
orchestrator-gate 要求任何编码或样式改动在落盘前先列出计划并完成送审流程。

## 规则
- 2026-12-12 报错明确：编码/样式改动必须先出计划，再落盘。
- 全项目覆盖：任何项目、任何 cwd 下首次落地改动前都要求先出计划。
- 首次落地改动前需先用 `todo_write` 列出本轮要改的文件/步骤，多步改动应标 in_progress/pending，然后重试本次编辑。


<!-- MEMORY_FIELDS
{
  "category": "开发约束",
  "name": "orchestrator_plan_gate",
  "source_extraction_id": "f45031adcbb34bda9f57a06e11abd3b7",
  "version": 1,
  "memory_type": "entities"
}
-->