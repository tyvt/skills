# 改动计划门
DSH 编排器对编码、样式、搜索和构建改动实施的计划、审查与确认门禁，适用于所有项目和 cwd。

## 门禁规则
- 编码或样式改动落盘前必须先制定计划并用 `todo_write` 列待办，否则 `orchestrator-gate`/`build-gate` 阻止写入。
- 首次改动前必须调用 `todo_write`；每个 todo 含 `content` 与 `status`，列出本轮文件和步骤，多步标 `in_progress`/`pending` 后重试编辑。
- 规则覆盖全项目和任何 cwd，不限 estate-manage。

## 流程入口
- 计划模板、评审与人工确认归在“代码改动计划评审流程”。
- 命令执行、构建基线、PowerShell 参数陷阱、`ask_user_question` 约束和近期应用记录分别另存为独立实体。


<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "change_plan_gate",
  "source_extraction_id": "83178cc22555457d8fec0fe1703f07e0",
  "version": 9,
  "memory_type": "entities"
}
-->