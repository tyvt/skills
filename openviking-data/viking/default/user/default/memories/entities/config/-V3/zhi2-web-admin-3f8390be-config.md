---
decision_id: -V3/zhi2-web-admin-3f8390be-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 3f8390be4c664de9e2bda01e2d6e8010991deda6
created: 2026-10-08
dedup_key: config:8409290f712e7e82
memory_type: config
---

# feat(institutionRegister): add end-to-end tests for embedded scheme list display



- Introduced a new test suite for the institution registration audit scheme, verifying the display of embedded scheme lists without relying on external company scheme requests.
- Enhanced the detail view logic to support embedded scheme handling, ensuring proper pagination and visibility of scheme data.
- Updated the loadSchemeList method to prioritize embedded schemes, improving the user experience during registration detail viewing.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->