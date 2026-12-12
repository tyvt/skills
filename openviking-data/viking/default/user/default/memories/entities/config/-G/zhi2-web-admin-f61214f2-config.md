---
decision_id: -G/zhi2-web-admin-f61214f2-config
source_repo: 惠山二期G/zhi2-web-admin
commit_sha: f61214f234186ef4dac4ba1ca80f9a40a757cc8b
created: 2026-10-19
dedup_key: config:056d9f4716b01db1
memory_type: config
---

# Add dynamic route redirects for index home paths and update home index wrapper logic



- Introduced redirects for '/index/home' and '/index/index' to ensure proper navigation and prevent unauthorized access.
- Updated the home index wrapper to maintain the old homepage for B-end accounts, enhancing user experience based on terminal type.
- Refactored the resolvePortalDefaultParentDeptId function to improve clarity and functionality in determining default department IDs based on user scope.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->