---
decision_id: estate-manage/zhi2-maintenance-ed14451c-bug_fix
source_repo: estate-manage/zhi2-maintenance
commit_sha: ed14451ca3b1ee64143e7d5baf8c46c4ba478aaf
created: 2026-03-02
dedup_key: bug_fix:281e72d5f49e5744
memory_type: bug_fix
---

# fix(fundWithdraw): 移除支取清册利息金额校验



- 注释掉利息合计金额比较逻辑
- 保留专户和自筹金额校验功能
- 添加注释说明利息金额由支取清册回写给申请无需比较

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->