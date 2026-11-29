- After apply, verify the final state of skipped URIs before reporting.
- When a skip occurs because the body landed but readback or frontmatter did not become effective, report the frontmatter as not applied for this round and expect it to be selected again after cooldown.
- Treat a spaced memory filename as a possible URI normalization mismatch cause for a skipped apply; report the specific skipped item and verify its final state before closing the audit.
- When a spaced memory URI is skipped, do not rely on `ov read` for exact-URI verification because it also normalizes spaces to underscores; use an exact-URI read path such as the MCP read tool.
- If an MCP write also normalizes a spaced URI to an underscore URI, check both the underscore and original spaced URI directly, because frontmatter may land on a normalized duplicate while the original memory remains unmarked.
- Note that `ov` CLI writes also normalize spaced URIs to underscore URI copies; a reported skip may still have landed frontmatter on the normalized copy while the original spaced URI body remains unchanged.
- After a direct rewrite to normalized URIs, recheck final stats and explicitly report that stats may still count the original spaced memories as unselected; leave merge or deletion for later or human decision when the task forbids deleting memories.
- Use `list_all_uris()` to discover the true stored URI forms before batch verification: some URIs keep their original spaces and were never normalized, so a blind space-to-underscore conversion can miss the real node; read each candidate URI form directly.

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "audit_skipped_uri_handling",
  "source_extraction_id": "ceed5ef500544edf8e72cd9631fce70f",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "preferences"
}
-->