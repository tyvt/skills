---
decision_id: -V3/zhi2-web-admin-e0fc8bad-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: e0fc8baddb9948dd52cf8b2b4de7d4d720ee2f66
created: 2026-09-07
dedup_key: config:b4ebc06f5e0571da
memory_type: config
---

# refactor: update API calls for captcha retrieval to use POST method



- Changed the method for retrieving captcha images from GET to POST across multiple components and API files to enhance security and consistency.
- Updated the response handling to ensure the correct image format is used.
- Improved the request handling in the crypto utility functions to support the new POST method.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->