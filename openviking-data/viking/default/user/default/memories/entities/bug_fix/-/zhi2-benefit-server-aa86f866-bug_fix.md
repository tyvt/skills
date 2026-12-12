---
decision_id: -/zhi2-benefit-server-aa86f866-bug_fix
source_repo: 苏住房后端/zhi2-benefit-server
commit_sha: aa86f866b0ed36d28e4aae4bb4b3c06460357ad3
created: 2025-12-24
dedup_key: bug_fix:0da8ee15c48d9031
memory_type: bug_fix
---

# fix(database): 为回单申请表的分类字段添加默认值



- 为 RECEIPT_APPLY_CATEGORY 字段添加 NUMBER DEFAULT 0 默认值
- 解决字段未设置默认值可能导致的数据异常问题

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->