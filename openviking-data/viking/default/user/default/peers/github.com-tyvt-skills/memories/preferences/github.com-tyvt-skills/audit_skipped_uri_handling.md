- After apply, verify the final state of skipped URIs before reporting.
- When a skip occurs because the body landed but readback or frontmatter did not become effective, report the frontmatter as not applied for this round and expect it to be selected again after cooldown.
- Treat a spaced memory filename as a possible URI normalization mismatch cause for a skipped apply; report the specific skipped item and verify its final state before closing the audit.
- When a spaced memory URI is skipped, do not rely on `ov read` for exact-URI verification because it also normalizes spaces to underscores; use an exact-URI read path such as the MCP read tool.
- If an MCP write also normalizes a spaced URI to an underscore URI, check both the underscore and original spaced URI directly, because frontmatter may land on a normalized duplicate while the original memory remains unmarked.
- Note that `ov` CLI writes also normalize spaced URIs to underscore URI copies; a reported skip may still have landed frontmatter on the normalized copy while the original spaced URI body remains unchanged.
- After a direct rewrite to normalized URIs, recheck final stats and explicitly report that stats may still count the original spaced memories as unselected; leave merge or deletion for later or human decision when the task forbids deleting memories.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "audit_skipped_uri_handling",
  "source_extraction_id": "9ce121b2a5dc4ab9a0e617ec8a66685a",
  "version": 1,
  "memory_type": "preferences"
}
-->