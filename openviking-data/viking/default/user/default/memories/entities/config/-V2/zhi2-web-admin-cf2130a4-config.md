---
decision_id: -V2/zhi2-web-admin-cf2130a4-config
source_repo: 无锡锡山V2/zhi2-web-admin
commit_sha: cf2130a45b8cf93afa7e690f333a5e7ef0cdf2a0
created: 2026-07-16
dedup_key: config:cee3d65e2a7fe7e4
memory_type: config
---

# refactor: Update fee standard handling in import component



- Changed `feeStandardCode` to `feeStandardId` for consistency.
- Updated form validation and data binding for fee standards.
- Introduced methods to reset and validate fee standard selections.
- Enhanced API calls to align with new fee standard structure.
- Improved overall form handling and user feedback mechanisms.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->