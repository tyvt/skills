# orchestrator gate（记录）
2026-12-09 的 orchestrator-gate 行为是交接校验中的一个陷阱。

## 要求
- orchestrator-gate 要求在本会话首次落盘写入前通过 `todo_write` 列出计划。
- 门禁为全项目覆盖：任何项目/工作目录在首次本地改动前都适用。
- 它可能影响 D:/plan 下的交接 .md 文件和 nginx 配置编辑。

## 应对
- 先列出待办，再重试写入或编辑。
- 无需执行构建。

## 应用记录
- 2026-12-10 18:28（Asia/Shanghai），门禁阻止写入交接文档 `D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop10-20261210-1828.md`，提示本会话尚未用 `todo_write` 列出计划，要求先列出本轮待改文件/步骤（每条含 content 与 status，多步标记 in_progress/pending）后重试编辑。
- 2026-12-10 18:32（Asia/Shanghai），门禁阻止写入交接文档 `D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop11-20261210-1832.md`，报错 `[orchestrator-gate] 编码/样式改动必须先出计划，再落盘。`，提示本会话尚未用 `todo_write` 列出计划，要求先列出本轮待改文件/步骤（每条含 content 与 status，多步标记 in_progress/pending）后重试编辑。
- 2026-12-10 18:39（Asia/Shanghai），门禁阻止写入交接文档 `D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop14-20261210-1839.md`，报错 `[orchestrator-gate] 编码/样式改动必须先出计划，再落盘。`，提示本会话尚未用 `todo_write` 列出计划，要求先列出本轮待改文件/步骤（多步标记 in_progress/pending，每条含 content 与 status）后重试编辑。

<!-- MEMORY_FIELDS
{
  "category": "handoff_event",
  "name": "orchestrator_gate",
  "source_extraction_id": "f031b53551ec4e1f96fad6bea53fb9f5",
  "version": 5,
  "memory_type": "entities"
}
-->