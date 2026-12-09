- Before landing any code or style file changes, first call `todo_write` to list the files/steps for the round (mark multi-step work in_progress/pending), then retry the edit; the orchestrator-gate blocks writes until a plan exists.
- This plan-before-write rule applies globally across all projects and any cwd on the first change of a session.

<!-- MEMORY_FIELDS
{
  "user": "Default User",
  "topic": "change_planning",
  "source_extraction_id": "8748e787ea19484fbaddd29a64e032ec",
  "version": 1,
  "memory_type": "preferences"
}
-->