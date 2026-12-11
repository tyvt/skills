# 摘要
- Before the first file change in any project or cwd, the orchestrator-gate requires a plan to be emitted first; encoding/style changes especially must produce a plan before landing on disk.
- Use `todo_write` to list the planned files/steps with in_progress/pending statuses before retrying an edit; without it the write is rejected.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "plan_before_write",
  "source_extraction_id": "ba767b80ae6c4d2c80c0862718d13f7b",
  "version": 1,
  "memory_type": "preferences"
}
-->