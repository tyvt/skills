---
decision_id: -G/zhi2-web-admin-5e034938-bug_fix
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 5e03493808336dcb1743d06b328e4aa153c6fa6a
created: 2026-09-16
dedup_key: bug_fix:c5890d5a79ed9702
memory_type: bug_fix
---

# fix(propertyDetail): ensure query data is fetched only when complexId is present



- Updated the logic in the detail view to check for the presence of `complexId` before calling `getQueryData`, preventing unnecessary API calls and potential errors.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->