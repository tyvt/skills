- Report `verify:ok` from frontmatter readback rather than assuming the write failed.
- The local embedding service is Ollama; disconnection can cause individual readback verification failures and skipped items while the verdict remains valid and the write returns ok.
- During audit writeback, for environment-only Ollama disconnections, avoid automatic retries or user confirmation in the same round; treat it as an environment issue that does not affect other writebacks.
- Report `post_persist_embedding_err` entries as post-write embedding rebuild errors; if frontmatter readback passes, state that they do not change the audit verdict.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "audit_embedding_disconnections",
  "source_extraction_id": "9ce121b2a5dc4ab9a0e617ec8a66685a",
  "version": 1,
  "memory_type": "preferences"
}
-->