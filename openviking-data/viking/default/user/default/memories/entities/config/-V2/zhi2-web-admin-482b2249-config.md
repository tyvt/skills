---
decision_id: -V2/zhi2-web-admin-482b2249-config
source_repo: 无锡锡山V2/zhi2-web-admin
commit_sha: 482b22498dc05a7dc5c4241fb84ceb095dafdcfd
created: 2026-07-17
dedup_key: config:44e408948ea0e7f7
memory_type: config
---

# chore: Update build configurations and versioning



- Increased memory limit for test and build scripts in package.json.
- Changed minification method from 'terser' to 'esbuild' and disabled compressed size reporting in vite.config.js.
- Updated version to 2.6.1 and modified build time, git hash, and branch in version.json.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->