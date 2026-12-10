# 摘要
# Rerank Memories Script
scripts/memory-pipeline/rerank_memories.py is the consumption-side CLI for reranking OpenViking find results in the bug_root_cause pipeline.

## Behavior
- Combines `ov find` with automatic `ov grep` when the candidate pool is below 4.
- Uses `extract_viking_uris` to parse URIs broken at `bug_`/`root_cause.md`, preserves case, and reranks by path plus title.
- Supports `--fallback-grep` and `--no-fallback-grep`; by default fallback grep triggers when top≤5 and all `path_score` values are 0 (`rerank_memories.py:279-292`).
- Scoped rerank was used after full `entities/` `ov find` missed anchors.

## Results And Changes
- RLockUtil false recall was reranked to data-property #1; zs-table expanded the pool to 4 and was reranked.
- `python -m py_compile rerank_memories.py` passed.
- Manual RLockUtil and zs-table smoke tests passed.
- Commit `9286d0212` was pushed with only `rerank_memories.py` and `changed_files_ab.py`.



（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "scripts",
  "name": "rerank_memories",
  "source_extraction_ids": [
    "6be1a7642a2d4ae18b62a6e0154b117c",
    "fbbba6cacc1e435e81bf7a2d040898cd"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->