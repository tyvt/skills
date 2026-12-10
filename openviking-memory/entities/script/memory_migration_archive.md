# 记忆迁移归档快照
`snapshot-memory-migration-archive.mjs` mirrors raw migration exports into a separate archive repository.

## Script Behavior
- It mirrors `memory-migration/out/` into separate top-level `memory-migration-archive/` using `robocopy /MIR`.
- It uses the same source-too-small skip-/PURGE guard and zero-fill protection as the vectordb copy.
- It excludes archive-local `README.md` and `.snapshot-meta.json` with `/XF`.
- It commits into its own git history so `openviking-data/` remains a pure mirror.

## Migration History
- Raw exports in `memory-migration/out/` are 240 MB / 4359 files from `cursor`, `workbuddy`, and `opencode`.
- Before commit `dc290366` on 2026-11-09, they were temporarily copied into `openviking-data/source-exports/`, scanned for NUL-filled files with none found, violating the pure-mirror contract.
- On 2026-11-09 they were moved by git rename, preserving history for 4359 files, into top-level `memory-migration-archive/` with a dedicated archive snapshot script.
- The refactor was committed locally and merged to `main` at `db2fd1bc`.

## Purge Bug Fix
- The buggy pre-`/XF` version was pushed to `origin/main` on 2026-11-09, but `robocopy /MIR` deleted archive-local `README.md` and `.snapshot-meta.json` because they are absent from the source.
- The fix added `/XF` and made before/after file-count sets symmetric so `removed` is accurate.
- The fix was committed as `1724a2f4`, merged to `main`, and pushed via background retry during GitHub connectivity flapping.
- Local `main` already held the corrected script, so the scheduled 03:00 task uses the fixed version.

## Related Automation
- `memory-migration/import-all.mjs` auto-runs with `--commit --push --reason import-all-complete` after every project finishes.
- Imports started before the hook was added need a manual run.


<!-- MEMORY_FIELDS
{
  "category": "script",
  "name": "memory_migration_archive",
  "source_extraction_id": "e4853649b62247e8b98aca48b098a3c6",
  "version": 1,
  "memory_type": "entities"
}
-->