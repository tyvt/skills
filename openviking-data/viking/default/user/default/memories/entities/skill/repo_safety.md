# repo_safety
The repo-safety skill defines DSH rules for safe worktrees, staging, submodule commits, and ZenTao writeback timing.

## Worktrees
- Base directory is `C:\Users\Administrator\.dsh\skills\repo-safety`; code changes that will form a commit go in an independent worktree, not the main workspace branch, except docs/agent rules or explicit user requests.
- Start with `git worktree list`, then inspect existing `*-wt-*` status; create a new worktree per task and do not reuse another owner's uncommitted directory.
- If the user says to work on the main branch or not to touch a worktree, obey that and do not enter, merge, or delete it.
- After verification, merge back to the original branch and run `git worktree remove`.
- Commit and push first, then write back to ZenTao.

## Staging And Zero Fill
- Before committing `D:\repository\skills` or memory snapshots, staged files must not contain many NUL bytes.
- Stage path-by-path rather than `git add -A`, read back the file start to confirm normal text, and stage concrete paths while checking the diff so unrelated files, screenshots, and credentials are not included.
- All-zero files must be restored from a copy; placeholder content must not be presented as a fix.

## Commit Order
- Commit and, when required, push the deepest submodule first; confirm the remote has the commit before updating the parent gitlink, and repeat outward to the outermost repository.
- Never force-push, reset, or discard others' changes; on failure preserve completed results and report the blocker.
- Say commit/push is complete only when all related repositories are committed and, where requested, synchronized with the remote; if only commit was requested, do not call unpushed a failure and do not claim it was pushed.


<!-- MEMORY_FIELDS
{
  "category": "skill",
  "name": "repo_safety",
  "source_extraction_id": "d261c4c8e86440f898e51cf73e0efdf9",
  "version": 1,
  "memory_type": "entities"
}
-->