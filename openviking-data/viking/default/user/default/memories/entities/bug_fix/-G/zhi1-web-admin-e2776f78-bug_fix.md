---
decision_id: -G/zhi1-web-admin-e2776f78-bug_fix
source_repo: 太仓G/zhi1-web-admin
commit_sha: e2776f789a2ccc09226de3de26b213b1c1857908
created: 2026-08-13
dedup_key: bug_fix:0e5d5f49917a14f1
memory_type: bug_fix
---

# fix(repairFunds): 移除表格列绑定的getKey调用



移除了冗余的getKey方法调用，直接使用静态prop绑定，修复表格列数据无法正确匹配的问题

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->