---
decision_id: -V3/zhi2-web-admin-428c6f4f-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 428c6f4feac603dad43e1f106bbe6e88880fdb75
created: 2026-08-29
dedup_key: bug_fix:fec78327330e9b99
memory_type: bug_fix
---

# feat(e2e): add new end-to-end tests and helper functions for project modules



- Introduced new E2E test scripts for project management, price filing, and pre-sale funds, covering CRUD operations.
- Added helper functions for error handling, page navigation, and menu routing in tests.
- Updated `package.json` to include a new test command for module-specific E2E tests.
- Enhanced existing test utilities to improve error collection and page readiness assertions.
- Created new fixture files for managing menu configurations and CRUD operations in tests.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->