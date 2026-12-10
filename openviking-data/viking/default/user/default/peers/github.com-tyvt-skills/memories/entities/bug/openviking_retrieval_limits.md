# openviking retrieval limits（实体记录）


# openviking_retrieval_limits

技术记忆（openviking_retrieval_limits）。

# OpenViking Retrieval Limits
OpenViking 0.5.5 has consumer-side retrieval gates and keyword-search limits that make newly written memories hard to recall.

## Retrieval Gating
- 2026-12-10: file-level embeddings exist and are stored, but find/search return only directory-level `.abstract.md` files, not file-level results.
- The likely root cause is recursive search: when parent directory L0/L1 summaries miss, traversal never reaches child files.
- Six new `bug_root_cause/` samples rarely appeared in category find; most queries returned only `.overview` and the old `delete_id_mismatch` memory.
- `ov overview` for `bug_root_cause` listed only `delete_id_mismatch`, while `ov tree` showed new files such as `zhi2-web-admin` and `data-property`, proving stale overviews.
- If the embedding model changes around writes or services fluctuate, for example Ollama is unavailable, vector consistency can also be affected, but directory-summary gating is more likely.

## Keyword And Validation Limits
- `keywords` search being unsupported is not a configuration error: BM25 is only supported by cloud VikingDB/volcengine backends, while local Ollama + local engine is rejected at the request boundary.
- `find` uses pure vector semantic search and does not pass through BM25; the CLI cannot run an A/B test with and without a `changed_files` filter.
- The offline rerank script, which reads frontmatter and applies weighting, is currently the only feasible validation and consumption method.

## Diagnosis
- Use `ov grep` on unique `changed_files` values to confirm a file is stored.
- Use `ov overview` to check whether directory L1 summaries reflect new entries.
- When the overview is stale, use `ov reindex ... --mode semantic_and_vectors` to refresh the subtree.


<!-- MEMORY_FIELDS
{
  "category": "bug",
  "name": "openviking_retrieval_limits",
  "source_extraction_id": "dcb8fa0b6b8042968028f6322cb50683",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->