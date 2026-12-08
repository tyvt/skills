- Uses the `worktree-snapshot` skill instead of hand-building `git status`, `git worktree list`, `@{u}`, `head`, or `tail` commands.
- Resolves relative paths mentioned by `worktree-snapshot` against base directory `C:\Users\Administrator\.`, including `dsh\skills\worktree-snapshot`.
- Loads referenced resources only as needed.
- Runs `pwsh -File D:\repository\skills\worktree-snapshot\scripts\snapshot.ps1 -Repo <parent repo or submodule root>` once for the start-of-round snapshot.
- Reads each line as `<worktree> | <branch or DETACHED> | dirty=<n> | <HEAD short hash>`.
- Treats the line with a branch name as that branch's checkout location.
- When the main checkout is `DETACHED`, makes changes in the branch's worktree, not the main checkout.
- After the snapshot, checks only paths just changed and does not rerun full `git status`.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "user": "github.com-tyvt-fund",
  "topic": "worktree_snapshot_workflow",
  "source_extraction_id": "5ec873f59d334178891caff95eee46a3",
  "version": 1,
  "memory_type": "preferences"
}
-->