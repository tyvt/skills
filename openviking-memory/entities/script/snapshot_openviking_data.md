# OpenViking 数据快照
`snapshot-openviking-data.mjs` writes the full OpenViking data tree into the data mirror.

## Output
- It writes the full quality data tree into `openviking-data/`.
- The tree includes `user/default` with `sessions/` plus `vectordb/` and excludes `_system`.

## Manual Sync
- Manual sync from `D:\repository\skills` runs `node .\scripts\snapshot-openviking-data.mjs --commit --push --reason manual`.
- It is followed by `node .\scripts\snapshot-openviking-memory.mjs --commit --push --reason manual`.


<!-- MEMORY_FIELDS
{
  "category": "script",
  "name": "snapshot_openviking_data",
  "source_extraction_id": "e4853649b62247e8b98aca48b098a3c6",
  "version": 1,
  "memory_type": "entities"
}
-->