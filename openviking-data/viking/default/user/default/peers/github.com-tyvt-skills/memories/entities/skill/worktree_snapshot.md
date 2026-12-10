# worktree-snapshot（实体记录）


# worktree-snapshot
worktree-snapshot skill 一次性捕获仓库的 worktree 状态，避免手动重建 git status。

## 命令
- 运行 `pwsh -File D:\repository\skills\worktree-snapshot\scripts\snapshot.ps1 -Repo <parent repo or submodule root>`。
- 每行输出为 `<worktree> | <branch or DETACHED> | dirty=<n> | <HEAD short hash>`。
- 显示分支名的那一行就是该分支的检出位置。

## 解读
- 如果主检出为 `DETACHED`，改动应放在分支 worktree 中，而不是主检出。
- 把输出当作当前会话的开始快照。
- 后续检查只针对改动的路径，不要重跑完整的 `git status`。

<!-- MEMORY_FIELDS
{
  "category": "skill",
  "name": "worktree_snapshot",
  "source_extraction_id": "32acfde10f4e4158a02727513d967dac",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->