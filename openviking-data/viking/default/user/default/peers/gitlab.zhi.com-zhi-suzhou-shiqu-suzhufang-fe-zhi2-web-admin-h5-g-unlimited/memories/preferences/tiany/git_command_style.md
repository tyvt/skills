- Does not manually assemble @{u}, head, tail, git status, git worktree list, or raw git rev-list --left-right --count columns (audit P3-14 misread reversed columns).
- Uses wrapper scripts instead: git-ab.mjs for ahead/behind and snapshot.ps1 (worktree-snapshot) for worktree state.
- Adds -q to git pull --rebase and git push; when a summary is needed, shows only the stdout tail while keeping stderr and exit code intact, logging long output to .task-state/git-<op>.log (P0-5, 2026-11-13).
- Limits parent-repo status queries to the specific submodule path (git -C <parent> status --short <submodule>), never a bare git status --short.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "user": "tiany",
  "topic": "git_command_style",
  "source_extraction_id": "06b693a6f1db439290a7acc088d0b015",
  "version": 1,
  "memory_type": "preferences"
}
-->