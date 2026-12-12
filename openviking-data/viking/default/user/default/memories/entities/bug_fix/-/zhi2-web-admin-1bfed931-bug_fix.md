---
decision_id: -/zhi2-web-admin-1bfed931-bug_fix
source_repo: 园区公共收益/zhi2-web-admin
commit_sha: 1bfed9311184e8127a5edfae127777cde413b30f
created: 2026-09-07
dedup_key: bug_fix:35f4c812ef7a210b
memory_type: bug_fix
---

# fix: simplify settlement type validation logic in accountOpen detail view



Refactored the validation for the settlement type field to use a more concise approach, ensuring that the field is required when the ifSettlement flag is set to '1'. This change enhances code readability and maintains the necessary validation for user input.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->