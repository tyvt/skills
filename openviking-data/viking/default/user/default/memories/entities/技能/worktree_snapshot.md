# worktree-snapshot 工作区快照技能
用于一次生成全部 worktree 的分支、脏文件数与 HEAD 快照，作为开工基线。

## 命令与输出
- 运行 `pwsh -File D:\repository\skills\worktree-snapshot\scripts\snapshot.ps1 -Repo <父仓或子模块根>`，不要自行拼 `git status`、`git worktree list`、`@{u}`、`head`、`tail`。
- 每行输出格式为 `<worktree> | <branch 或 DETACHED> | dirty=<n> | <HEAD 短哈希>`。

## 判读规则
- 只有显示分支名的那一行才是该分支的检出位置。
- 主检出为 `DETACHED` 时，改动落在分支所在 worktree，不要改主检出。
- 该输出是本轮开工快照；后续只查刚改过的路径，不重复跑全量 `git status`。

<!-- MEMORY_FIELDS
{
  "category": "技能",
  "name": "worktree_snapshot",
  "source_extraction_id": "caf71e933cf14baeab2038eb2f9d4e67",
  "version": 1,
  "memory_type": "entities"
}
-->