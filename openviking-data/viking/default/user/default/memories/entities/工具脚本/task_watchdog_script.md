# task-watchdog 长任务脚本
`D:\repository\skills\dsh\scripts\task-watchdog.ps1` 是 DSH 任务监控 PowerShell 长任务看门狗脚本，2026-11-12 新建并于 2026-12-12 定位确认。

## 定位与校验
- 2026-11-15 最初在预期目录与 harness checkout 中均未找到；检查既有 job 记录后确认实际路径为 `D:\repository\skills\dsh\scripts\task-watchdog.ps1`。
- 交接文档给的是相对 skill 根 `C:\Users\Administrator\.dsh\skills\` 的 `dsh/scripts/task-watchdog.ps1`；worktree-snapshot 使用 `D:\repository\skills\...`，实际存在的是 `D:\repository\skills\dsh\scripts\task-watchdog.ps1`。
- 校验状态为 valid，最后核对时间 2026-11-27T19:17:40+08:00；确认 STALL/心跳机制命中，记忆属实。
- 2026-12-12 检查 `D:\repository\dsh\scripts\task-watchdog.ps1`、`D:\dsh\scripts\task-watchdog.ps1`、`C:\Users\Administrator\.dsh\scripts\task-watchdog.ps1`、`D:\repository\skills\.dsh\scripts\task-watchdog.ps1` 均返回 False（未找到），当时改用等价后台监控 job 跟踪长任务。

## 用途与运行
- 用于包装所有可能超过约 1 分钟的命令（build、全量测试、批量查询、长编排），提供强制日志与心跳状态文件，避免静默阻塞；源于用户硬性要求加日志并每半分钟检查状态，强制所有会话生效。
- 脚本设计以 `run_in_background: true` 启动，控制器约每 30 秒通过 `job_output` 轮询。
- `Command` 必填，说明支持经 `Invoke-Expression` 执行的字符串或 scriptblock，文件参数声明为 `[string]$Command`；脚本没有 `WorkDir` 参数，依赖 pwsh 工具的 workdir 设置，需在脚本内指定目录时应在 `Command` 内使用 `cd`（观察于 2026-12-10）。
- 2026-12-10 一次后台启动失败，报 `A parameter cannot be found that matches parameter name 'Workdir'`，因脚本未定义 Workdir 参数。

## 历史使用与验证
- 2026-11-15 直跑构建被主机策略拦截、编排器调用失败，改用该脚本后台启动构建并每 30 秒读 job 日志；该次明确不启动开发服务器。
- 2026-12-11 租约合同 H5 后台 build 使用该脚本启动，命令为 `npm run build:h5`，日志落在项目内临时目录 `.task-state`，计划收尾前清理。
- 2026-12-10 租约合同 H5 构建经该脚本后台启动，状态目录置于 `$env:TEMP`，使构建产物不进入项目树。
- 实测 5s 任务输出 running 2s/4s → done exitCode=0，状态文件正确。
- 配套文档 `task-watchdog.md` 与 `dsh-token-policy/SKILL.md` 新增小节。

## 状态输出与参数
- 写入 JSON 状态文件 `.task-state\<Name>.state.json`，字段为 `name`、`pid`、`startTs`、`lastHeartbeat`、`status`、`logPath`、`exitCode`、`endTs`；所有命令输出追加到 `.task-state\<Name>.log`。
- 每 `-IntervalSeconds`（默认 30）打印 `[watchdog HH:mm:ss] <Name> running <elapsed>s` 并刷新 `lastHeartbeat`；超过 `-StallSeconds`（默认 120）无输出时打印 `[watchdog] STALL <Name> no output for <n>s ...`。
- 参数包括必填 `Name`（默认日志/状态文件名）、必填 `Command`、`LogPath`（默认 `.task-state\<Name>.log`）、`StatePath`（默认 `.task-state\<Name>.state.json`）、`IntervalSeconds`（默认 30）、`StallSeconds`（默认 120）及标准 PowerShell 通用参数。
- 脚本使用 `[CmdletBinding()]`、`Set-StrictMode -Version Latest`，并设置 `$ErrorActionPreference = 'Stop'`。
- 示例：`pwsh -NoProfile -File .\dsh\scripts\task-watchdog.ps1 -Name demo -Command 'Start-Sleep -Seconds 65; Write-Output done' -IntervalSeconds 10`。

<!-- MEMORY_FIELDS
{
  "category": "工具脚本",
  "name": "task_watchdog_script",
  "source_extraction_id": "6a63ab41f347458383f177f04ce075e9",
  "version": 2,
  "memory_type": "entities"
}
-->