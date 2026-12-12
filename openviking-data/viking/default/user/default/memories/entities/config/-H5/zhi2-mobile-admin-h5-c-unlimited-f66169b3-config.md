---
decision_id: -H5/zhi2-mobile-admin-h5-c-unlimited-f66169b3-config
source_repo: 无锡市区小程序嵌入H5/zhi2-mobile-admin-h5-c-unlimited
commit_sha: f66169b3883714ef721ca1e1e7cf8fd01f4a19ec
created: 2026-08-04
dedup_key: config:3a74b0170301be35
memory_type: config
---

# feat: Enhance nearby search functionality and geocoder error handling



- Introduced a default search radius for nearby searches, ensuring consistency across functions.
- Refactored the handling of geocoder responses to log warnings when authorization issues occur.
- Added a new utility function to build nearby search boundaries, improving code clarity.
- Updated the local search function to utilize the new boundary handling logic, enhancing error reporting and boundary source tracking.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->