- Run worktree-snapshot once at the start of a session instead of hand-assembling `git status`, `git worktree list`, `@{u}`, `head`, or `tail` commands.
- Treat its output as the session start snapshot; after that, only recheck the paths changed in the current session.
- Use the row with a branch name to identify that branch's checkout; when the main checkout is DETACHED, modify the branch's worktree.

<!-- MEMORY_FIELDS
{
  "user": "Default User",
  "topic": "worktree_snapshot_workflow",
  "source_extraction_id": "33c39ad2b33941bfbc8ec7055f27a9b4",
  "version": 1,
  "memory_type": "preferences"
}
-->