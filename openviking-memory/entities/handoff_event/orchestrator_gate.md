# orchestrator gate（记录）
2026-12-09 的 orchestrator-gate 行为是交接校验中的一个陷阱。

## 要求
- 在本会话首次落盘写入前必须通过 `todo_write` 列出计划。
- 全项目覆盖：任何项目/工作目录在首次本地改动前都适用。
- 可能影响 D:/plan 下的交接 .md 文件和 nginx 配置编辑。

## 应对
- 先列出待办，再重试写入或编辑。
- 无需执行构建。
- 触发时报错 `[orchestrator-gate] 编码/样式改动必须先出计划，再落盘。`，并提示本会话尚未用 `todo_write` 列出计划。
- 提示要求先列出本轮待改文件/步骤（每条含 content 与 status，多步标记 in_progress/pending）后重试编辑。

## 应用记录（早期）
- 2026-12-10 18:28（Asia/Shanghai）：阻止写入 `D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop10-20261210-1828.md`。
- 2026-12-10 18:32（Asia/Shanghai）：阻止写入 `D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop11-20261210-1832.md`。
- 2026-12-10 18:39（Asia/Shanghai）：阻止写入 `D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop14-20261210-1839.md`。

## 应用记录（近期）
- 2026-12-10 19:48（Asia/Shanghai）：阻止写入 `D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop39-20261210-1948.md`；随后用 `todo_write` 列出本轮待改文件与步骤（0 pending、1 in progress、2 completed），重试后成功创建该文件。
- 2026-12-10 20:02（Asia/Shanghai）：阻止写入 `D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop47-20261210-2002.md`；随后文件成功创建（1663 字节）。
- 2026-12-10 20:05（Asia/Shanghai）：阻止写入 `D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop48-20261210-2005.md`；随后用 `todo_write` 列出本轮待改文件与步骤（0 pending、1 in progress、2 completed），重试后成功写入该文件。
- 2026-12-10 20:24 (Asia/Shanghai): the gate blocked writing `D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop55-20261210-2024.md`; after a `todo_write` plan was created (1 pending, 1 in progress, 0 completed), the file was successfully created on retry.

<!-- MEMORY_FIELDS
{
  "category": "handoff_event",
  "name": "orchestrator_gate",
  "source_extraction_id": "02cc7bf4b3044b538bd1e1aa0c8012b7",
  "version": 9,
  "memory_type": "entities"
}
-->