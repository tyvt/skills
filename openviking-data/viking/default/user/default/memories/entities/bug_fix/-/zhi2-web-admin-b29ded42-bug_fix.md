---
decision_id: -/zhi2-web-admin-b29ded42-bug_fix
source_repo: 园区公共收益/zhi2-web-admin
commit_sha: b29ded428b46d52889bc55e2bc500cd4092cb4cd
created: 2026-09-14
dedup_key: bug_fix:15d3931edc6ab1b3
memory_type: bug_fix
---

# fix(zs-table, feeShareTable): ensure layout updates after data loading



Added a call to refreshColumnOrderKey in the updated lifecycle hook of zs-table to ensure column order is refreshed on updates. Additionally, implemented a layout adjustment in feeShareTable components to trigger after data loading completes, enhancing the responsiveness of the table layout.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->