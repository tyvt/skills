# 摘要
于 2026-12-10 at hop3, real writes to -H5-c27be0a2 hit an API Error; two attempts failed with a traceback at extract_decisions.py:516, and the root cause was a reindex/index lock plus a busy MCP write probe.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...real write to -H5-c27be0a2 hit an API Error, two attempts failed with traceback at extract_decisions.py:516; root cause is a reindex/index lock on the subtree, not just queue pending, and the MCP write probe was also busy....


<!-- MEMORY_FIELDS
{
  "event_name": "write_api_failure",
  "goal": "record write failure",
  "summary": "On 2026-12-10 at hop3, real writes to -H5-c27be0a2 hit an API Error; two attempts failed with a traceback at extract_decisions.py:516, and the root cause was a reindex/index lock plus a busy MCP write probe.",
  "ranges": "12-13",
  "source_extraction_id": "2df1df898fb649de938f4c47411dc668",
  "version": 1,
  "memory_type": "events"
}
-->