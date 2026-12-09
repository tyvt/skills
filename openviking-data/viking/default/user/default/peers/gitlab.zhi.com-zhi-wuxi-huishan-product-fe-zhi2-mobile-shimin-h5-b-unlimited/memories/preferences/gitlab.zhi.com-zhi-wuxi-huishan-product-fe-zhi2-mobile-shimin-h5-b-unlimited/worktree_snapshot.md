- At the start of work, runs the `worktree-snapshot` skill once instead of manually constructing `git status`, `git worktree list`, `@{u}`, `head`, or `tail` commands.
- Uses `pwsh -File D:\repository\skills\worktree-snapshot\scripts\snapshot.ps1 -Repo <parent_or_submodule_root>` and reads each line as `<worktree> | <branch or DETACHED> | dirty=<n> | <HEAD short hash>`.
- Applies changes in the branch's worktree when the main checkout is `DETACHED`, not in the main checkout.
- Treats the snapshot as the start-of-work baseline and checks only just-modified paths afterward instead of rerunning full `git status`.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "user": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "topic": "worktree_snapshot",
  "source_extraction_id": "518a2355e642449980b05de28f9f78c2",
  "version": 1,
  "memory_type": "preferences"
}
-->