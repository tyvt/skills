# task watchdog（实体记录）
task-watchdog 脚本是一个 DSH PowerShell 辅助程序，用于包装长时间运行的命令，并提供强制日志记录、心跳状态和停滞检测。

## 用途与默认值
- 脚本路径是 `D:\repository\skills\dsh\scripts\task-watchdog.ps1`。
- 它用于包装可能需要超过大约一分钟的命令，例如构建、完整测试套件、批量查询和长时间编排，以免它们静默阻塞。
- 它会写入 `.task-state\<Name>.state.json`，其中包含 `name`、`pid`、`startTs`、`lastHeartbeat`、`status`、`logPath`、`exitCode` 和 `endTs`，并将所有命令输出追加到 `.task-state\<Name>.log`。
- 每隔 `-IntervalSeconds`（默认 30）它会打印 `[watchdog HH:mm:ss] <Name> running <elapsed>s` 并刷新 `lastHeartbeat`；在 `-StallSeconds`（默认 120）没有输出/心跳后，它会打印 `[watchdog] STALL <Name> no output for <n>s ...`。
- 它设计为使用 `run_in_background: true` 启动，以便控制器可以大约每 30 秒通过 `job_output` 轮询。

## 参数与示例
- `Name` 设置默认的日志/状态文件名；`Command` 是通过 `Invoke-Expression` 运行的字符串或一个 scriptblock。
- `LogPath` 默认为 `.task-state\<Name>.log`；`StatePath` 默认为 `.task-state\<Name>.state.json`。
- `IntervalSeconds` 默认为 30，`StallSeconds` 默认为 120。
- 示例命令：`pwsh -NoProfile -File .\dsh\scripts\task-watchdog.ps1 -Name demo -Command 'Start-Sleep -Seconds 65; Write-Output done' -IntervalSeconds 10`。

<!-- MEMORY_FIELDS
{
  "category": "script",
  "name": "task_watchdog",
  "source_extraction_id": "d261c4c8e86440f898e51cf73e0efdf9",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "script",
  "name": "task_watchdog",
  "source_extraction_id": "d261c4c8e86440f898e51cf73e0efdf9",
  "version": 1,
  "memory_type": "entities"
}
-->