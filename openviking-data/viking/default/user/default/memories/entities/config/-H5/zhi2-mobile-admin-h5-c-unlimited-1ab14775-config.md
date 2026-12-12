---
decision_id: -H5/zhi2-mobile-admin-h5-c-unlimited-1ab14775-config
source_repo: 无锡市区小程序嵌入H5/zhi2-mobile-admin-h5-c-unlimited
commit_sha: 1ab1477570563d271ddfc8696aff495b61d86002
created: 2026-09-16
dedup_key: config:f3074eb7cb196fe9
memory_type: config
---

# feat(portal): enhance external URL navigation with web view resolution



- Introduced a new utility function to resolve web view URLs before navigation.
- Updated the navigateToExternalUrl function to handle both H5 and non-H5 environments more effectively.
- Improved error handling by displaying toast messages for invalid URLs.

This commit enhances the user experience by ensuring proper navigation to external URLs while providing feedback on any issues encountered.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->