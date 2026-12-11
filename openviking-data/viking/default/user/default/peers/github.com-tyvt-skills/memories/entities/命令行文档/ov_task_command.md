# ov task 命令（记录）
`ov task` 检查和管理 OpenViking 的异步处理任务。

## 常用命令
- 示例包括 `ov task list --status failed`、`ov task status <task-id>`、`ov task cancel <task-id>`。
- 子命令包括 `status`、`cancel`、`list` 和 `watch <COMMAND>`。
- `ov wait` 等待排队中的异步处理完成，`ov task list` 检查剩余工作。

## 筛选参数
- `ov task list` 的 `--task-type` 支持 add_resource、add_skill、session_commit、reindex。
- `--status` 支持 pending、running、cancelling、completed、failed、cancelled。
- `ov task list -o json` 在既有工作流中曾返回 `[]`。

## 权限
- 以 ROOT 执行 `ov task cancel <task-id>` 可能返回 `[PERMISSION_DENIED] ROOT may not cancel tasks`；即使任务处于 running 且 stage=queued，ROOT 也可能无法取消部分 admin 任务。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "命令行文档",
  "name": "ov_task_command",
  "source_extraction_id": "c6d962f3ab2c47b094defedfd3afcb9b",
  "version": 1,
  "memory_type": "entities"
}
-->