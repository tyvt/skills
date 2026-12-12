---
decision_id: -V2/zhi2-web-admin-2d4bcd1c-bug_fix
source_repo: 无锡锡山V2/zhi2-web-admin
commit_sha: 2d4bcd1c2cdbf3fa551e8c5e5327788a5a85929d
created: 2026-08-04
dedup_key: bug_fix:bf37820ee6d702c2
memory_type: bug_fix
---

# refactor(OperationBtnGroup, zs-table, contractInfoTable): update z-index and layout handling



- Increased z-index in OperationBtnGroup to prevent overlap with fixed columns during scrolling.
- Added styles for zs-table to manage z-index and isolation for better layout control.
- Implemented a layout refresh in contractInfoTable after updating the contract amount to ensure proper rendering.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->