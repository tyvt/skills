---
decision_id: estate-manage-85b0deb7-bug_fix
source_repo: estate-manage
commit_sha: 85b0deb7970838a0cea4eb0ee2147ad0a0f8ab38
created: 2026-03-06
dedup_key: bug_fix:c4a0337cd9355804
memory_type: bug_fix
---

# fix(redis): 修复维修资金分摊锁键名配置



- 修改 MAINTENANCE_ALLOCATION_COMPLEX 锁键名从 maintenance:allocation:complex 为 maintenance:complex
- 更新锁描述从"维修资金-分摊-小区维度锁"为"维修资金-小区维度锁"

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->