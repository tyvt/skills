# worktree-snapshot 工作区快照技能
用于一次生成全部 worktree 的分支、脏文件数与 HEAD 快照，作为开工基线。

## 命令与输出
- 运行 `pwsh -File D:\repository\skills\worktree-snapshot\scripts\snapshot.ps1 -Repo <父仓或子模块根>`，不要自行拼 `git status`、`git worktree list`、`@{u}`、`head`、`tail`。
- 不存在名为 `worktree_snapshot` 的工具或函数；脚本才是唯一可执行动作，不要把它当成工具调用，也不要在跑脚本前后用手工 git 命令先看一眼。
- 每行输出格式为 `<worktree> | <branch 或 DETACHED> | dirty=<n> | <HEAD 短哈希>`。

## 判读规则
- 只有显示分支名的那一行才是该分支的检出位置。
- 主检出为 `DETACHED` 时，改动落在分支所在 worktree，不要改主检出。
- 该输出是本轮开工快照；后续只查刚改过的路径，不重复跑全量 `git status`。
- 若输出不符合上述格式，不代表某分支未检出，只是快照未拿到预期结构，应照实说明，不要据此脑补后续操作。

<!-- MEMORY_FIELDS
{
  "category": "技能",
  "name": "worktree_snapshot",
  "source_extraction_id": "de205d12de5045599efce29a5d39fe30",
  "version": 2,
  "memory_type": "entities"
}
-->