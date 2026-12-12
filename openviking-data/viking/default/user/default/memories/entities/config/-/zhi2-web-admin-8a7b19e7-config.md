---
decision_id: -/zhi2-web-admin-8a7b19e7-config
source_repo: 门户/zhi2-web-admin
commit_sha: 8a7b19e7ef52a3ce99785726bede69cdd837e96a
created: 2026-10-13
dedup_key: config:26e84d52a524bea3
memory_type: config
---

# feat(home): enhance layout and navigation components for improved user experience



- Updated index.vue to conditionally render navbar and sidebar based on the new isPortalHome state.
- Introduced HomeNavMenu.vue for a horizontal navigation menu displayed under the hero banner, visible only to super admins.
- Enhanced HomeHeroBanner.vue with user notifications and logout functionality.
- Adjusted HomeBizSection.vue to include step arrows based on configuration.
- Updated homeLayout.js to reflect changes in the housingRental section and modified test cases accordingly.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->