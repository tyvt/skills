---
decision_id: -/data-property-708e23f3-bug_fix
source_repo: 苏住房后端/data-property
commit_sha: 708e23f3d5258438bfd5caab7c5260f81311d795
created: 2026-02-25
dedup_key: bug_fix:ae310d1c9e3d1ae7
memory_type: bug_fix
---

# fix(allocation): 修复费用构成查询中的空值过滤问题



- 添加 StringUtils 导入用于空值判断
- 在预算阶段查询中添加合同编号非空条件
- 在决算阶段查询中添加合同编号非空条件
- 防止因空字符串导致的查询异常

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->