
- 倾向于通过运行一次 worktree-snapshot skill 脚本来检查 git worktree 状态，而不是手动构造 `git status`、`git worktree list`、`@{u}`、`head` 或 `tail` 命令。
- 在初次 worktree 快照之后，倾向于只复查刚修改过的路径，而不是重跑完整的 git status。
- 当主检出处于 DETACHED 状态时，在分支的 worktree 中应用改动，而不是在主检出中操作。


<!-- MEMORY_FIELDS
{
  "user": "deepseek-harness-default-workspace",
  "topic": "git_workflow",
  "source_extraction_id": "7c885fe4b6e748ba82c0d69aa5a1cc15",
  "version": 1,
  "memory_type": "preferences"
}
-->