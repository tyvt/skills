# task-watchdog.ps1
DSH 任务监控用的 PowerShell 脚本，用于包装长时间运行的命令，提供强制日志记录、心跳状态和停滞检测。

## 位置与校验
- 脚本实际路径：`D:\repository\skills\dsh\scripts\task-watchdog.ps1`。
- 2026-11-15 最初在预期目录与 harness checkout 中均未找到；检查既有 job 记录后确认实际路径如上。
- 校验状态为 valid，最后核对时间 2026-11-27T19:17:40+08:00；确认 STALL/心跳机制命中，记忆属实。

## 用途与运行方式
- 用于包装可能超过约一分钟的命令（构建、完整测试套件、批量查询、长编排），避免静默阻塞控制器。
- 需以 `run_in_background: true` 启动，控制器约每 30 秒通过 `job_output` 轮询。
- 没有 `WorkDir` 参数，依赖 pwsh 工具的 workdir 设置。
- 若需在脚本内指定工作目录，应在 `Command` 内使用 `cd`（观察于 2026-12-10）。
- 2026-11-15 直跑构建被主机策略拦截、编排器调用失败，改用该脚本后台启动构建并每 30 秒读 job 日志；该次明确不启动开发服务器。
- 2026-12-11 租约合同 H5 后台 build 使用该脚本启动，命令为 `npm run build:h5`，日志落在项目内临时目录 `.task-state`，计划收尾前清理。

## 状态文件与输出
- 写入 JSON 状态文件 `.task-state\<Name>.state.json`，字段含 `name`、`pid`、`startTs`、`lastHeartbeat`、`status`、`logPath`、`exitCode`、`endTs`。
- 所有命令输出追加到 `.task-state\<Name>.log`。
- 每 `-IntervalSeconds`（默认 30 秒）打印 `[watchdog HH:mm:ss] <Name> running <elapsed>s` 并刷新 `lastHeartbeat`。
- `-StallSeconds`（默认 120 秒）无输出/心跳后打印 `[watchdog] STALL <Name> no output for <n>s ...`。

## 参数与示例
- 参数：`Name`、`Command`（经 `Invoke-Expression` 运行的字符串或 scriptblock）、`LogPath`、`StatePath`、`IntervalSeconds`（默认 30）、`StallSeconds`（默认 120）及标准 PowerShell 通用参数。
- `LogPath` 默认 `.task-state\<Name>.log`，`StatePath` 默认 `.task-state\<Name>.state.json`。
- 示例：`pwsh -NoProfile -File .\dsh\scripts\task-watchdog.ps1 -Name demo -Command 'Start-Sleep -Seconds 65; Write-Output done' -IntervalSeconds 10`。
- 2026-12-10 租约合同 H5 构建经该脚本后台启动，状态目录置于 `$env:TEMP`，使构建产物不进入项目树。

<!-- MEMORY_FIELDS
{
  "category": "script",
  "name": "task_watchdog",
  "source_extraction_id": "e6914df604e2424fbc923a3733c1317d",
  "version": 3,
  "memory_type": "entities"
}
-->