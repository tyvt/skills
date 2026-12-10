- For ZenTao work, use only the new ZenTao site at http://zentao-biz.zhi.com and query/write through the DBX connection named "新禅道"; treat the old ZenTao database as read-only because its ID space overlaps.
- Read zt_action comments before starting; backend interface changes are recorded in comments, and relying only on steps can invalidate the whole analysis round.
- Use references/dbx.md for ZenTao query and write-back procedures, and start work through references/worktree.md.
- Honor the user-specified landing location as a hard constraint, and keep temporary files outside the project in $env:TEMP\zentao-<id>\ on Windows or ${TMPDIR:-/tmp}/zentao-<id>/ elsewhere.
- When the skill body is truncated by token-guard, follow the provided steps and do not re-read the full skill to recover omitted text.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "user": "Owner",
  "topic": "zentao_workflow",
  "source_extraction_id": "bfe6180222a2431d996e2c272e81f632",
  "version": 1,
  "memory_type": "preferences"
}
-->