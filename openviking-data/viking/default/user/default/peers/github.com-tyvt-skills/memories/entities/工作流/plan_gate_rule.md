# 写入前计划门控（orchestrator-gate）
任何文件落地改动前必须先用 todo_write 列出计划，否则被 orchestrator-gate 拦截（2026-12-12 验证）。

## 规则
- 全项目覆盖：任何项目、任何 cwd 下首次落地改动前都要求先调用 todo_write 列出本轮要改的文件/步骤。
- 多步改动应标 in_progress/pending；列好计划后重试本次编辑即可通过。
- 不限于代码：非前端文档（如交接文档）同样触发；build-gate 仅前端需要，文档不适用。

## 触发实例
- 2026-12-12 写 D:\plan\skills\HANDOFF-CHAIN-多仓库记忆提取管道扩仓-hop19-20261212-1401.md 时报 [orchestrator-gate] 编码/样式改动必须先出计划，再落盘；先 todo_write 再重试。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "工作流",
  "name": "plan_gate_rule",
  "source_extraction_id": "b9b47aa1e9664863a7894f33c3710e08",
  "version": 1,
  "memory_type": "entities"
}
-->