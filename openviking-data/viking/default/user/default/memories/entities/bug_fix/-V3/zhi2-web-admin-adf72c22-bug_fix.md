---
decision_id: -V3/zhi2-web-admin-adf72c22-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: adf72c2259a26dfc0c5eb28eef6d49c95dc3209c
created: 2026-09-20
dedup_key: bug_fix:0bcca8d6c7e71515
memory_type: bug_fix
---

# fix: update registeredAssets input precision and formatting



- Changed the decimal precision for the registeredAssets input field from 6 to 2 in both AgencyBranchDetail.vue and company index.vue.
- Added a formatting function to display registeredAssets values correctly, ensuring consistent presentation across the application.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->