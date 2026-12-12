---
decision_id: -G/zhi2-web-admin-6766fbf9-config
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 6766fbf9d51bfb890410147d9e30970525951cd6
created: 2026-08-21
dedup_key: config:d0966515c402ccdb
memory_type: config
---

# fix(advancedQuery): handle operator assignment and improve field configuration logic



- Updated createFieldConfig to retain existing operator when dictionary is not loaded.
- Modified operator assignment in createFieldConfig to fallback to condition.operator if available.
- Enhanced search.vue by removing showSummary and adding bottomSummaryItems for better summary display in the assessment table.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->