---
decision_id: -G/zhi2-web-admin-638d9db7-config
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 638d9db71ea40208280003547abb3016e0ebaf6a
created: 2026-08-26
dedup_key: config:443e92f2ecbe3046
memory_type: config
---

# feat(propertyManager): enhance detail view for staff management



- Updated the detail view to support 'edit' mode, allowing users to view and modify staff information, including name and management range.
- Introduced a computed property to filter displayed content based on the form mode, improving the user experience by showing relevant fields.
- Preserved certain fields during data fetching in 'edit' mode to maintain user input consistency.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->