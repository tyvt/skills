- When applying audit verdicts through the ov CLI, URIs containing spaces are normalized to underscores in filenames; readback verification then fails to match those candidates, so they are reported as skipped rather than verified.
- When OpenViking writeback readback verification fails because filenames containing spaces are normalized to underscores on write, treat it as a known path-normalization quirk rather than a concurrency change, skip those items for the current round, and check that the skipped items' valid/invalid distribution is consistent with the total verdict distribution.
- For space-containing URIs, a confirmed side effect can be underscored duplicate memories with frontmatter while the original spaced URI remains unchanged; note and skip these items instead of force-fixing or deleting them in that round.
- OpenViking also normalizes special characters such as Portuguese accents in URIs to underscores; original-URI readback can fail even when the write succeeded.

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "audit_writeback_quirks",
  "source_extraction_id": "1b853206ca4848d58bac20ed0fd1f35b",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "preferences"
}
-->