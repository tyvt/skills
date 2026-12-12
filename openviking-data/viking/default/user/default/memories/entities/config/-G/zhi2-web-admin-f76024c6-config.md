---
decision_id: -G/zhi2-web-admin-f76024c6-config
source_repo: 苏住房G/zhi2-web-admin
commit_sha: f76024c6634a49036770280d929748d5fc7a411c
created: 2026-07-30
dedup_key: config:de986a7ad1fb81d1
memory_type: config
---

# refactor(complexFieldConfig.js): remove contractTime field from complex fields and update merge logic



- Removed the contractTime field from COMPLEX_FIELD_META and DEFAULT_COMPLEX_FIELDS to streamline the configuration.
- Updated the mergeFieldOptions function to exclude contractTime from the source fields, enhancing the filtering logic.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->