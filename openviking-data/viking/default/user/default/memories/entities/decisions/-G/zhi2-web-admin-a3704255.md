# zhi2-web-admin-a3704255（实体记录）

---
decision_id: -G/zhi2-web-admin-a3704255
source_repo: 苏住房G/zhi2-web-admin
commit_sha: a3704255e065c60e140060b78b4c51c3ddcc7e03
created: 2026-09-24
dedup_key: 7acd4fd015b74f1a
---


# zhi2-web-admin-a3704255

技术记忆（zhi2-web-admin-a3704255）。

# feat(home): refactor region handling and improve data fetching for department tabs



- Updated the region selection logic in `HomeIndexV2` to utilize department IDs instead of region codes, enhancing clarity and consistency.
- Introduced a new function `fetchPortalDeptRegionTabOptions` to fetch department data, replacing the previous region fetching method.
- Refactored mock data for E2E tests to align with the new department structure.
- Enhanced CSS styles in `indicatorComponents` to ensure proper text overflow handling.
- Added utility functions for managing department nodes and options in the large screen utility file.


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->