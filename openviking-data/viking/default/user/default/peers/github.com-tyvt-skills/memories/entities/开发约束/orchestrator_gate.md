# 编排门计划先行约束
github.com-tyvt-skills 工作环境中 orchestrator-gate 要求首次落地改动前先用 todo_write 列出计划。

## 规则
- 编码/样式改动必须先出计划，再落盘。
- 全项目覆盖：任何项目、任何 cwd 下首次落地改动前都要求先出计划。
- 本会话尚未用 todo_write 列出计划时，编辑或写入会被拒绝；需先调用 todo_write 列出本轮要改的文件与步骤（多步改动标 in_progress/pending），再重试编辑。

## 触发场景
- 2026-12-12 写入 D:\plan\skills\HANDOFF-CHAIN-多仓库记忆提取管道扩仓-hop44-20261212-1630.md 时被拦截，要求补 todo_write 计划后重试。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "开发约束",
  "name": "orchestrator_gate",
  "source_extraction_id": "564e145d4aad430594971bd7870f5eba",
  "version": 1,
  "memory_type": "entities"
}
-->