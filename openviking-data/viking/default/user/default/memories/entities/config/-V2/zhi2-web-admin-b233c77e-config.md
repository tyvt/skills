---
decision_id: -V2/zhi2-web-admin-b233c77e-config
source_repo: 无锡锡山V2/zhi2-web-admin
commit_sha: b233c77e16b9f1403e0152bcca216196611c5b3e
created: 2026-07-31
dedup_key: config:9b0183aedfcef0b3
memory_type: config
---

# refactor(zs-select-dialog): improve tree loading and pagination logic



- Added a method to check if the tree list is filled and trigger loading of more items when scrolled to the bottom.
- Refactored tree page size handling to use a dedicated method for better clarity.
- Updated tree parameters to set a default page size of 10, enhancing the component's configurability.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->