- Use `zentao-resolve.mjs` output as the only bug writeback template; do not handwrite INSERT statements.
- Use `--comment-file` or `--comment-b64` when the comment contains apostrophes, newlines, or HTML; avoid positional comment arguments.
- Write only to `新禅道`; never write to old Zentao.
- Execute each generated `mcp_gateway` step with `connection_name` and the correct `session_id`.
- Recheck `resolvedBy`, `resolvedDate`, and `resolution` after writeback.
- Use HTML bug comments containing root cause, fix, and verification evidence such as build time, deployment site, and commit number.


<!-- MEMORY_FIELDS
{
  "user": "Default User",
  "topic": "zentao_bug_writeback",
  "source_extraction_id": "4a4a1bb3532e4fef98132e327109731a",
  "version": 1,
  "memory_type": "preferences"
}
-->