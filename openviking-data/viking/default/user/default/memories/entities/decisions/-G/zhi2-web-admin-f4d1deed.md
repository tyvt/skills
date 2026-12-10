# zhi2-web-admin-f4d1deed（实体记录）

---
decision_id: -G/zhi2-web-admin-f4d1deed
source_repo: 苏住房G/zhi2-web-admin
commit_sha: f4d1deed8f79d50554b02ad12ba16c96c9b75139
created: 2026-09-18
dedup_key: 97e1ec2411b7db7f
---


# zhi2-web-admin-f4d1deed

技术记忆（zhi2-web-admin-f4d1deed）。

# feat(companyListQuery): extend update time validation and enhance date handling



- Introduced new utility functions to manage date calculations, including `startOfDay`, `addCalendarYears`, and `isWithinMaxUpdateTimeSpan`.
- Updated the `buildUpdateTimePickerOptions` and `validateUpdateTimeRange` functions to support a maximum update time span of 2 years instead of 2 days.
- Refactored date handling logic to improve clarity and maintainability in the update time validation process.


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->