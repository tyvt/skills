---
decision_id: -G/zhi2-web-admin-89da8f76-config
source_repo: 惠山二期G/zhi2-web-admin
commit_sha: 89da8f76e4bb245e0b1a28745ef6341eb65527ec
created: 2026-08-19
dedup_key: config:61e5d65d7b404450
memory_type: config
---

# feat: Enhance district boundary utilities and map components



- Updated `tencentDistrictBoundary.js` to include new functions for handling district level regions and improved API parameterization for fetching district data.
- Modified `index.vue` to utilize the new `getMapParentRegionCode` function and adjusted the page title logic to reflect platform-specific names.
- Enhanced map components to support loading and displaying street-level data, including error handling and loading states.
- Refactored `utils.js` to add utility functions for district level checks and parent region code retrieval.
- Improved `componentMap.vue` and `svgMap.vue` for better integration with the updated district data structure and enhanced user experience.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->