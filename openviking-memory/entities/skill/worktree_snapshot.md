# Worktree Snapshot
DSH skill for taking a one-time snapshot of Git worktrees before starting repository work.

## Setup
- Base directory: `C:\Users\Administrator\.dsh\skills\worktree-snapshot`; resolve relative paths against it and load referenced resources only as needed.
- Run `pwsh -File D:\repository\skills\worktree-snapshot\scripts\snapshot.ps1 -Repo <parent_or_submodule_root>` once; do not assemble `git status`, `git worktree list`, `@{u}`, `head`, or `tail` manually.
- Each line has the form `<worktree> | <branch or DETACHED> | dirty=<n> | <HEAD short hash>`.

## Interpretation
- The line that shows a branch name is the checkout location for that branch.
- If the main checkout is `DETACHED`, place changes in the branch worktree, not the main checkout.
- Treat the output as the current round's start snapshot; later only inspect paths just changed, and do not rerun the full `git status`.


<!-- MEMORY_FIELDS
{
  "category": "skill",
  "name": "worktree_snapshot",
  "source_extraction_id": "88f5fe14d48d4261aedbdc26cbddfb4f",
  "version": 1,
  "memory_type": "entities"
}
-->