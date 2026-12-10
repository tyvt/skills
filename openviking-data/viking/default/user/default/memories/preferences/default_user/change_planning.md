- 在落地任何代码或样式文件改动前，先调用 `todo_write` 列出本轮的文件/步骤（多步骤工作标记 in_progress/pending），然后重试编辑；orchestrator-gate 会在计划存在前阻止写入。
- 这条先计划后写入的规则对所有项目、任意 cwd 全局适用，在会话首次改动时生效。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->