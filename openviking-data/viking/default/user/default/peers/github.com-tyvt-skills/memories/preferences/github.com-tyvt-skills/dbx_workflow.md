# 摘要
- Read DBX reference material only for query or writeback work, not together with the main skill entry.
- Investigate root causes in this order: symptom, real data, then code.
- When field names, enums, or response structures are uncertain, verify the table structure and inspect a sample row before reading business code.
- Merge related queries for the same connection and object into one multi-statement `dbx_execute_query`.
- For long text, get `LENGTH`, compute the segment count, and retrieve all segments in one SQL statement; if it is still truncated, switch to `git log`.
- For child tasks or empty descriptions, query the parent task and `zt_storyspec.spec`.
- Read `zt_action` comments before editing a bug; later `commented` entries can override `steps`, and endpoint paths, inputs, and field names in comments must be copied verbatim.
- For cross-project reuse, search with `git log --grep=<keyword>`.
- Retry a prohibited DBX approach at most once; then switch SQL or tool.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "dbx_workflow",
  "source_extraction_id": "eb40d64555464553b511e1aa0731ae5f",
  "version": 1,
  "memory_type": "preferences"
}
-->