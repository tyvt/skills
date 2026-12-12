---
decision_id: -V3/zhi2-web-admin-0a5ade03-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 0a5ade037e2dd5eb2d8f0444d893a8f7d6c28db9
created: 2026-08-27
dedup_key: config:2c57b5ff4ec9ab1e
memory_type: config
---

# feat(api): add new endpoints for information reporting and allocation management



- Introduced new API endpoints for managing information reports, including listing, retrieving details, adding, updating, and deleting reports.
- Added endpoints for allocation management, allowing for querying, adding, updating, and deleting allocation records.
- Updated existing API methods to ensure consistency in using POST for all operations.
- Adjusted method signatures and request structures to align with the new API design.
- Updated version information in `version.json` to reflect the addition of new features.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->