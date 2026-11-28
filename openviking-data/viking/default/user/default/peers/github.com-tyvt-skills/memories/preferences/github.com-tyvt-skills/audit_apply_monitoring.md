- Expect apply to take about three OpenViking operations per item, frontmatter read, write, and read-back verification with embedding; monitor the audit log by item index, at roughly 11–12 seconds per item.
- If apply runs long because embedding rebuilds disconnect, collect the background job before computing final coverage stats.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "audit_apply_monitoring",
  "source_extraction_id": "9ce121b2a5dc4ab9a0e617ec8a66685a",
  "version": 1,
  "memory_type": "preferences"
}
-->