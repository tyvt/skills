# 长任务看门狗与 glob 守卫
DSH 环境中运行后台长任务与在 skills 目录定位脚本的工具路径和守卫规则。

## 任务看门狗脚本
- 脚本路径 `D:\repository\skills\dsh\scripts\task-watchdog.ps1`，用于包裹可能超过约 1 分钟的长命令（build、全量测试、批量查询、编排）。
- 通过 Invoke-Expression 执行命令，强制写日志与心跳状态文件 `.task-state\<Name>.state.json`（含 name、pid、startTs、lastHeartbeat、status、logPath、exitCode、endTs），并把全部输出追加到 `.task-state\<Name>.log`。
- 默认每 30 秒（IntervalSeconds）打印心跳并刷新 lastHeartbeat；无输出超过 120 秒（StallSeconds）打印 STALL 警告。
- 设计配合 run_in_background: true 启动，控制器约每 30 秒用 job_output 轮询。

## 路径来源差异
- 交接文档给的是相对 skill 根 `C:\Users\Administrator\.dsh\skills\` 的 `dsh/scripts/task-watchdog.ps1`。
- worktree-snapshot 使用 `D:\repository\skills\...`；实际确认存在的是 `D:\repository\skills\dsh\scripts\task-watchdog.ps1`。

## glob 守卫
- `D:\repository\skills` 是受保护容器，直接 glob 该路径会被 agent-guard 拒绝。
- 需把 glob 的 path 改窄到具体子目录并配 `pattern: "**/*.vue"` 等扩展名；未定目录时先用 mcp__openviking__search 定位文件；不要扫工作区根。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "长任务看门狗与glob守卫",
  "source_extraction_id": "1e1bbe28e4e14af4ab2f46b5e0defdfc",
  "version": 1,
  "memory_type": "entities"
}
-->