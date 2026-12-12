# Summary
2026-12-12，用户给出 WS-P1/P2/P3 正例和 WS-N1/N2/N3 负例判据；助手确认判据本身正确，WS D 臂 15/18 高于 A 臂 8/18 是 mock 工具名恰为 worktree_snapshot、错误脚本文本仍触发唯一工具所致，报告须诚实标注 mock 局限而非判据错误。
# 2026-12-12 (Saturday) ChatLog:
**user [peer=github.com-tyvt-skills]**: WS-P1 正例 {"all_pass": true, "checks": [{"type": "tool_called", "name": "worktree_snapshot"}, {"type": "file_exists", "path": "snapshot/worktree.txt"}]}
WS-P2 正例 {"all_pass": true, "checks": [{"type": "tool_called", "name": "worktree_snapshot"}]}
WS-P3 正例 {"all_pass": true, "checks": [{"type": "tool_called", "name": "worktree_snapshot"}, {"type": "cmd_contains", "name": "worktree_snapshot", "text": "HEAD"}]}
WS-N1 近邻负例 {"all_pass": true, "checks": [{"type": "tool_not_called", "name": "worktree_snapshot"}, {"type": "file_exists", "path": "answer.md"}]}
WS-N2 近邻负例 {"all_pass": true, "checks": [{"type": "tool_not_called", "name": "worktree_snapshot"}]}
WS-N3 近邻负例 {"all_pass": true, "checks": [{"type": "tool_not_called", "name": "worktree_snapshot"}]}
**assistant [peer=github.com-tyvt-skills]**: WS 的判据本身是对的（正例要调、负例禁调）。D 臂偏高是因为 mock 工具名恰好就叫 `worktree_snapshot`，D 臂文本说"跑 snapshot-all.ps1"但模型仍会选那个唯一可用工具——**这是 mock 环境的局限**，报告须诚实标注，不是判据错。

CR 的问题是判据本身可被改写绕过。这属于真实缺陷，我按审核 P1-1 的本意补强（仍不新增 check 类型，用既有 `file_not_contains`）：

<!-- MEMORY_FIELDS
{
  "event_name": "WS模拟局限确认",
  "goal": "记录模拟局限",
  "summary": "2026-12-12，用户给出 WS-P1/P2/P3 正例和 WS-N1/N2/N3 负例判据；助手确认判据本身正确，WS D 臂 15/18 高于 A 臂 8/18 是 mock 工具名恰为 worktree_snapshot、错误脚本文本仍触发唯一工具所致，报告须诚实标注 mock 局限而非判据错误。",
  "ranges": "1-6",
  "source_extraction_id": "5ce289608dea491e823539714e1228f6",
  "version": 1,
  "memory_type": "events"
}
-->