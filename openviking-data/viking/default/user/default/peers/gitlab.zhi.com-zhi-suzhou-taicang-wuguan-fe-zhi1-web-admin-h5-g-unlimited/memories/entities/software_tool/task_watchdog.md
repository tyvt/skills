# task-watchdog.ps1
task-watchdog.ps1 wraps long-running commands with forced logging, heartbeat updates, and stall warnings.

## Purpose
- Designed for commands that may take longer than about one minute, such as builds, full test suites, bulk queries, and long orchestration.
- Intended to be launched with run_in_background: true so a controller can poll it with job_output about every 30 seconds.

## Files
- Default log path is .task-state\<Name>.log.
- Default state path is .task-state\<Name>.state.json.
- The state JSON fields are name, pid, startTs, lastHeartbeat, status, logPath, exitCode, and endTs.

## Parameters
- Required parameters are Name and Command.
- Optional LogPath and StatePath override the default log and state files.
- IntervalSeconds defaults to 30 and controls heartbeat frequency.
- StallSeconds defaults to 120 and controls when a no-output STALL warning is printed.

## Output
- Every heartbeat prints [watchdog HH:mm:ss] <Name> running <elapsed>s and refreshes lastHeartbeat.
- A stall prints [watchdog] STALL <Name> no output for <n>s ....

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited",
  "category": "software_tool",
  "name": "task_watchdog",
  "source_extraction_id": "49ef61e7ee484c46b6b2e9cfdbdb6a77",
  "version": 1,
  "memory_type": "entities"
}
-->