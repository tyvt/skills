# task-watchdog.ps1（实体记录）
是位于 D:\repository\skills\dsh\scripts\task-watchdog.ps1 的长任务看门狗脚本（7378 字节），用于包装可能超过约 1 分钟的命令，强制记录日志并维护心跳状态文件。

## 用途
- 包装可能运行超过约 1 分钟的命令（构建、全量测试、批量查询、长编排），避免静默阻塞。
- 设计为以 run_in_background: true 启动，控制器可每约 30 秒用 job_output 轮询。

## 行为
- 写入 JSON 状态文件 .task-state\<Name>.state.json，含 name、pid、startTs、lastHeartbeat、status、logPath、exitCode、endTs。
- 把所有命令输出追加到 .task-state\<Name>.log。
- 每 -IntervalSeconds（默认 30 秒）打印心跳行 "[watchdog HH:mm:ss] <Name> running <elapsed>s" 并刷新 lastHeartbeat。
- 若 -StallSeconds（默认 120 秒）内无输出，打印 "[watchdog] STALL <Name> no output for <n>s ..."。

## 参数
- -Name（必填）：任务名，用于默认日志/状态文件名。
- -Command（必填）：要执行的命令字符串（Invoke-Expression）或脚本块。
- -LogPath：日志路径，默认 .task-state\<Name>.log。
- -StatePath：状态 JSON 路径，默认 .task-state\<Name>.state.json。
- -IntervalSeconds：心跳间隔秒数，默认 30；-StallSeconds：停滞告警阈值秒数，默认 120。

## 使用约束
- 接受绝对日志/状态路径；按 P0 约定，进程产物须写入 TEMP，不得落在项目内。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "脚本工具",
  "name": "task_watchdog_ps1",
  "source_extraction_id": "c5e4b03fac0741598408be4179552203",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "脚本工具",
  "name": "task_watchdog_ps1",
  "source_extraction_id": "c5e4b03fac0741598408be4179552203",
  "version": 1,
  "memory_type": "entities"
}
-->