---
decision_id: -V2/zhi2-web-admin-01396d65-config
source_repo: 无锡锡山V2/zhi2-web-admin
commit_sha: 01396d65bd287bd3246a6ee811ad41834ff4332b
created: 2026-07-17
dedup_key: config:34af88f308a67e7a
memory_type: config
---

# chore: Refactor build scripts and optimize Vite configuration



- Updated build and test scripts in package.json to use a new vite-build.mjs script for better memory management.
- Enhanced Vite configuration to handle low memory scenarios, adjusting minification and chunking strategies accordingly.
- Updated version.json with new build time and git hash.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->