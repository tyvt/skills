- `ov reindex <uri> --mode <vectors_only|semantic_and_vectors>` rebuilds vectors or regenerates semantic artifacts then vectors; use `--wait true` to block or `--wait false` for background, and `--recursive=false` to refresh only the target directory.
- Reindexing a URI while a reindex is already active fails with CONFLICT "reindex in progress".
- Writing to a URI covered by an active reindex can fail with CONFLICT "resource is busy and cannot be written now"; retry after the reindex finishes.
- After such a write conflict, the target file can be reported NOT_FOUND on read, so verify with a fresh write or reindex.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "openviking_reindex",
  "source_extraction_id": "f3b1f379600b45f5b7267d7cb199a7a7",
  "version": 1,
  "memory_type": "preferences"
}
-->