---
decision_id: -V3/zhi2-web-admin-a0b26644-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: a0b266449c774646cae68760c163ebd55e2c1990
created: 2026-09-09
dedup_key: config:5b245ccaeea78a19
memory_type: config
---

# refactor: update API endpoints to use pagination



- Changed API URLs in multiple files to replace '/list' with '/page' for improved pagination support.
- Updated components and functions across various modules to ensure consistent data retrieval methods.
- Deprecated old API functions in favor of new structured endpoints, enhancing maintainability and clarity.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->