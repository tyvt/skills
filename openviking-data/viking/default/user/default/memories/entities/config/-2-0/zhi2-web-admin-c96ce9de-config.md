---
decision_id: -2-0/zhi2-web-admin-c96ce9de-config
source_repo: 园区物管2.0/zhi2-web-admin
commit_sha: c96ce9de97a73a5e3d4e1989e1b6d5d9216fe2eb
created: 2026-10-16
dedup_key: config:ef5fce8df447cf57
memory_type: config
---

# feat: add method to handle singleton platform configuration in detail view



- Introduced `getDetailRequiredParams` method to bypass ID validation for singleton platform configurations.
- Ensured compatibility with existing initialization logic by maintaining a clean return structure.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->