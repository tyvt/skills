---
decision_id: -G/zhi2-web-admin-75b71046-config
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 75b7104679b7ca09b1856ded0d040f49fbb1deb3
created: 2026-09-15
dedup_key: config:9658f994056a812f
memory_type: config
---

# feat(monthlyReport): enhance item name formatting and clean up report table



- Added a new function `formatItemNameWithUnit` to format item names with their respective units for better clarity in the report.
- Updated the `buildHierarchyCells` function to utilize the new formatting logic for leaf nodes.
- Removed unnecessary unit name display from the report items table to streamline the presentation and improve user experience.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->