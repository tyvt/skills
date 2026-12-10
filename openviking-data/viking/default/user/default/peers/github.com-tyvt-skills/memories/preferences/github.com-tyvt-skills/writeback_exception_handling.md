
# 摘要
- Treat skipped=0 as the normal success condition; when skipped items have a documented URI normalization or backend limitation, report the counts and reason instead.
- When apply readback reports skipped because a filename with spaces causes URI normalization mismatch, treat it as a normalization difference rather than a concurrent change; the memory body is unaffected and completion can still be reported.
- If a URI containing spaces is rejected by both the CLI and MCP write paths with INVALID
（本条已做标题级中文化，技术细节保留英文。）


<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "writeback_exception_handling",
  "source_extraction_id": "cc94ff44fa084d359b0986ba2540cb4d",
  "peer_id": "github.com-tyvt-skills",
  "version": 7,
  "memory_type": "preferences"
}
-->