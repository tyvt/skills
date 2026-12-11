# OpenViking ov task command（记录）
The OpenViking v0.5.5 `ov task` command inspects and manages async processing tasks.

## Usage
- Syntax: `ov task <COMMAND>`.
- Subcommands: `status <task-id>` shows a specific task, `cancel <task-id>` cancels a task including a cmp_ Compile task, `list` lists all tracked tasks, and `watch <COMMAND>` watches task management with auto-refresh subscriptions.

## Examples
- `ov task list --status failed` lists failed tasks.
- `ov task status <task-id>` inspects one task.
- `ov task cancel <task-id>` cancels one task.
- `ov task get <task-id>` 不是有效子命令，会报 Unknown command: get；查看单个任务应使用 `ov task status <task-id>`。

## Options and Follow-up
- Global options include `-o/--output <table|json>`, `-c/--compact <true|false>`, `--account <account>`, and `--user <user>`.
- Suggested follow-ups are `ov wait` to wait for queued work and `ov find "query" -u <uri>` to verify retrieval.

## Cancel Permission
- `ov task cancel <task-id>` 以 ROOT 身份执行会返回 `[PERMISSION_DENIED] ROOT may not cancel tasks`；加 `--user default` 同样被拒绝。
- `ov task list --sudo` 需要 `~/.openviking/ovcli.conf` 中配置 `root_api_key`，否则报 Configuration Error；清理僵尸任务需改用非 ROOT 的管理端凭据或管理 UI。

<!-- MEMORY_FIELDS
{
  "category": "cli_doc",
  "name": "ov_task_command",
  "source_extraction_id": "ebbb8e1d12d44c2db804b72af0d1d6db",
  "peer_id": "github.com-tyvt-skills",
  "version": 3,
  "memory_type": "entities"
}
-->