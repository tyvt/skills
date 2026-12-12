---
decision_id: -G/zhi2-web-admin-46db425e-config
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 46db425e42e94acec2ec069d95b56e96c6298bf2
created: 2026-09-17
dedup_key: config:addd533ee97b40f4
memory_type: config
---

# refactor(monthlyReport): streamline report table structure and remove unit display



- Removed unit width calculation and associated display from the report table for a cleaner layout.
- Updated `buildHierarchyCells` to simplify its parameters by eliminating the unit name option.
- Adjusted the detail view to reflect these changes, enhancing overall presentation and user experience.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->