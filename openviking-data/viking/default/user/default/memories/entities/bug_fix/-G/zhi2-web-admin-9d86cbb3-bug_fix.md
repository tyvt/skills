---
decision_id: -G/zhi2-web-admin-9d86cbb3-bug_fix
source_repo: 无锡市区G/zhi2-web-admin
commit_sha: 9d86cbb33c897304b89a1d32d85535e371b72504
created: 2025-11-19
dedup_key: bug_fix:8c8df0ede50a0362
memory_type: bug_fix
---

# fix: 添加参数校验防止详情和编辑操作异常



在handleView和handleUpdate方法中添加参数校验，当row或primaryKey无效时显示错误信息并终止操作，避免潜在的错误

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->