# Task Watchdog
`task-watchdog.ps1` is a PowerShell long-task watchdog located at `D:\repository\skills\dsh\scripts\task-watchdog.ps1`.

## Purpose
- Wraps commands that may take longer than about one minute, such as builds, full test suites, bulk queries, and long orchestration.
- Designed for background launch with `run_in_background: true` and polling through `job_output` about every 30 seconds.
- Uses a task name to derive default log and state paths under `.task-state\`.

## Observed Behavior
- Writes a JSON state file to `.task-state\<Name>.state.json` with `name`, `pid`, `startTs`, `lastHeartbeat`, `status`, `logPath`, `exitCode`, and `endTs`.
- Appends all command output to `.task-state\<Name>.log`.
- Prints `[watchdog HH:mm:ss] <Name> running <elapsed>s` every `-IntervalSeconds` and refreshes `lastHeartbeat`.
- Prints `[watchdog] STALL <Name> no output for <n>s ...` after `-StallSeconds`.
- Uses `Set-StrictMode -Version Latest` and `$ErrorActionPreference = 'Stop'`.

## Parameters
- Mandatory parameters are `-Name` for the task name/default file names and `-Command` as a string run through `Invoke-Expression` or a scriptblock.
- Optional parameters are `-LogPath`, `-StatePath`, `-IntervalSeconds` with default 30, and `-StallSeconds` with default 120.
- The observed file had 211 lines and included an example command using `pwsh -NoProfile -File .\dsh\scripts\task-watchdog.ps1 -Name demo -Command 'Start-Sleep -Seconds 65; Write-Output done' -IntervalSeconds 10`.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "script",
  "name": "task_watchdog",
  "source_extraction_id": "898a4d8ef5bc4a6794aee59b68e8ab2c",
  "version": 1,
  "memory_type": "entities"
}
-->