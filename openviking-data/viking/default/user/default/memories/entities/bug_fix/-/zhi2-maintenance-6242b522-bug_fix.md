---
decision_id: -/zhi2-maintenance-6242b522-bug_fix
source_repo: 苏住房后端/zhi2-maintenance
commit_sha: 6242b5229e1d2cc0cce7b6043435119936e9d832
created: 2026-02-10
dedup_key: bug_fix:ff4515374698d61a
memory_type: bug_fix
---

# fix(fundWithdraw): 修正资金提取申请状态字段映射错误



- 将撤回通知时间设置为正确的时间字段
- 修正支付状态和通知状态字段的赋值逻辑
- 调整资金提取状态字段的设置顺序和取值
- 统一业务状态和审批状态的设置规则

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->