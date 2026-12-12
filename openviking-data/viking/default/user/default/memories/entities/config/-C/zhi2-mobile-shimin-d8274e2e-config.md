---
decision_id: -C/zhi2-mobile-shimin-d8274e2e-config
source_repo: 苏住房C/zhi2-mobile-shimin
commit_sha: d8274e2e4fe0692f545093535d154aee2b8301bd
created: 2026-07-02
dedup_key: config:10c87edd666ec0cd
memory_type: config
---

# feat: Refactor gateway header parameter handling



- Introduced a new function to resolve 'zs-param' based on the backend method, improving clarity and maintainability of the gateway header construction.
- Updated the 'zs-param' assignment in the buildGatewayHeader function to utilize the new resolveZsParam function, enhancing data serialization for GET and non-GET requests.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->