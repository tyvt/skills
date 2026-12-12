---
decision_id: -V3/zhi2-web-admin-900b6d29-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 900b6d29ee0be60ef6dfe1404a058f14696c967a
created: 2026-10-10
dedup_key: config:c3cb00c5125706fd
memory_type: config
---

# Enhance company admin management with new bus code resolution and UI updates



- Added new bus codes for company admin types in `companyOrgan.js`, improving backend integration.
- Implemented `resolveCompanyAdminBusCode` function to dynamically resolve bus codes based on organ type.
- Updated `detail.vue` and `index.vue` files to reflect changes in bus code handling and improve user experience with clearer labels and descriptions.
- Enhanced data handling in `companyAdmin` components to support new organ type logic and improve form submission processes.
- Refactored various components to ensure consistent behavior and maintainability across the application.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->