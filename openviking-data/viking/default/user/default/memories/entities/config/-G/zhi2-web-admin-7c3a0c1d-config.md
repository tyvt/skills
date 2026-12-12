---
decision_id: -G/zhi2-web-admin-7c3a0c1d-config
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 7c3a0c1d37dcd1a3128e1d56571fbdbb267891d5
created: 2026-08-21
dedup_key: config:80acb0f4be13859f
memory_type: config
---

# feat(advancedQuery): introduce advanced query core and company refer field configuration



- Added `advancedQueryCore.js` to define value types, relations, and operators for advanced querying.
- Implemented `companyReferFieldConfig.js` to establish field metadata and default fields for company reference queries.
- Enhanced `complexFieldConfig.js` to utilize shared constants and functions from `advancedQueryCore`.
- Updated `zs-advanced-query.vue` to support new field configurations and improve condition handling.
- Refactored property management detail and public query components to integrate advanced query functionalities.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->