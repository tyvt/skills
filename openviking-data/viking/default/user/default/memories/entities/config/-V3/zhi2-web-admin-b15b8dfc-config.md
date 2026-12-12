---
decision_id: -V3/zhi2-web-admin-b15b8dfc-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: b15b8dfc53da265242cdb52f4377e2b805f560d1
created: 2026-10-20
dedup_key: config:1966d9c9719db86f
memory_type: config
---

# feat: enhance personnel and qualification record management with change functionality



- Added new API functions for updating personnel record changes and retrieving the last qualification record change.
- Introduced a mixin for handling change object snapshots, enabling comparison of current and previous values in forms.
- Updated personnel and qualification management components to integrate change functionality, including loading states and permission checks for initiating changes.
- Enhanced detail views to support change tracking and display of previous values using tooltips.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->