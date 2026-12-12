---
decision_id: -V3/zhi2-web-admin-0af29290-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 0af29290aa67aeb0e8270566e0a8fd2e38eed4f5
created: 2026-08-29
dedup_key: config:f34286db5c78e5dc
memory_type: config
---

# feat(e2e): enhance end-to-end testing for company and personnel management



- Updated `.gitignore` to include new environment files for E2E testing.
- Added new E2E test scripts for company personnel management, covering login, data submission, and validation.
- Introduced helper functions for managing login credentials and page interactions in tests.
- Enhanced Playwright configuration to load environment variables for testing.
- Created new API methods for company and personnel records, ensuring proper data handling.
- Updated UI components to support new features and improve user experience in the management interface.
- Added new components for handling document uploads and displaying license information.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->