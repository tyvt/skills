---
decision_id: -H5/zhi2-mobile-admin-h5-c-unlimited-e5df9267-bug_fix
source_repo: 无锡市区小程序嵌入H5/zhi2-mobile-admin-h5-c-unlimited
commit_sha: e5df9267e469a7e1379ce4f6fee746729ae61343
created: 2026-10-19
dedup_key: bug_fix:ce4af34a6f443e7c
memory_type: bug_fix
---

# fix(portal): improve error handling in usePortal hook



- Added a mechanism to handle failures when fetching the owner decision vote URL.
- Implemented cleanup of decision ID on failure to prevent repeated attempts to access the decision page.
- Introduced user feedback via toast notifications for better user experience during navigation failures.

This change enhances the robustness of the usePortal hook by ensuring proper error management and user communication.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->