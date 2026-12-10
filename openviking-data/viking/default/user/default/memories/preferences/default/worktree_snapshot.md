
- 用 `pwsh -File D:\repository\skills\worktree-snapshot\scripts\snapshot.ps1 -Repo <parent_or_submodule_root>` 运行一次 worktree 快照；绝不手工拼装 `git status`、`git worktree list`、`@{u}`、`head` 或 `tail`。
- 将每一行读作 `<worktree> | <branch or DETACHED> | dirty=<n> | <short HEAD hash>`；只有显示分支名的那一行才标记该分支的检出位置。
- 当主检出为 DETACHED 时，把改动放到分支被检出的 worktree 中，而不是主检出里。
- 把这份输出当作回合开始时的快照；之后只检查刚修改过的路径，不要重跑完整的 `git status`。


<!-- MEMORY_FIELDS
{
  "user": "default",
  "topic": "worktree_snapshot",
  "source_extraction_id": "518a2355e642449980b05de28f9f78c2",
  "version": 2,
  "memory_type": "preferences"
}
-->