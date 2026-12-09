# task_watchdog
The task-watchdog script is a DSH PowerShell helper for wrapping long commands with forced logging, heartbeat state, and stall detection.

## Purpose And Defaults
- Script path is `D:\repository\skills\dsh\scripts\task-watchdog.ps1`.
- It wraps commands likely to take more than about one minute, such as builds, full test suites, bulk queries, and long orchestration, so they are not silently blocking.
- It writes `.task-state\<Name>.state.json` with `name`, `pid`, `startTs`, `lastHeartbeat`, `status`, `logPath`, `exitCode`, and `endTs`, and appends all command output to `.task-state\<Name>.log`.
- Every `-IntervalSeconds` (default 30) it prints `[watchdog HH:mm:ss] <Name> running <elapsed>s` and refreshes `lastHeartbeat`; after `-StallSeconds` (default 120) without output/heartbeat it prints `[watchdog] STALL <Name> no output for <n>s ...`.
- It is designed to be launched with `run_in_background: true` so a controller can poll via `job_output` about every 30 seconds.

## Parameters And Example
- `Name` sets default log/state file names; `Command` is a string run via `Invoke-Expression` or a scriptblock.
- `LogPath` defaults to `.task-state\<Name>.log`; `StatePath` defaults to `.task-state\<Name>.state.json`.
- `IntervalSeconds` defaults to 30 and `StallSeconds` defaults to 120.
- Example command: `pwsh -NoProfile -File .\dsh\scripts\task-watchdog.ps1 -Name demo -Command 'Start-Sleep -Seconds 65; Write-Output done' -IntervalSeconds 10`.


<!-- MEMORY_FIELDS
{
  "category": "script",
  "name": "task_watchdog",
  "source_extraction_id": "d261c4c8e86440f898e51cf73e0efdf9",
  "version": 1,
  "memory_type": "entities"
}
-->