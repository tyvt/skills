（事件记忆。）

- After a localization rescan flags residual untranslated memories, inspect them with a narrow query that lists each candidate's title/body foreign-language flags rather than relying on truncated scan output.
- Cross-check flagged candidates against the pipeline todo and status files (clean_english_todo.json, titles_todo.json, trans_status.jsonl) before any writeback, so items already translated or queued are not reprocessed and only genuinely outstanding candidates enter the next translation batch.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "localization_rescan_check",
  "source_extraction_id": "ca9cf4e107294df589e52e154dbe59e2",
  "version": 1,
  "memory_type": "preferences"
}
-->