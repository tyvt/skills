---
decision_id: -G/zhi2-web-admin-239dc48f-config
source_repo: 无锡市区G/zhi2-web-admin
commit_sha: 239dc48fc73f53422527ba82e3b2d818d8ed4c58
created: 2026-05-25
dedup_key: config:c8d9761d161fc639
memory_type: config
---

# refactor(mapOverview): update month new asset handling and improve chart options



- Modified `buildMonthNewOption` to accept a dynamic series name.
- Renamed constants and functions to reflect the change from quarterly to monthly data.
- Updated related components and mock data to support monthly new asset statistics.
- Enhanced the chart rendering logic to accommodate the new structure.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->