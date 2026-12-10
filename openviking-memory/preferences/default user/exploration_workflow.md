（技术记忆摘要。）

- Before searching for files, dispatch a dsh-explore read-only subagent under P0-2; unknown root directories, cross-module searches, and batches of three or more items must be dispatched first.
- After dispatching the subagent, the main controller receives conclusions of at most 30 lines and uses offset/limit local reads as needed; exact read or pwsh direct probes specified by the user are exempt.
- If a subagent has already been dispatched, ignore the P0-2 reminder.

<!-- MEMORY_FIELDS
{
  "user": "Default user",
  "topic": "exploration_workflow",
  "source_extraction_id": "42e1814582e74a54ae10bac5d841d934",
  "version": 1,
  "memory_type": "preferences"
}
-->