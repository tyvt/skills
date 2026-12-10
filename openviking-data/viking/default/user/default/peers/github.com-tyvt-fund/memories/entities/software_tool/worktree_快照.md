# worktree 快照
一个 DSH skill，用于捕获仓库 worktree 状态，而无需手动拼装 git 命令。

## 调用
- 运行 `pwsh -File D:\repository\skills\worktree-snapshot\scripts\snapshot.ps1 -Repo <parent_repo_or_submodule_root>`。
- 不要手动拼装 `git status`、`git worktree list`、`@{u}`、`head` 或 `tail`。

## 解释
- 每行输出格式为 `<worktree> | <branch or DETACHED> | dirty=<n> | <HEAD short hash>`。
- 带有分支名称的行标识该分支的检出位置。
- 如果主检出为 `DETACHED`，请在该分支已检出的 worktree 中进行修改。
- 将该输出视为本轮开始时的快照；后续检查应只覆盖发生变更的路径。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "software_tool",
  "name": "worktree_snapshot",
  "source_extraction_id": "27f6f35e0acb47dfa160a69ed05fb86d",
  "version": 1,
  "memory_type": "entities"
}
-->