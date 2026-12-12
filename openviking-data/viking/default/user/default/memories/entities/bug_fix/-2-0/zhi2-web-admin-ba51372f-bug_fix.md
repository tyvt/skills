---
decision_id: -2-0/zhi2-web-admin-ba51372f-bug_fix
source_repo: 园区物管2.0/zhi2-web-admin
commit_sha: ba51372f5c3fcdb644876276808fcbe1b590dd7f
created: 2026-09-20
dedup_key: bug_fix:15781f80ada0bae5
memory_type: bug_fix
---

# fix: update routing for PubRegAccountChange to use dynamic path generation



- Modified the navigation path in the PubRegulatoryAccount component to utilize the getRouterPathByFilePath utility for better path management.
- Ensured the path correctly appends 'add' for the account change functionality.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->