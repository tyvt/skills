---
decision_id: -V3/zhi2-web-admin-74b53107-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 74b53107a0d87294c4c8be9c071e37ff7709c851
created: 2026-10-21
dedup_key: bug_fix:e6be583f9f004c46
memory_type: bug_fix
---

# feat(permission): update component path resolution for legacy menu components



- Refactored the way menu component paths are resolved to accommodate legacy aliases, ensuring compatibility with new directory structures.
- Enhanced the filterAsyncRouter function to utilize the new resolveMenuComponentPath method for improved routing logic.

fix(companyChangeManage): streamline change type formatting in table

- Updated the change type column in the companyChangeManage view to use a formatter for better readability and consistency.
- Added null checks in handleView and formatChangeType methods to prevent errors when accessing row data.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->