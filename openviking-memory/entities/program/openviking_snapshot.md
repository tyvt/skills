# OpenViking 快照备份
`run-openviking-snapshots.ps1` is the wrapper that snapshots and git-pushes OpenViking memory data.

## Audit
- Audit status is valid, last checked `2026-11-28T11:33:57+08:00`.
- The audit verified that `skills/scripts/run-openviking-snapshots.ps1` and `skills/scripts/snapshot-memory-migration-archive.mjs` exist.

## Wrapper And Schedule
- Windows scheduled task `OpenViking-Memory-Snapshot` runs it daily at 03:00 with `-Reason scheduled -Push`, and every run logs to `%TEMP%/openviking-snapshot/<timestamp>.log`.
- It mirrors `data/viking/default/user/default/`, `data/vectordb/`, and `backend_meta.json` into `skills/openviking-data/` using robocopy `/MIR` guards and zero-fill protection for memory `.md`.
- A third step added on 2026-11-09 runs `scripts/snapshot-memory-migration-archive.mjs`.
- With `--commit --push`, it uses `git add openviking-data` only, commits `chore(openviking-data): 全量快照 N files (reason)`, and pushes `origin main` with retries.
- Git remote is `tyvt/skills.git`, node v22.23.2 is available, and observed repository directories include `D:\repository\skills\openviking-autostart`, `D:\repository\skills\openviking-data`, and `D:\repository\skills\openviking-memory`.

## Known Issues
- Push-success detection gave false negatives on 2026-11-09: the snapshot and local commit `c9a15051` reached GitHub as an ancestor of `origin/main` `d1e022e9`, yet the script reported push failure EXIT 1.
- The wrapper once stopped OpenViking for the vectordb copy and restarted only `if ($wasRunning)` via `Start-OpenVikingIfDown`; it did not start Ollama or verify the server, leaving OV down from 2026-11-09 until the watchdog revived it at 16:58.
- Hardened on 2026-11-09 in commit `0c12dc40`, branch `fix/ov-snapshot-restart`, ff-merged to `main`: stop waits for port 1933 to free; start brings up Ollama like `start-server.bat`, polls until 1933 listens, logs a clear error if not, and leaves the watchdog only as a backstop.

## Registration
- `register-openviking-memory-schedule.ps1` registers the Windows task with `-Push` for daily commit plus push.
- Without `-Push`, it registers daily commit only.
- With `-Weekly -At "02:30" -Push`, it registers a weekly Sunday 02:30 push.
- With `-Unregister`, it deletes the task.


<!-- MEMORY_FIELDS
{
  "category": "program",
  "name": "openviking_snapshot",
  "source_extraction_id": "e4853649b62247e8b98aca48b098a3c6",
  "version": 7,
  "memory_type": "entities"
}
-->