- Prefers checking git worktree state by running the worktree-snapshot skill script once, rather than manually constructing `git status`, `git worktree list`, `@{u}`, `head`, or `tail` commands.
- After the initial worktree snapshot, prefers to only recheck paths that were just modified instead of rerunning full git status.
- When the main checkout is DETACHED, applies changes in the branch's worktree rather than the main checkout.

<!-- MEMORY_FIELDS
{
  "user": "deepseek-harness-default-workspace",
  "topic": "git_workflow",
  "source_extraction_id": "7c885fe4b6e748ba82c0d69aa5a1cc15",
  "version": 1,
  "memory_type": "preferences"
}
-->