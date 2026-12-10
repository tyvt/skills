---
audit_status: valid
last_checked: 2026-11-29T03:50:15+08:00
verdict_note: git工作流经验记忆，bug-6363分支/rebase描述自洽，与repo-safety规则一致，无矛盾证据。
---
# Submodule 修复 Rebase 以实现 Fast-Forward
当 submodule fix branch 落后于 origin/develop/v3.0.0 时，将其 Rebase 到 origin/develop/v3.0.0，使 push 变成 fast-forward，而不是因 non-fast-forward 被拒绝。

## 使用时机
- 本地 develop/v3.0.0（或对应的 submodule）已过时；origin 因本地从未 pull 的 merge 而前进，因此 fix branch 不是 origin 的 ancestor。
- 本地 develop/v3.0.0 已在 main worktree 中 checked out/locked；通过 fast-forward refspec pushes（不使用 force）merge back，以避免干扰并行的 WIP。
- 不得 force-push 到 shared branch。

## 步骤
- 如果 submodule 已具备 fast-forward-ready 条件，先 push submodule；parent rebase 不会改变 submodule SHA。
- 将 fix branch Rebase 到 origin/develop/v3.0.0；单个 gitlink commit 可干净地 replay，submodule SHA 保持不变。
- 如果 remote 在工作过程中再次前进，将 submodule Rebase 到新的 origin tip（gitlink 变更会变成一个简单的 ff），将 parent gitlink 指向 Rebase 后的 submodule commit，然后将 parent Rebase 到新的 origin tip。
- 即使 develop/v3.0.0 merges 被拒绝，fix branches 仍可 push 到 origin。

## bug-6363 示例（2026-11-09）
- submodule fix `4409af208` 基于 `6009ddf16`；parent fix 从本地 `develop/v3.0.0` 的 `045d91a` 分出，但 origin 在 `2892034` 更靠前（包含从未 pull 的 `fix/contract-version-dialog-public-component` merge）。
- 随后 remote 前进：parent origin 为 `956cdca`，submodule origin 为 `c958bba49`；基于过时本地 tips 的 pushes 被拒绝，parent rebase 遇到 submodule pointer conflict。
- fix branches `fix/bug-6363-attachment-lost`（submodule）和 `fix/bug-6363-attachment-lost-parent` 已在 origin 上创建；只有 `develop/v3.0.0` 的 merges 被拒绝。
- 恢复已执行并成功：submodule Rebase 到 `c958bba49` → `2001247828766ff771bc6eb561adafcbb9ebbc9c`；parent gitlink 指向该 commit，parent Rebase 到 `956cdca` → `99f511e`。两个 `develop/v3.0.0` branches 均通过干净的 fast-forward 完成 push（submodule `200124782`，parent `99f511e`）。

<!-- MEMORY_FIELDS
{
  "category": "git_workflow",
  "name": "submodule_rebase_ff",
  "source_extraction_id": "571012528e1e4a56951f61a3cd4feb95",
  "version": 2,
  "memory_type": "entities"
}
-->