# run_openviking_snapshots
原为 OpenViking 双快照包装 PowerShell 脚本，用于计划任务每日执行；现已扩展到 Documents 快照。

## 描述
- 接收 `-Reason scheduled -Push` 参数调用。
- 顺序执行 `snapshot-openviking-data.mjs` 与 `snapshot-openviking-memory.mjs`。
- 2026-12-11 新增第4步：加入 `D:\repository\skills\scripts\snapshot-mnemon-documents.mjs` 的脚本路径变量与调用。
- 脚本文件路径为 `D:\repository\skills\scripts\run-openviking-snapshots.ps1`。

## 关系
- 由 Windows 计划任务 `OpenViking-Memory-Snapshot` 每天 03:00 通过 `powershell.exe` 调用。
- 日志输出至 `%TEMP%\openviking-snapshot\`。

## 变更
- 2026-12-11，github.com-tyvt-skills 报告 `run-openviking-snapshots.ps1` 已更新成功。

## 审计
- 审计状态：valid。
- 最后核对时间：2026-11-28T09:21:27+08:00。
- 核对结论：skills README 与脚本证实 `run-openviking-snapshots.ps1` 每天 03:00 调用 `snapshot-openviking-data.mjs`，包装脚本属实。


<!-- MEMORY_FIELDS
{
  "category": "程序",
  "name": "run_openviking_snapshots",
  "source_extraction_id": "05f4afe4467640cd874812d1e4086d54",
  "version": 2,
  "memory_type": "entities"
}
-->