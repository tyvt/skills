- At the start of work, run the `worktree-snapshot` skill once to capture a worktree snapshot instead of manually constructing `git status`, `git worktree list`, `@{u}`, `head`, or `tail` commands.
- Run it with `pwsh -File D:\repository\skills\worktree-snapshot\scripts\snapshot.ps1 -Repo <parent_or_submodule_root>`; each output line is `<worktree> | <branch or DETACHED> | dirty=<n> | <HEAD short hash>`.
- Only the line showing a branch name marks that branch's checkout; when the main checkout is `DETACHED`, apply changes in the branch's worktree, not the main checkout.
- Treat the snapshot as the start-of-work baseline; afterwards check only the paths just changed and do not rerun the full `git status`.

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "worktree_snapshot",
  "source_extraction_id": "518a2355e642449980b05de28f9f78c2",
  "version": 2,
  "memory_type": "preferences"
}
-->