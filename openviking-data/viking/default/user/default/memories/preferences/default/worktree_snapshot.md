- Run the worktree snapshot once with `pwsh -File D:\repository\skills\worktree-snapshot\scripts\snapshot.ps1 -Repo <父仓或子模块根>`; never manually assemble `git status`, `git worktree list`, `@{u}`, `head`, or `tail`.
- Read each output line as `<worktree> | <branch or DETACHED> | dirty=<n> | <short HEAD hash>`; only the line showing a branch name marks that branch's checkout location.
- When the main checkout is DETACHED, place changes in the worktree where the branch is checked out, not in the main checkout.
- Treat this output as the start-of-round snapshot; afterward check only just-modified paths and do not re-run full `git status`.

<!-- MEMORY_FIELDS
{
  "user": "default",
  "topic": "worktree_snapshot",
  "source_extraction_id": "6894188158814cdaaed801e213902511",
  "version": 1,
  "memory_type": "preferences"
}
-->