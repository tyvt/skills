
- 工作开始时运行一次 `worktree-snapshot` skill 捕获 worktree 快照，而不要手动拼装 `git status`、`git worktree list`、`@{u}`、`head` 或 `tail` 命令。
- 用 `pwsh -File D:\repository\skills\worktree-snapshot\scripts\snapshot.ps1 -Repo <parent_or_submodule_root>` 运行；每行输出为 `<worktree> | <branch or DETACHED> | dirty=<n> | <HEAD short hash>`。
- 只有显示分支名的那一行才标记该分支的检出；当主检出为 `DETACHED` 时，应在该分支的 worktree 中改动，而不是在主检出中。
- 把快照当作工作开始时的基线；之后只检查刚改动的路径，不要重跑完整的 `git status`。


<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "worktree_snapshot",
  "source_extraction_id": "518a2355e642449980b05de28f9f78c2",
  "version": 2,
  "memory_type": "preferences"
}
-->