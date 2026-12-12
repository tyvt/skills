---
decision_id: -G/zhi2-web-admin-2d405a1b-config
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 2d405a1b988ff283aa9f5bcac66dde9f3c628c80
created: 2026-09-29
dedup_key: config:8917b911694a3a53
memory_type: config
---

# feat(versioning): implement version.json generation and retrieval



- Added a new function to generate version.json containing version, build time, git hash, and branch information during the build process.
- Enhanced the server configuration to serve version.json dynamically.
- Updated the version-check utility to construct the correct URL for fetching version.json based on the script's location.

These changes improve version tracking and provide better insights into the build environment.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->