---
decision_id: -G/zhi2-web-admin-79e7c4d0-bug_fix
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 79e7c4d08d38aad193c90ae707b6b4ed78c11f67
created: 2026-08-27
dedup_key: bug_fix:067fc3d7adde4dd1
memory_type: bug_fix
---

# fix(regionBankAuth): simplify work bank list API call



- Updated the API call in both detail views to remove the unnecessary 'isWorkBank' parameter, streamlining the data retrieval process for bank options.
- Ensured consistency in the method used to fetch bank options across different components.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->