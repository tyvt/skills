---
decision_id: -/zhi2-maintenance-32a983ab-bug_fix
source_repo: 苏住房后端/zhi2-maintenance
commit_sha: 32a983ab7eb388271f58102c9bf9bececa349de0
created: 2026-02-10
dedup_key: bug_fix:d89f63405909fd5d
memory_type: bug_fix
---

# feat(fundWithdraw): 添加资金支用申请撤销和生成通知书功能



- 在FundWithdrawApplyController中新增revokeNotice和generateNotice接口
- 在FundWithdrawApplyService中定义revokeNotice、generateNotice和revokeICP方法
- 实现支用申请撤销备案逻辑，包括状态检查和数据更新
- 实现生成通知书功能，包含通知编号生成和有效期设置
- 实现撤销备案操作，重置相关字段并更新审批状态
- 修复撤销备案状态判断逻辑，确保只有未结算状态可撤销
- 添加FundWithdrawApplyDto数据传输对象用于接口参数传递

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->