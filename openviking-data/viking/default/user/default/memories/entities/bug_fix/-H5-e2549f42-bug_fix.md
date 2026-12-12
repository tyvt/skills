---
decision_id: -H5-e2549f42-bug_fix
source_repo: 江阴H5
commit_sha: e2549f42dd9c4c97574c474aa00d3e3cb9f57728
created: 2026-03-30
dedup_key: bug_fix:2a7f76d3b0722e27
memory_type: bug_fix
---

# fix(benefit): update paging component to use v-model for list binding



- Changed the paging component to utilize v-model for better data binding with the list.
- Removed the virtualListChange function as it is no longer necessary with the v-model implementation.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->