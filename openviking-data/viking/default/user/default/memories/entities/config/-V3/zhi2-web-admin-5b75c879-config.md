---
decision_id: -V3/zhi2-web-admin-5b75c879-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 5b75c8799d185e420709d6e00fc643ee24b388a9
created: 2026-09-02
dedup_key: config:6d39fe1493ddfb8d
memory_type: config
---

# feat(e2e): enhance personnel certificate management and testing



- Updated `.gitignore` to include new asset paths and authentication files for E2E testing.
- Refactored the `createProxyConfig` function to streamline proxy setup by removing unused parameters.
- Enhanced personnel certificate CRUD tests with improved route handling and response validation.
- Added new helper functions for managing admin credentials and asserting login states.
- Updated E2E test scripts to support new UI components for approval processes and certificate management.
- Improved video merging script for better organization of test recordings.
- Updated version information in `version.json` to reflect the latest build and git hash.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->