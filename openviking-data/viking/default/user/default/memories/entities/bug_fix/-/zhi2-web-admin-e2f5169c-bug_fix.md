---
decision_id: -/zhi2-web-admin-e2f5169c-bug_fix
source_repo: 宜兴公共收益/zhi2-web-admin
commit_sha: e2f5169c8b7fada854bd8c686930fbc7049875a4
created: 2026-04-03
dedup_key: bug_fix:867560b90f83157a
memory_type: bug_fix
---

# fix(regionDetailCard): add validation for project code input



Implement a check to ensure the project code is provided before making the API call. If the code is missing, a warning message is displayed to prompt the user to maintain the street and town data.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->