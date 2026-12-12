---
decision_id: -V3/zhi2-web-admin-0b67fbf0-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 0b67fbf0ed15ad4a5cccc49ba54bdcfbfa5253ef
created: 2026-10-09
dedup_key: config:5ac9a0877f5093e6
memory_type: config
---

# Implement list spacing measurement and pagination handling in e2e tests



- Added a new helper function `measureListTableSpacing` to calculate spacing between list cards and table elements.
- Updated existing e2e tests to utilize the new spacing measurement function, ensuring proper layout validation for pagination scenarios.
- Introduced a new test for verifying the behavior of the last page in lists with sparse data, ensuring that the table height adjusts correctly.
- Refactored existing tests to improve readability and maintainability, including renaming login functions for clarity.
- Enhanced the `zs-table` component to support dynamic page size adjustments based on query parameters.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->