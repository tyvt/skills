# task-watchdog.ps1（实体记录）
Long-task watchdog in the skills repository that wraps commands with forced logging and a heartbeat state file.
## Description
- Located at `D:\repository\skills\dsh\scripts\task-watchdog.ps1`.
- Runs a command string via Invoke-Expression or a scriptblock, intended to be launched with run_in_background: true and polled through job_output.
## State And Logging
- Writes JSON state to `.task-state\<Name>.state.json` with name, pid, startTs, lastHeartbeat, status, logPath, exitCode, and endTs.
- Appends all command output to `.task-state\<Name>.log`.
- Prints a heartbeat every -IntervalSeconds (default 30) and a STALL warning after -StallSeconds (default 120) without output.
## Parameters And Issue
- Parameters include Name, Command, LogPath, StatePath, IntervalSeconds, and StallSeconds.
- A background launch on 2026-12-10 failed with "A parameter cannot be found that matches parameter name 'Workdir'" because the script defines no Workdir parameter.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "script",
  "name": "task_watchdog",
  "source_extraction_id": "f3b1f379600b45f5b7267d7cb199a7a7",
  "version": 1,
  "memory_type": "entities"
}
-->