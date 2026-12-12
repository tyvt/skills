---
decision_id: -/zhi2-web-admin-694c475e-config
source_repo: 宜兴公共收益/zhi2-web-admin
commit_sha: 694c475eeaa36f8de0c5117c89eea34d9ad92798
created: 2026-04-10
dedup_key: config:41d86efd56bd6e8d
memory_type: config
---

# refactor(Navigation): remove redirect logic and simplify routing



Eliminated the '/redirect' path handling from the Navbar and TagsView components, streamlining the routing logic. Updated the router configuration to remove unnecessary redirect routes and adjusted the login and navigation behaviors accordingly. This change enhances clarity and reduces complexity in route management.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->