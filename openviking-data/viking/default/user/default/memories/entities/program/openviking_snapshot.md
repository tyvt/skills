# 记录 OpenViking 快照 Backup

---
audit_status: valid
last_checked: 2026-11-28T11:33:57+08:00
verdict_note: skills/scripts 下 run-openviking-snapshots.ps1 与 snapshot-memory-migration-archive.mjs 均存在
---

# OpenViking Snapshot Backup
`run-openviking-snapshots.ps1` is the wrapper that snapshots and git-pushes the OpenViking memory data.

## Behavior
- Windows scheduled task `OpenViking-Memory-Snapshot` runs it daily at 03:00 with `-Reason scheduled -Push`
- Mirrors `data/viking/default/user/default/`, `data/vectordb/`, `backend_meta.json` into `skills/openviking-data/` (robocopy /MIR guard, zero-fill on memory `.md`)
- A third step (added 2026-11-09) runs `scripts/snapshot-memory-migration-archive.mjs`, mirroring `memory-migration/out/` into the separate top-level `memory-migration-archive/` (raw exports) via `robocopy /MIR` with the same source-too-small skip-/PURGE guard and zero-fill protection as vectordb, committing into its own git history so `openviking-data/` stays a pure mirror; archive-local `README.md`/`.snapshot-meta.json` are excluded via `/XF`
- With `--commit --push`: `git add openviking-data` only, commits `chore(openviking-data): 全量快照 N files (reason)`, pushes `origin main` with retries
- Logs every run to `%TEMP%/openviking-snapshot/<timestamp>.log`

## Known Issues
- Push-success detection gives false negatives: on 2026-11-09 the snapshot + local commit `c9a15051` reached GitHub (ancestor of `origin/main` `d1e022e9`) yet the script reported push failure (EXIT 1), flagging the task failed
- Wrapper stopped OpenViking for the vectordb copy and restarted only `if ($wasRunning)` via `Start-OpenVikingIfDown`, which did NOT start Ollama and did NOT verify the server returned — causing OV to stay down (e.g. 2026-11-09 until watchdog revived at 16:58). Hardened on 2026-11-09 (commit `0c12dc40`, branch `fix/ov-snapshot-restart`, ff-merged to `main`): stop now waits for port 1933 to free; start brings up Ollama (mirroring `start-server.bat`) and polls until 1933 is listening, logging a clear error if not, so the watchdog is only the backstop.

## Related Facts
- Raw exports in `memory-migration/out/` are 240 MB / 4359 files (cursor/workbuddy/opencode); were temporarily copied into `openviking-data/source-exports/` before commit dc290366 on 2026-11-09 (scanned for NUL-filled files, none found), violating the pure-mirror contract of openviking-data/; on 2026-11-09 they were moved (git rename, 4359 files, history preserved) to a separate top-level `memory-migration-archive/` with a dedicated archive snapshot script (third step in the wrapper); the refactor was committed locally and merged to `main` at `db2fd1bc`; its buggy pre-`/XF`-fix version was pushed to `origin/main` that day, but a `robocopy /MIR` purge bug was then found (it deleted archive-local `README.md` and `.snapshot-meta.json` because they are absent from the source); the fix (added `/XF` exclusion and made the before/after file-count set symmetric so `removed` is accurate) was committed as `1724a2f4`, merged to `main`, and pushed via background retry (GitHub connectivity flapping); the local `main` working tree already held the corrected script, so the scheduled 03:00 task uses the fixed version
- Git remote `tyvt/skills.git`; node v22.23.2 available

## Operations
- `snapshot-openviking-memory.mjs` writes the flat historical `memories/` snapshot into `openviking-memory/`; `snapshot-openviking-data.mjs` writes the full quality data tree (`user/default` including `sessions/` plus `vectordb/`, excluding `_system`) into `openviking-data/`).
- Runtime source of truth is `%USERPROFILE%\.openviking\data\viking\default\user\default\`.
- `register-openviking-memory-schedule.ps1` registers the Windows task: with `-Push` for daily commit plus push, without `-Push` for daily commit only, with `-Weekly -At "02:30" -Push` for weekly Sunday 02:30 push, and `-Unregister` to delete the task.
- Validation checks every `.md` for NUL zero-filling above 5% and requires the file to end with `-->` (MEMORY_FIELDS tail block); failure exits 2 and skips the git commit.
- `memory-migration/import-all.mjs` auto-runs with `--commit --push --reason import-all-complete` after every project finishes; imports started before the hook was added need a manual run. Manual sync from `D:\repository\skills`: run `node .\scripts\snapshot-openviking-data.mjs --commit --push --reason manual` then `node .\scripts\snapshot-openviking-memory.mjs --commit --push --reason manual`.
- `openviking-memory/.snapshot-meta.json` is updated on each sync and committed to Git.

<!-- MEMORY_FIELDS
{
  "category": "program",
  "name": "openviking_snapshot",
  "source_extraction_id": "2cc548be2f76473a9f5676e6d152b9dd",
  "version": 6,
  "memory_type": "entities"
}
-->