---
decision_id: -V2H5-cb1a98b6-bug_fix
source_repo: 园区V2H5
commit_sha: cb1a98b6ddaf9b3bbef41f2b613a449f7c3da081
created: 2026-08-05
dedup_key: bug_fix:b9fa1f2860f3eb6c
memory_type: bug_fix
---

# fix: update test environment configuration and enhance Lingxi binding URL logic



- Changed VITE_BACK_URL in .env.test to point to the test environment.
- Updated buildBindHouseBackUrl function to prioritize VITE_BACK_URL for constructing the binding URL, ensuring consistency with V1.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->