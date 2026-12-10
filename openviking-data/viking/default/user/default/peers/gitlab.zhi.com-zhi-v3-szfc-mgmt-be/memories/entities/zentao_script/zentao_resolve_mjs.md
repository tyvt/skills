# 禅道 Resolve Script
zentao-resolve.mjs is a Node.js script that generates a fixed bug-resolution writeback sequence for the new Zentao database.
## Workflow
- It wraps begin transaction, UPDATE zt_bug, INSERT zt_action, in-transaction verification, commit, and close session.
- It accepts bugId plus comment as positional HTML, --comment-file, --comment-b64, or --attach fileID:ext values.
- It warns that comments with apostrophes, newlines, or HTML should use comment-file or comment-b64 to avoid PowerShell quoting errors.
- Every database call must include connection_name "新禅道".
## Writeback Constraints
- The generated update sets zt_bug status='resolved', resolution='fixed', resolvedBuild='trunk', resolvedBy=ACTOR, resolvedDate=NOW(), assignedTo=openedBy, and edit metadata.
- The insert into zt_action uses 14 columns and stores files as comma-separated attachment IDs or NULL; the read column is escaped.
- The script is hardcoded for bug resolved flow and is not applicable to story comment writeback; story 1546 needed a custom commented action insert instead.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "zentao_script",
  "name": "zentao_resolve_mjs",
  "source_extraction_id": "4e2ead22757244178b4035f08226b86e",
  "version": 1,
  "memory_type": "entities"
}
-->