
- 使用 `worktree-snapshot` skill，而不是手工拼装 `git status`、`git worktree list`、`@{u}`、`head` 或 `tail` 命令。
- 把 `worktree-snapshot` 提到的相对路径按基目录 `C:\Users\Administrator\.` 解析，包括 `dsh\skills\worktree-snapshot`。
- 只在需要时加载所引用的资源。
- 运行一次 `pwsh -File D:\repository\skills\worktree-snapshot\scripts\snapshot.ps1 -Repo <parent repo or submodule root>` 作为本轮开始快照。
- 每行读作 `<worktree> | <branch or DETACHED> | dirty=<n> | <HEAD short hash>`。
- 把显示分支名的那一行当作该分支的检出位置。
- 当主检出为 `DETACHED` 时，在分支的 worktree 中改动，而不是在主检出中。
- 快照之后只检查刚改动的路径，不重跑完整的 `git status`。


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