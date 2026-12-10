# 长任务监听与日志（task-watchdog）

任何**预计可能超过 1 分钟**的任务都必须用本机制加日志 + 每 30 秒状态检查，禁止静默阻塞干等。
脚本：[`dsh/scripts/task-watchdog.ps1`](./task-watchdog.ps1)

## 何时必须用

- 构建 / 打包（`npm run build`、`bun run build`、`vite build` 等）
- 全量测试 / E2E
- 大批量查询（账单、全库 SQL、大目录检索）
- 长编排（`orchestrate op:"full"` 的重活）
- 部署、迁移、任何可能 >60s 的操作

一句话：**只要你不是确定它 10 秒内结束，就套 watchdog。**

## watchdog 做什么

- 启动时写状态文件 `.task-state\<Name>.state.json`：
  ```json
  { "name": "...", "pid": 1234, "startTs": "...", "lastHeartbeat": "...",
    "status": "running", "logPath": "...", "exitCode": null, "endTs": null }
  ```
- 命令的 stdout/stderr 追加到 `.task-state\<Name>.log`
- 每 `-IntervalSeconds`（默认 30）打印一行心跳并刷新 `lastHeartbeat`：
  ```
  [watchdog 14:32:10] mytask running 30s
  ```
- 超过 `-StallSeconds`（默认 120）无输出/无心跳，打印告警：
  ```
  [watchdog] STALL mytask no output for 120s (threshold 120s) - still running pid 1234
  ```
- 命令结束写 `status=done|failed` + `exitCode` + `endTs`，并 `exit <exitCode>`。

> 退出码说明：`exitCode` 取自命令执行后的 `$LASTEXITCODE`，因此原生程序（`cmd`/`node`/`npm`/`bun` 等）的退出码会**原样传播**。纯 PowerShell 的 `exit N` 语句会终止内部 runspace 并被记为 `1`；需要精确非零码时请通过原生命令返回（例如 `cmd /c "exit 7"`）。

## 参数

| 参数 | 默认 | 说明 |
|---|---|---|
| `-Name` | 必填 | 任务名，决定默认日志/状态文件名 |
| `-Command` | 必填 | 要执行的命令字符串（内部 `Invoke-Expression` 执行） |
| `-LogPath` | `.task-state\<Name>.log` | 日志文件 |
| `-StatePath` | `.task-state\<Name>.state.json` | 状态 JSON |
| `-IntervalSeconds` | `30` | 心跳间隔 |
| `-StallSeconds` | `120` | 无输出多长时间报 STALL |

## 怎么启动（run_in_background）

在 DSH 里用 pwsh 工具、`run_in_background: true` 启动，拿到 job id：

```powershell
pwsh -NoProfile -File .\dsh\scripts\task-watchdog.ps1 -Name build `
    -Command 'npm run build' -IntervalSeconds 30 -StallSeconds 120
```

工具调用形态（伪代码）：

```
pwsh { command: "pwsh -NoProfile -File .\\dsh\\scripts\\task-watchdog.ps1 -Name build -Command 'npm run build'",
       run_in_background: true }
```

## 怎么看（每 30 秒一次 job_output）

主控**每半分钟**用 `job_output` 读一次 job 输出，看到：

- `[watchdog HH:mm:ss] <Name> running <N>s` —— 正常心跳，继续等；
- `[watchdog] STALL ...` —— 卡住告警：立刻查 `.task-state\<Name>.log` 尾部与 `job_output` 的 stderr，判断是否要 kill / 止损，**不要原样重试**；
- `[watchdog ...] <Name> done|failed exitCode=<n>` —— 结束，读 `.task-state\<Name>.state.json` 确认终态与退出码。

也可直接读状态文件确认真实心跳时间：

```powershell
Get-Content .task-state\build.state.json -Raw | ConvertFrom-Json | Format-List
```

## 如何判定 STALL

- 收到 `[watchdog] STALL` 行，或
- `job_output` 连续两次（≈60s）都没有新的 `running` 心跳行，或
- 状态文件 `lastHeartbeat` 距今超过 `StallSeconds`

满足任一即视为疑似卡死 → 查日志尾部 / stderr → 决定继续等还是 `job_kill`。

## 可复制最小示例

跑一个约 5 秒的任务，用 2 秒心跳快速验证（真实场景用默认 30）：

```powershell
pwsh -NoProfile -File .\dsh\scripts\task-watchdog.ps1 -Name demo `
    -Command 'Start-Sleep -Seconds 5; Write-Output hello-from-task' `
    -IntervalSeconds 2 -StallSeconds 10
```

预期输出：

```
[watchdog] demo started at 2026-...Z (pid=..., log=...demo.log)
[watchdog 14:32:02] demo running 2s
[watchdog 14:32:04] demo running 4s
hello-from-task
[watchdog 14:32:05] demo done exitCode=0 elapsed=5s
```

之后 `.task-state\demo.state.json` 里 `status=done`、`exitCode=0`，`.task-state\demo.log` 里有完整输出。
