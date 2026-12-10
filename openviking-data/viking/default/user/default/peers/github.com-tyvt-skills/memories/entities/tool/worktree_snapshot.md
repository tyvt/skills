# 摘要
# worktree-snapshot
Skill used to record an initial snapshot of worktrees before changes in repositories or submodules.

## Location
- Skill base: `C:\Users\Administrator\.dsh\skills\worktree-snapshot`.
- Snapshot script: `D:\repository\skills\worktree-snapshot\scripts\snapshot.ps1`, run with `pwsh -File ... -Repo <repo>`.

## Function
- Each output line shows `<worktree> | <branch or DETACHED> | dirty=<n> | <short HEAD>`.
- The line with a branch name indicates where that branch is checked out; if the main checkout is `DETACHED`, changes must be made in the branch worktree.
- The output serves as a start-of-round snapshot; after that, only changed paths should be checked.

## Restrictions
- Do not manually assemble `git status`, `git worktree list`, `@{u}`, `head`, or `tail`.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "tool",
  "name": "worktree_snapshot",
  "source_extraction_ids": [
    "0919dc556f97492bbf344762e78a789b",
    "30b348a5fcaf4f46a06ad794dc0e3933"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->