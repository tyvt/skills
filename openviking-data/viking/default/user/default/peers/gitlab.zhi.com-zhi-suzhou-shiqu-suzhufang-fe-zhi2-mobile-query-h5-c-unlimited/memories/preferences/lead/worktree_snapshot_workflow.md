
- 倾向于运行 worktree-snapshot PowerShell 脚本 `D:\repository\skills\worktree-snapshot\scripts\snapshot.ps1`，带 `-Repo <parent repo or submodule root>`，相对 skill 路径按 `C:\Users\Administrator\.` 解析，而不是手工构造 `git status`、`git worktree list`、`@{u}`、`head` 或 `tail` 输出。
- 把每一行快照读作 `<worktree> | <branch or DETACHED> | dirty=<n> | <HEAD short hash>`，只有显示分支名的那一行才算该分支的检出。
- 若主检出为 `DETACHED`，改动属于分支 worktree，而不是主检出。
- 初始快照之后，只检查新变更的路径，而不是重跑完整的 `git status`。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "user": "Lead",
  "topic": "worktree_snapshot_workflow",
  "source_extraction_id": "a261f5a1b1ea4bd58c73050bff8d7e0c",
  "version": 1,
  "memory_type": "preferences"
}
-->