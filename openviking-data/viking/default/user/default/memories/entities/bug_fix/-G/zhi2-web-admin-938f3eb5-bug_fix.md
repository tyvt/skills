---
decision_id: -G/zhi2-web-admin-938f3eb5-bug_fix
source_repo: 惠山二期G/zhi2-web-admin
commit_sha: 938f3eb52b2721cd9b582bd9b3d60bfdaed29289
created: 2025-12-03
dedup_key: bug_fix:84a7fc65d78d6561
memory_type: bug_fix
---

# fix(committeeTable): 修复路由跳转时使用错误的业务类型字段



使用 row.businessType 替代 row.committeeType 来获取正确的业务路径，确保路由跳转时能正确匹配业务类型

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->