# 摘要
# DSH Task Watchdog
Helper script for running long DSH harness commands such as builds, full test suites, bulk queries, and long orchestrations without silently blocking the controller.

## Usage
- Script path: `D:\repository\skills\dsh\scripts\task-watchdog.ps1`.
- Wrap a command that may exceed about one minute and launch it with `run_in_background: true`; poll the job with job_output roughly every 30 seconds.
- Parameters: `Name`, `Command`, `LogPath`, `StatePath`, `IntervalSeconds` (default 30), `StallSeconds` (default 120), plus standard PowerShell common parameters.
- There is no `WorkDir` parameter; rely on the pwsh tool's workdir setting instead.
- Writes a JSON state file `.task-state\<Name>.state.json` with name, pid, startTs, lastHeartbeat, status, logPath, exitCode, endTs, and appends all command output to `.task-state\<Name>.log`.
- Prints a heartbeat every IntervalSeconds and a STALL warning when no output arrives for StallSeconds.

## Practice
- On 2026-12-10, the lease-contract H5 build was launched through this watchdog in the background with the state directory placed under `$env:TEMP` to keep build artifacts out of the project tree.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "category": "workflow",
  "name": "dsh_task_watchdog",
  "source_extraction_id": "29e4257b41f842d5be6941754d17ec0c",
  "version": 1,
  "memory_type": "entities"
}
-->