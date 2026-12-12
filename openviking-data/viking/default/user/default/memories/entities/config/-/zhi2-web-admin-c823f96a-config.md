---
decision_id: -/zhi2-web-admin-c823f96a-config
source_repo: 园区公共收益/zhi2-web-admin
commit_sha: c823f96a323ed66904372b66f74a517566bb931f
created: 2026-09-10
dedup_key: config:1a5cc67561699ac4
memory_type: config
---

# refactor(finished.vue, process.vue): remove LAST_HANDLE_COLUMNS import and update table column definition



Eliminated the import of LAST_HANDLE_COLUMNS from both finished.vue and process.vue. Updated the table column definition to directly include the '发起时间' field, streamlining the code and improving clarity.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->