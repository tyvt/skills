# 编排门禁：编码改动先出计划
orchestrator-gate 要求任何编码或样式改动落盘前，先在本会话用 todo_write 列出计划。

## 适用范围
- 全项目覆盖，任何项目和任何 cwd 下首次落地改动前都要求先出计划

## 操作要求
- 先调用 todo_write，todos 中列出本轮要改的文件与步骤
- 多步改动应标记 in_progress 与 pending
- 未完成计划前重试编辑会被拒绝


<!-- MEMORY_FIELDS
{
  "category": "工作流规则",
  "name": "plan_first_gate",
  "source_extraction_id": "1cf48396d80448a8a958486b0ff13bb1",
  "version": 1,
  "memory_type": "entities"
}
-->