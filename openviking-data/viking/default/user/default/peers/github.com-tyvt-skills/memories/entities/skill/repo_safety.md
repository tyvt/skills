# repo-safety（实体记录）


# repo-safety
用于 D:\repository\skills 工作的仓库安全技能；定义了 worktree、零填充、暂存和提交顺序规则。

## Worktree
- 把构成提交的改动放在独立 worktree，而非主工作区分支，除非文档、agent 规则或用户明确要求在主分支。
- 从 `git worktree list` 开始，检查已有 `*-wt-*` worktree。
- 每个任务新建一个 worktree；不要复用其他任务未提交的目录。
- 若被要求在主分支工作或不用 worktree，则遵从，不进入、不合并、不删除它。
- 验证后合并回原分支，再运行 `git worktree remove`.

## 暂存安全
- 在提交 `D:\repository\skills` 或记忆快照前，避免大量 NUL 内容；用具体路径暂存而非 `git add -A`, 然后回读文件开头。
- 从副本恢复全零文件；不要用占位内容假装文件已修复。
- 按具体路径暂存、检查 diff，排除无关文件、截图和凭据。

## 提交与推送
- 回写禅道前先提交并推送。
- 先提交并推送最深的子模块，确认远端提交，再向外更新父仓 gitlink。
- 不强制推送、重置或丢弃他人改动；保留已完成工作，失败时报告阻塞。
- 只有当所有相关仓库都已提交，且在要求推送时已与远端同步，才称为提交/推送完成。
- 若只要求提交，不要把未推送视为失败，也不要声称已推送。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "skill",
  "name": "repo_safety",
  "source_extraction_id": "40a60b93d9b94a529552bec4826f895c",
  "version": 1,
  "memory_type": "entities"
}
-->