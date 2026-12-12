---
decision_id: -V3/zhi2-web-admin-b261fb17-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: b261fb175a09115a777b9a5dd96bd32d15e3f2e4
created: 2026-09-23
dedup_key: bug_fix:255496917796907e
memory_type: bug_fix
---

# feat: add E2E tests for house limit management and enhance related components



- Introduced new E2E test cases for house limit management, covering the full workflow from adding limits to approvals and rejections.
- Added helper functions for querying house limit projects and managing limit records.
- Created new fixtures and constants to support the house limit feature, including menu configurations and API response matchers.
- Enhanced the house limit detail view with improved layout and functionality for managing limits and viewing records.
- Updated package.json to include new E2E test scripts for house limit scenarios.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->