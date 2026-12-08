- 在父仓或子模块根运行一次 `pwsh -File D:\repository\skills\worktree-snapshot\scripts\snapshot.ps1 -Repo <父仓或子模块根>`，不自行拼接 `git status`、`git worktree list`、`@{u}`、`head` 或 `tail`。
- 快照每行格式为 `<worktree> | <branch 或 DETACHED> | dirty=<n> | <HEAD 短哈希>`；只有显示分支名的行才是该分支的检出位置。
- 主检出为 `DETACHED` 时，改动落在分支所在的 worktree，不改主检出；该快照作为本轮开工快照，后续只查刚改过的路径，不重复跑全量 `git status`。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "user": "github.com-tyvt-fund",
  "topic": "Git 工作树快照流程",
  "source_extraction_id": "c6f6c560245e4bceb1bde1e5f8927702",
  "version": 1,
  "memory_type": "preferences"
}
-->