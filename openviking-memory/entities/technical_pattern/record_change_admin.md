# AdministrativeArea Change Pattern
Suzhou Real Estate Monitoring V3 completed an administrativeArea field transformation for institution record change list and detail pages.
## Changes
- companyRecord.js received JSDoc additions for pageCompanyRecordChanges, getCompanyRecordChangeDetail, and updateCompanyRecordChange, plus a new addCompanyRecordChange API wrapper.
- change/index.vue changed query parameters from regionCode to administrativeArea.
- change/index.vue changed the table column to use dict-url="ECONOMIC_INSTITUTIONS_REGION" and deleted the formatRegion method.
- change/detail.vue and toB/companyRecord/detail.vue were adjusted in parallel.
## Files
- zhi2-web-admin/src/api/company/companyRecord.js
- zhi2-web-admin/src/views/company/companyRecordAgency/change/index.vue
- zhi2-web-admin/src/views/company/companyRecordAgency/change/detail.vue
- zhi2-web-admin/src/views/toB/companyRecord/detail.vue
## Validation and Provenance
- Validation evidence: extracted source=cursor project=Suzhou Real Estate Monitoring V3.
- Project: Suzhou Real Estate Monitoring V3; source session ID: 81bf5be6-c0ce-46ce-b29f-c26f9c1c7127.
- Code baseline: none.


<!-- MEMORY_FIELDS
{
  "category": "technical_pattern",
  "name": "record_change_admin",
  "source_extraction_id": "e89af3197010451c82e4f951e0c5fd15",
  "version": 2,
  "memory_type": "entities"
}
-->