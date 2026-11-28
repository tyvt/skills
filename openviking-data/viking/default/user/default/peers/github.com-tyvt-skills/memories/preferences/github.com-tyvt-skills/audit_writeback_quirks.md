- When applying audit verdicts through the ov CLI, URIs containing spaces are normalized to underscores in filenames; readback verification then fails to match those candidates, so they are reported as skipped rather than verified.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "audit_writeback_quirks",
  "source_extraction_id": "d6cc73a73f024f80a6811df49e837278",
  "version": 1,
  "memory_type": "preferences"
}
-->