---
decision_id: -V3/zhi2-web-admin-13071236-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 130712364e8430fbe45c3e9c1639da4ad3267bbf
created: 2026-09-22
dedup_key: config:109d26816d8d5655
memory_type: config
---

# feat: replace DetailTemplate with BuildingCertificateDisplayGrid for certificate information display



- Updated the BuildingDetail and ChangeDetail components to use BuildingCertificateDisplayGrid for rendering related certificate information when in view mode.
- Introduced a new BuildingCertificateDisplayGrid component to enhance the display of certificate data with improved layout and styling.
- Ensured the new component is properly imported and registered in both parent components.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->