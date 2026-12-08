# worktree snapshot
A DSH skill for capturing a repository worktree state without manually assembling git commands.

## Invocation
- Run `pwsh -File D:\repository\skills\worktree-snapshot\scripts\snapshot.ps1 -Repo <parent_repo_or_submodule_root>`.
- Do not manually compose `git status`, `git worktree list`, `@{u}`, `head`, or `tail`.

## Interpretation
- Each output line is `<worktree> | <branch or DETACHED> | dirty=<n> | <HEAD short hash>`.
- The line with a branch name identifies that branch's checkout location.
- If the main checkout is `DETACHED`, make changes in the worktree where the branch is checked out.
- Treat the output as the start-of-round snapshot; later checks should cover only changed paths.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "software_tool",
  "name": "worktree_snapshot",
  "source_extraction_id": "27f6f35e0acb47dfa160a69ed05fb86d",
  "version": 1,
  "memory_type": "entities"
}
-->