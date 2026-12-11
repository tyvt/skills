# orchestrator-gate 计划门禁
github.com-tyvt-skills 项目中的编排器门禁规则，要求编码或样式改动先出计划再落盘。

## 触发条件
- 编码/样式改动必须先出计划，再落盘，然后重试编辑。
- 全项目覆盖：任何项目、任何 cwd 下首次落地改动前都要求先出计划。

## 操作要求
- 首次落地改动前必须用 todo_write 列出本轮要改的文件/步骤，多步改动标 in_progress/pending。

## 相关事件
- 2026-12-11 因未列计划，写入临时脚本 brc-wait-reindex.ps1 被门禁拒绝。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "工作流",
  "name": "orchestrator_gate",
  "source_extraction_id": "05472018904249b4a07561f1f97084a9",
  "version": 1,
  "memory_type": "entities"
}
-->