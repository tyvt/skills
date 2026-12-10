# zhi2-web-admin-390edb0f（实体记录）

---
decision_id: -V3/zhi2-web-admin-390edb0f
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 390edb0f53127be5efad91e53f5e242dc1b32c41
created: 2026-09-08
dedup_key: bbfc06adbff0aefa
---


# zhi2-web-admin-390edb0f

技术记忆（zhi2-web-admin-390edb0f）。

# refactor: update company application API and UI to use administrativeArea



- Added new API function for updating company applications, utilizing administrativeArea instead of approvalRegion.
- Updated comments in API functions to reflect changes in field usage.
- Modified the company application audit view to replace approvalRegion with administrativeArea, ensuring consistency across the application.
- Enhanced region formatting logic to utilize updated dictionary for administrativeArea.


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->