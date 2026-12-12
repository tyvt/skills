---
decision_id: estate-manage/zhi2-maintenance-75ce8243-bug_fix
source_repo: estate-manage/zhi2-maintenance
commit_sha: 75ce82439fb40ed1d1b27c002ea465149a92beff
created: 2026-02-28
dedup_key: bug_fix:0fcbfb4b0fdcc3c1
memory_type: bug_fix
---

# fix(fundWithdraw): 修复资金提取申请中合同支付明细状态过滤问题



- 在查询比当前支付明细序号更大的记录时增加了状态有效性检查
- 确保只查询有效状态的合同支付明细记录
- 防止无效状态的支付明细影响最后序号判断逻辑

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->