---
decision_id: -G/zhi2-web-admin-67b0b1a6-bug_fix
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 67b0b1a6693dc3202ce8df7d507d3b66e61f8997
created: 2026-08-13
dedup_key: bug_fix:f27b308ed1015549
memory_type: bug_fix
---

# fix(regionBankAuth): enhance region code handling and synchronization



- Replaced region name input with a select component for better user experience.
- Introduced new methods to resolve region codes from names and synchronize region fields.
- Updated data merging logic to ensure region values are maintained during form updates.
- Added a check to fetch region data if not already available in the store.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->