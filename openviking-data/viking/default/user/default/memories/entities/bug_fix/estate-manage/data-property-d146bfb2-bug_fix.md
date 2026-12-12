---
decision_id: estate-manage/data-property-d146bfb2-bug_fix
source_repo: estate-manage/data-property
commit_sha: d146bfb20f35a744393834f395e14065a88bf5b1
created: 2026-03-04
dedup_key: bug_fix:38f5482a5e58188b
memory_type: bug_fix
---

# fix(fundWithdraw): 修复资金提取申请的状态验证逻辑



- 修改了支付类型验证的条件判断结构
- 统一了除进度款外其他费用申请的状态检查规则
- 为未知支付类型添加了通用的错误提示
- 确保所有费用类型都在正确的项目状态下进行验证

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->