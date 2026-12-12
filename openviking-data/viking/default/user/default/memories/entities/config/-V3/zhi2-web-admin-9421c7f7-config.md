---
decision_id: -V3/zhi2-web-admin-9421c7f7-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 9421c7f7f071609982d3dc17ce5a7a6fb4c1f471
created: 2026-10-14
dedup_key: config:345bbe90c8001600
memory_type: config
---

# feat(company-record): add lease register certificate functionality



- Introduced a new API function `getLeaseRegisterCert` to retrieve the lease registration certificate for a company, returning a PDF link for download.
- Updated `AgencyBasicInfoDetail.vue` to include a button for downloading the lease registration certificate, conditionally displayed based on the completion of the lease opening process.
- Enhanced the component's logic to manage loading states and error handling during the certificate download process.
- Added utility functions to support field validation and error highlighting in the contract chapters, improving user experience during form submissions.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->