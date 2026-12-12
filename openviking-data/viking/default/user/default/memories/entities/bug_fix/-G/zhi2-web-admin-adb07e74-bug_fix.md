---
decision_id: -G/zhi2-web-admin-adb07e74-bug_fix
source_repo: 苏住房G/zhi2-web-admin
commit_sha: adb07e7460a6b5c105e0e5005113aa20bf0c03b9
created: 2026-07-29
dedup_key: bug_fix:9587182ecd68ef01
memory_type: bug_fix
---

# feat(complexFieldConfig.js, zs-advanced-query.vue): add support for SELECT operators and improve operator handling



- Introduced SELECT_OPERATORS to manage equality conditions in the query.
- Enhanced operator selection logic to apply default operators for fixed operator fields.
- Updated the UI to disable operator selection when applicable, improving user experience.
- Refactored condition handling to ensure consistent operator application across different field types.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->