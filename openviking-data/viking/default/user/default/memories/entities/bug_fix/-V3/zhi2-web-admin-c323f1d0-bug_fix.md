---
decision_id: -V3/zhi2-web-admin-c323f1d0-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: c323f1d041cc6418e593bdf3b8d74e93193ef6e4
created: 2026-09-04
dedup_key: bug_fix:050fbfb5a447bd40
memory_type: bug_fix
---

# fix: update Vite proxy configuration to retain /v3.0 in API paths



- Adjusted the proxy configuration to ensure that when the proxyContext starts with /api, it retains the /v3.0 prefix during path rewrites.
- Updated the rewrite rule for the /api/v3.0/company endpoint to correctly reflect the new path structure.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->