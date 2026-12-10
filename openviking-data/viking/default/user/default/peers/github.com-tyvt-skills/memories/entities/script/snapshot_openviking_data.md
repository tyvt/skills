# snapshot openviking data（实体记录）


# snapshot_openviking_data

技术记忆（snapshot_openviking_data）。

# snapshot-openviking-data.mjs
The script mirrors OpenViking memory-related data from the local OpenViking data root into skills/openviking-data for repository snapshots.

## Backup Scope
- Backs up data/viking/default/user/default/ including memories, peers, sessions, skills, resources, privacy, and summaries.
- Backs up data/vectordb/ vector index and data/viking/default/backend_meta.json plus same-level metadata when present.
- Excludes data/_system/, data/.openviking.lock, pending/, and state/ as runtime-only, non-knowledge, or recomputable files.

## Usage
- Runs as `node scripts/snapshot-openviking-data.mjs [--commit] [--push] [--reason manual]`.
- `--commit` commits snapshot changes, `--push` pushes them, and `--reason` sets the snapshot reason; the default reason is manual.

## Copy And Guard Behavior
- copyFileRetry retries EBUSY and EPERM copy failures up to 8 times with 1500 ms waits.
- mirrorVectordbRobocopy uses robocopy /MIR normally but skips purge with copy-only /E /XO when the source has fewer than 10 files or less than 50% of the last vectordb baseline.
- The last vectordb baseline is read from .snapshot-meta.json under bySection.vectordb.files.

## Validation
- Markdown validation rejects empty files, files with more than 5% zero bytes, and files containing "MEMORY_FIELDS" that do not end with "-->".
- Validation applies to .md files under memories/ or paths containing /memories/, excluding dotfiles.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "script",
  "name": "snapshot_openviking_data",
  "source_extraction_id": "0eef36d3aabd4074aaae1da794e858a6",
  "version": 1,
  "memory_type": "entities"
}
-->