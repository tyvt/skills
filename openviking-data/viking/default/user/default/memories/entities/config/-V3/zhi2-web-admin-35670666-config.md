---
decision_id: -V3/zhi2-web-admin-35670666-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 356706660a071148777e9ad7c09e359b09ffc085
created: 2026-10-14
dedup_key: config:578f73bbcdbc9436
memory_type: config
---

# feat(company-management): enhance business scenario handling in agency forms



- Updated `companyRecord.js` to include business scenario details in company registration information.
- Introduced `formatCommaSeparatedDictLabels` function for better display of business scenarios in agency forms.
- Enhanced `AgencyBasicInfoDetail.vue`, `AgencyEntryNetworkDetail.vue`, and `AgencyEntryNetworkSections.vue` to support business scenario selection and display.
- Added validation for business scenario in `AgencyEntryNetworkDetail.vue` to ensure required fields are filled.
- Updated shared form defaults to include business scenario and opening business flag.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->