- Before retrying a failed batch memory apply, confirm the script is idempotent (re-read, hash compare, frontmatter merge) and inspect the audit log for partial progress instead of assuming the whole run failed.
- When embedding rebuilds disconnect under batch load but service health checks and a direct embedding test both pass, treat the failures as transient load issues and confirm persistence through frontmatter read-back.
- OpenViking normalizes URIs containing spaces to underscores on write, creating a separate duplicate file instead of updating the original; read back both URI forms to detect the duplicate.
- Treat an audit verdict as landed only when the original audited URI has the expected frontmatter; an underscored duplicate with frontmatter does not update the source memory, and under no-delete/no-body-change constraints leave the source unmarked for a later script fix.

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "openviking_write_persistence",
  "source_extraction_id": "e38c08b00c954cba9b5b8476b4c96643",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "preferences"
}
-->