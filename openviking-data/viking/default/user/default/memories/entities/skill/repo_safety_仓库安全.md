# repo_safety 仓库安全
repo-safety skill 定义了针对安全 worktrees、staging、submodule commits 以及 ZenTao writeback 时机的 DSH 规则。

## Worktrees 相关规则
- 基准目录是 `C:\Users\Administrator\.dsh\skills\repo-safety`；除 docs/agent 规则或用户明确要求外，将构成 commit 的代码变更放在独立的 worktree 中，而不是主工作区 branch 中。
- 从 `git worktree list` 开始，然后检查现有 `*-wt-*` 的 status；每个 task 创建一个新的 worktree，不要复用其他所有者的未提交目录。
- 如果用户要求在 main branch 上工作或不要触碰某个 worktree，请遵从，不要进入、merge 或删除它。
- 验证后，merge 回原始 branch 并运行 `git worktree remove`。
- 先 commit 和 push，然后执行 ZenTao writeback。

## Staging 与 Zero Fill 相关规则
- 在 commit `D:\repository\skills` 或 memory snapshots 之前，staged files 不得包含大量 NUL bytes。
- 按路径逐个 Stage，而不是使用 `git add -A`；回读文件开头以确认是正常文本，并在检查 diff 时 Stage 具体路径，确保不包含无关文件、截图和 credentials。
- 全零文件必须从副本恢复；不得将 placeholder content 呈现为 fix。

## Commit 顺序规则
- 先 commit，并在需要时 push 最深层的 submodule；在更新 parent gitlink 之前确认 remote 已包含该 commit，然后向外重复，直到最外层 repository。
- 绝不要 force-push、reset 或丢弃他人的变更；失败时保留已完成的结果并报告 blocker。
- 只有在所有相关 repositories 都已 committed，并且在要求时已与 remote 同步，才可以说 commit/push 已完成；如果只要求 commit，不要把未 push 称为失败，也不要声称已经 push。

<!-- MEMORY_FIELDS
{
  "category": "skill",
  "name": "repo_safety",
  "source_extraction_id": "d261c4c8e86440f898e51cf73e0efdf9",
  "version": 1,
  "memory_type": "entities"
}
-->