- Prefers running the worktree-snapshot PowerShell script at `D:\repository\skills\worktree-snapshot\scripts\snapshot.ps1` with `-Repo <parent repo or submodule root>`, resolving relative skill paths against `C:\Users\Administrator\.`, instead of manually constructing `git status`, `git worktree list`, `@{u}`, `head`, or `tail` output.
- Treats each snapshot line as `<worktree> | <branch or DETACHED> | dirty=<n> | <HEAD short hash>` and regards only a line showing a branch name as that branch's checkout.
- If the main checkout is `DETACHED`, changes belong in the branch worktree, not the main checkout.
- After the initial snapshot, checks only newly changed paths instead of rerunning full `git status`.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "user": "Lead",
  "topic": "worktree_snapshot_workflow",
  "source_extraction_id": "a261f5a1b1ea4bd58c73050bff8d7e0c",
  "version": 1,
  "memory_type": "preferences"
}
-->