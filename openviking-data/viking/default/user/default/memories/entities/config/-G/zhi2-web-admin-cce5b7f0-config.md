---
decision_id: -G/zhi2-web-admin-cce5b7f0-config
source_repo: 苏住房G/zhi2-web-admin
commit_sha: cce5b7f07a795b5f01126217257dbc6720cb91e5
created: 2026-07-30
dedup_key: config:b7c13b3cdc2eedf1
memory_type: config
---

# feat(feeStandardStats): implement fee standard statistics feature



- Introduced new components for fee standard statistics, including `StatsTableSection`, `FeeStageDialog`, and `ComplexDetailDialog`.
- Added utility functions for managing fee stages and building statistics table data.
- Created constants for configuration settings related to fee standards.
- Enhanced the `index.vue` to integrate the new statistics feature, allowing users to query and view fee data by property type and build year.
- Implemented pagination and search functionality within the detail dialog for improved user experience.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->