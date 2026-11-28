- Generate `result.json` by matching URIs and hashes directly from `select.json` instead of transcribing them manually.
- Confirm all selected URIs resolve with current content through a batched read before writing verdicts; record any `NOT_FOUND` URI separately.
- Include evidence-based notes with each verdict in `result.json`.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "audit_result_preparation",
  "source_extraction_id": "9ce121b2a5dc4ab9a0e617ec8a66685a",
  "version": 1,
  "memory_type": "preferences"
}
-->