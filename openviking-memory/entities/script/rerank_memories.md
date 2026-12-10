# 摘要
# rerank_memories.py
A memory-pipeline script at `D:\repository\skills\scripts\memory-pipeline\rerank_memories.py` for consumer-layer reranking of OpenViking memory search results.

## Purpose
- Performs reranking outside OpenViking's built-in filtering using path and title scores.
- Expands the candidate pool with `ov grep` when `find` returns too few results, such as a single result.
- Addresses stale overviews where only `delete_id_mismatch` was listed due to retrieval gating.

## Design Details
- Uses `ov grep --uri=<scope> -n <before> -L <after> "<keyword>"` to find matches across files.
- Fixed multi-line URI parsing from `ov grep` output.
- Enables grep expansion by default when the `find` pool is small.
- Tested with zs-table and RLockUtil queries in the `bug_root_cause` scope.

## Relations
- Part of the skills memory-pipeline scripts.
- Operates on OpenViking v0.5.5 memory stores.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "category": "script",
  "name": "rerank_memories",
  "source_extraction_id": "9c69fb88bdb7407db603e5aae7572023",
  "version": 1,
  "memory_type": "entities"
}
-->