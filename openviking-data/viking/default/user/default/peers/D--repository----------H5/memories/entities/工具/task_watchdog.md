# 长任务看门狗脚本
`task-watchdog.ps1` 用于包装可能长时间运行的命令，并提供强制日志与心跳状态文件。

## 描述
- 脚本路径为 `D:\repository\skills\dsh\scripts\task-watchdog.ps1`。
- 用途是包装可能超过约 1 分钟的命令，包括构建、全量测试、批量查询和长编排。

## 输出与心跳
- 脚本写入 `.task-state\<Name>.state.json`，字段包含 `name`、`pid`、`startTs`、`lastHeartbeat`、`status`、`logPath`、`exitCode`、`endTs`。
- 脚本把所有命令输出追加到 `.task-state\<Name>.log`。
- 每 `-IntervalSeconds`（默认 30）打印 `[watchdog HH:mm:ss] <Name> running <elapsed>s` 并刷新 `lastHeartbeat`。
- 若 `-StallSeconds`（默认 120）内无输出或心跳，打印 `[watchdog] STALL <Name> no output for <n>s ...`。
- 脚本设计为以 `run_in_background: true` 启动，并通过 `job_output` 每约 30 秒轮询。

## 参数与示例
- 参数包括 `Name`、`Command`、`LogPath`、`StatePath`、`IntervalSeconds`、`StallSeconds`；`Command` 可为 Invoke-Expression 字符串或 scriptblock。
- 示例命令为 `pwsh -NoProfile -File .\dsh\scripts\task-watchdog.ps1 -Name demo -Command 'Start-Sleep -Seconds 65; Write-Output done' -IntervalSeconds 10`。


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "工具",
  "name": "task_watchdog",
  "source_extraction_id": "3a3b3e166a8e4ee59718ee5aca4a42be",
  "version": 1,
  "memory_type": "entities"
}
-->