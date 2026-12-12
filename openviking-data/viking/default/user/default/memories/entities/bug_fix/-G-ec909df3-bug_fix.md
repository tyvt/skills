---
decision_id: -G-ec909df3-bug_fix
source_repo: 昆山G
commit_sha: ec909df3651877aefa9b1ced5c5f7c0a7ad77bd9
created: 2026-01-30
dedup_key: bug_fix:6cb1706ca854b0b1
memory_type: bug_fix
---

# fix: 移除USCI正则表达式的全局标志并添加BankForm验证规则



移除USCI正则表达式中的全局匹配标志/g以避免潜在问题
在BankForm组件中添加rules属性以支持表单验证

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->