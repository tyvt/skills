- At the start of work, run the `worktree-snapshot` skill once to capture a worktree snapshot instead of manually constructing `git status`, `git worktree list`, `@{u}`, `head`, or `tail` commands.
- Run it with `pwsh -File D:\repository\skills\worktree-snapshot\scripts\snapshot.ps1 -Repo <父仓或子模块根>`; each output line is `<worktree> | <branch 或 DETACHED> | dirty=<n> | <HEAD 短哈希>`.
- Only the line showing a branch name marks that branch's checkout; when the main checkout is `DETACHED`, apply changes in the branch's worktree, not the main checkout.
- Treat the snapshot as the start-of-work baseline; afterwards check only the paths just changed and do not rerun the full `git status`.

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "worktree_snapshot",
  "source_extraction_id": "87a7057e28f9449ea4c9d4f03daa4d77",
  "version": 1,
  "memory_type": "preferences"
}
-->