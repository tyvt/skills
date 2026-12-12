---
decision_id: -G/zhi2-web-admin-8e790ec7-config
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 8e790ec7216b78947dcc180fc24609895c4a2f90
created: 2026-08-05
dedup_key: config:8d816262484ba046
memory_type: config
---

# feat(pubHouse): enhance add functionality and navigation



- Implemented exitAddWithoutSave method to handle unsaved changes when exiting the add mode.
- Updated detail view routing to support opening the add form directly from the index view with query parameters.
- Modified pubHouseTable to navigate to the index view with appropriate query parameters for adding a new project.

This improves user experience by allowing direct access to the add form and ensuring proper navigation flow.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->