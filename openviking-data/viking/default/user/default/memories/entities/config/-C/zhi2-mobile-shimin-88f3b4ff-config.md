---
decision_id: -C/zhi2-mobile-shimin-88f3b4ff-config
source_repo: 苏住房C/zhi2-mobile-shimin
commit_sha: 88f3b4ff779b65f528c86d156559176ecafbbe41
created: 2026-07-03
dedup_key: config:8dae450c9e0410ef
memory_type: config
---

# feat: Refactor parameter encoding in gateway API



- Introduced a new encodeZsParam function to handle base64 encoding of parameters, improving data serialization.
- Updated resolveZsParam to utilize encodeZsParam for both GET and non-GET requests, enhancing clarity and maintainability in parameter handling.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->