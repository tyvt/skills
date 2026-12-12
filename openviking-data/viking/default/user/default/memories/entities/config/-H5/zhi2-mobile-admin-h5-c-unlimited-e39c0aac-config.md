---
decision_id: -H5/zhi2-mobile-admin-h5-c-unlimited-e39c0aac-config
source_repo: 无锡市区小程序嵌入H5/zhi2-mobile-admin-h5-c-unlimited
commit_sha: e39c0aac963c2f0133c3c3484471170d8e709540
created: 2026-09-07
dedup_key: config:d97cb534eee35e5d
memory_type: config
---

# feat(portal): enhance URL handling for owner decision voting



- Updated the URL construction logic to include both topic vote ID and a back URL for owner decision actions.
- Introduced a new utility function to build the back URL parameter, improving navigation flow.
- Removed redundant base64 encoding function from the bdc.vue file, utilizing the new utility instead.

This commit streamlines the portal's voting process by ensuring proper URL parameters are included for better user experience.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->