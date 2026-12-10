# OpenViking 记忆快照
`snapshot-openviking-memory.mjs` writes a flat Markdown memory snapshot into the OpenViking memory mirror.

## Output
- It writes the flat historical `memories/` snapshot into `openviking-memory/`.
- `openviking-memory/.snapshot-meta.json` is updated on each sync and committed to Git.

## Source And Validation
- Runtime source of truth is `%USERPROFILE%\.openviking\data\viking\default\user\default\`.
- Validation checks every `.md` for NUL zero-filling above 5% and requires the file to end with `-->` (MEMORY_FIELDS tail block).
- Validation failure exits 2 and skips the git commit.


<!-- MEMORY_FIELDS
{
  "category": "script",
  "name": "snapshot_openviking_memory",
  "source_extraction_id": "e4853649b62247e8b98aca48b098a3c6",
  "version": 1,
  "memory_type": "entities"
}
-->