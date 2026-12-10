# refactor(ScopeSelectDialog.vue): optimize list table row calculation and update query handling（记录）

---
decision_id: -/zhi2-web-admin-6837a944
source_repo: 园区公共收益/zhi2-web-admin
commit_sha: 6837a94483599463db5af93a835b6911ac91b6e3
created: 2026-09-10
dedup_key: 7de612e2e1edb9d6
---

# refactor(ScopeSelectDialog.vue): optimize list table row calculation and update query handling



Refactored the logic for calculating the number of table rows in ScopeSelectDialog.vue to ensure that updates only occur when necessary, improving performance. Additionally, modified the resetQuery method to call handleQuery instead of getTable, enhancing clarity in the query handling process.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->