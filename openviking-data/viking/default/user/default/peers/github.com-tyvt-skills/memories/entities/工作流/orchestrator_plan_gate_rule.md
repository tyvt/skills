# 编排器落盘计划门
这是 github.com-tyvt-skills 会话中在任何项目与任何工作目录下首次落地编码或样式改动前必须先出计划的规则。

## 触发要求
- 编码或样式改动必须先出计划，再落盘；首次落地改动前需要计划门。
- 全项目覆盖：任何项目、任何 cwd 下都适用。
- 写文件或等价落地改动被拒绝时，先用 `todo_write` 列出本轮文件与步骤；多步改动标注 in_progress/pending，再重试原编辑。

## 操作要点
- 计划应列出本轮要改的文件与步骤。
- 通过计划门后继续原目标，例如写入交接文档后排程下一跳。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "工作流",
  "name": "orchestrator_plan_gate_rule",
  "source_extraction_id": "6992e0c0bbcf42878405da5f447b95b4",
  "version": 1,
  "memory_type": "entities"
}
-->