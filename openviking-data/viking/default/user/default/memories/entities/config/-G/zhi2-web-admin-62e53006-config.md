---
decision_id: -G/zhi2-web-admin-62e53006-config
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 62e53006d298f530fcefff2c4f116c6d110bed50
created: 2026-07-31
dedup_key: config:fe93ce0937514424
memory_type: config
---

# refactor(zs-advanced-query): rename company credit level field for clarity



- Updated the field name from `companyCreditLevel` to `propertyCompanyCreditRating` in the complex field configuration for better clarity.
- Adjusted related references in the default complex fields and condition formatting to reflect the new field name.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->