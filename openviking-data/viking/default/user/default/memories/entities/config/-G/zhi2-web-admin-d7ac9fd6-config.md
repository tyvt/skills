---
decision_id: -G/zhi2-web-admin-d7ac9fd6-config
source_repo: 苏住房G/zhi2-web-admin
commit_sha: d7ac9fd6ecf51d5c8a5945a69e0270470e0ce5b2
created: 2026-07-27
dedup_key: config:b10a18bd4f6dee46
memory_type: config
---

# feat(advancedQuery): implement advanced query component with complex field configuration



- Added a new `ZsAdvancedQuery` component to facilitate advanced filtering options.
- Introduced `complexFieldConfig.js` to define value types, relations, operators, and field metadata for the query.
- Integrated the advanced query component into the public query view, allowing users to dynamically build and manage query conditions.
- Updated related components and views to support the new advanced query functionality.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->