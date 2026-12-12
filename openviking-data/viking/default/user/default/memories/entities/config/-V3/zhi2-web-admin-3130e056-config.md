---
decision_id: -V3/zhi2-web-admin-3130e056-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 3130e056e187b08467fb4c1a7e96d78ca31e95a5
created: 2026-09-07
dedup_key: config:1246e59ab2f972fc
memory_type: config
---

# chore: update memory handling and version information



- Increased the low memory threshold in vite.config.js and scripts/vite-build.mjs to 8GB for better performance.
- Refactored heap size resolution logic in vite-build.mjs to accommodate different memory configurations.
- Updated build time and git hash in public/version.json to reflect the latest build.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->