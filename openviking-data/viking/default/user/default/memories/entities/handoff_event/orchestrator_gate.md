# orchestrator gate
2026-12-09 的 orchestrator-gate 行为是交接校验中的一个陷阱。

## 要求
- orchestrator-gate 要求在本会话首次落盘写入前通过 `todo_write` 列出计划。
- 门禁为全项目覆盖：任何项目/工作目录在首次本地改动前都适用。
- 它可能影响 D:/plan 下的交接 .md 文件和 nginx 配置编辑。

## 应对
- 先列出待办，再重试写入或编辑。
- 无需执行构建。

## 应用记录
- 2026-12-10，门禁阻止写入交接文档 `D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop8-20261210-1830.md`；用户通过 `todo_write` 列出待办（1 项 pending、1 项 in_progress、1 项 completed）后，写入获准。

<!-- MEMORY_FIELDS
{
  "category": "handoff_event",
  "name": "orchestrator_gate",
  "source_extraction_id": "9ececa41772a4b28a7a366b8b47b41a1",
  "version": 2,
  "memory_type": "entities"
}
-->