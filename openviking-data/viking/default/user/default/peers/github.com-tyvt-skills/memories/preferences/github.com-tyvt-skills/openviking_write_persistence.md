（技术记忆摘要。）

- Before retrying failed bulk memory write-back, first confirm the script is idempotent (reread, hash comparison, frontmatter merge) and check the audit log for partial progress instead of assuming the whole run failed.
- When embedding rebuild fails under bulk load but service health checks and direct embedding tests pass, treat the failures as transient load issues and confirm persistence through frontmatter readback.
- When OpenViking normalizes a URI containing spaces into underscores during write, it creates a separate duplicate file instead of updating the original; check both URI forms to detect duplicates.
- Treat an audit verdict as landed only when the expected frontmatter appears on the original audited URI; a frontmatter-bearing underscore duplicate does not update the source memory, so under no-delete/no-body-change constraints leave the source unmarked for later script repair.
- Treat a generic `OpenViking API Error` from `ov write --from-file` during `extract_decisions.py` writes as an API-level failure distinct from deferrable CONFLICT states; the built-in retry wrapper (3 attempts with 2s delay) may not recover and the run can exit code 1 with `written=0 skipped=0`, so diagnose the API error and verify persistence by readback rather than waiting for a queue to clear.


<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "openviking_write_persistence",
  "source_extraction_id": "993ee2ddfd484df6a1c03f3502bc5eab",
  "peer_id": "github.com-tyvt-skills",
  "version": 4,
  "memory_type": "preferences"
}
-->