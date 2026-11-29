- Treat `ov write` as normalizing URIs containing spaces or special characters such as `~` into underscores; readback at the original spaced URI fails when the write lands at the normalized URI, so mark these apply writes skipped rather than failed.
- Spaced and underscored URI variants can coexist as duplicate nodes; writes targeting a spaced URI may land on a pre-existing underscore-named duplicate, which explains readback misses.
- Batch-verify all skipped URIs in one script that reuses the audit tool helpers `read_full` and `parse_frontmatter`, normalizes spaces to underscores, checks whether `audit_status` matches the expected verdict, and also reads the original space URI directly when the normalized read is null.
- For many skipped URIs, use one `ov grep` pass to map frontmatter statuses and one full `ov ls` pass to enumerate stored URI forms instead of issuing slow per-URI reads; write compact UTF-8 results for reliable inspection.
- All tested URI write paths normalize spaces server-side: CLI `ov write`, HTTP `/api/v1/content/write`, and MCP `write` through JSON-RPC. None can target the original spaced URI directly.
- A normal MCP write timed out after 10 seconds and did not land; after a timeout, check service health and read back before deciding whether to retry or switch paths.
- A long-timeout direct MCP JSON-RPC call can bypass the MCP client's 10-second timeout, but its write still normalizes spaces.
- HTTP raw reads include a `<!-- MEMORY_FIELDS ... -->` trailer; an original spaced memory and its underscore copy may carry different metadata. Compare bodies with that trailer excluded.
- Do not overwrite an original spaced memory with the whole underscore copy when the copy has minimal MEMORY_FIELDS; preserve the original MEMORY_FIELDS and prepend only the frontmatter to the original full content.
- The reliable two-step fix is to write the corrected content (frontmatter plus original full content) to the underscore URI, then use `fs/mv` from the underscore URI to the original spaced URI; `fs/mv` preserves exact spaces and removes the duplicate node.
- Verify each repaired URI by reading back the original spaced URI, confirming frontmatter is present, `audit_status` equals the expected verdict, MEMORY_FIELDS is preserved, body equality holds excluding the trailer, and no underscore duplicate remains.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "audit_writeback",
  "source_extraction_id": "1e212bb62cbf453abfb2f19446624b1d",
  "version": 1,
  "memory_type": "preferences"
}
-->