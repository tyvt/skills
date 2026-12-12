---
decision_id: -G/zhi2-web-admin-b6e4e06e-config
source_repo: 苏住房G/zhi2-web-admin
commit_sha: b6e4e06e26dcee968c4e6719f6ddb62d97ef87de
created: 2026-09-22
dedup_key: config:dea627821e564cd9
memory_type: config
---

# feat(home-v2): refactor key data structure and enhance region handling



- Updated the mock data structure in `home.js` to simplify key data representation, replacing detailed breakdowns with summarized numeric values and lists.
- Refactored the `getKeyData` and `getCheckData` functions to remove the base URL dependency, ensuring direct API calls.
- Enhanced the `index-v2.vue` component to support independent region selection for key and check data, improving user interaction.
- Introduced new utility functions in `keyDataMap.js` for normalizing key data and validating response structures.
- Added new SVG assets for improved visual representation in the check data section.
- Implemented a new study navigation utility in `studyNav.js` for better handling of study detail paths and attachments.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->