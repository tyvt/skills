---
decision_id: -H5/zhi2-mobile-admin-h5-c-unlimited-23323615-config
source_repo: 惠山二期H5/zhi2-mobile-admin-h5-c-unlimited
commit_sha: 23323615508da8539162086db2bc3f59ccbc223b
created: 2026-10-20
dedup_key: config:10f1bfb798010986
memory_type: config
---

# feat: add repair entry feature toggle and update navigation paths



- Introduced a new environment variable VITE_APP_REPAIR_ENTRY to control the visibility of the repair entry feature.
- Updated navigation paths in property.vue, menuCard.vue, and complexCard.vue to utilize the new repairEntryPath utility for conditional routing based on the feature toggle.
- Enhanced user experience by ensuring that the repair entry functionality is only accessible when enabled, improving overall navigation consistency.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->