- 会形成提交的代码改动放在独立 worktree，不直接改主工作区分支；文档、agent 规则或用户明确要求在主分支做时除外。
- 开工先运行 `git worktree list`，再查看已有 `*-wt-*` 的状态。
- 每个任务新建自己的 worktree，不复用别人未提交的目录。
- 用户说「在主分支做 / 别碰某个 worktree」时照做，不进入、不合并、不删除那个目录。
- 验证通过后合并回原分支，再运行 `git worktree remove`。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "user": "github.com-tyvt-fund",
  "topic": "Git worktree 工作流",
  "source_extraction_id": "32eef70ed78d4526a788a4dcfb694bd4",
  "version": 1,
  "memory_type": "preferences"
}
-->