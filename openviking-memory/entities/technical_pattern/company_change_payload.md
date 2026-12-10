# Company Change Save Payload Fix（记录）
Suzhou Real Estate Monitoring V3 fixed the missing administrativeArea parameter in /company/companyRecordChange/add by standardizing the save payload through companyBasicInfoShared.js.
## Problem
- /company/companyRecordChange/add requires administrativeArea and must not receive provinceCityArea, as noted in companyRecord.js.
- The original getForm() removed provinceCityArea from the request body without writing administrativeArea.
- The developer company change form, DeveloperBasicInfoForm, bound only provinceCityArea, so the submitted administrative area was empty.
## Fix
- companyBasicInfoShared.js added buildCompanyRecordChangeSavePayload, which uses administrativeArea or provinceCityArea as administrativeArea and deletes provinceCityArea from the payload.
- The helper destructures provinceCityArea from the form, computes administrativeArea from rest.administrativeArea when non-null and non-empty, otherwise from provinceCityArea, and applies stripAdminFields.
- ADMIN_READONLY_FIELDS is ['adminName', 'adminPhone', 'adminIdType', 'adminIdNumber']; stripAdminFields deletes these display-only fields because administrator changes go through "管理员维护-变更" and are not submitted with the change form.
- The helper was integrated into toB/companyRecord/detail.vue for developer company change application/detail and into companyRecordAgency/change/detail.vue for agency/lease institution changes.
## Verification and Provenance
- After saving, the network panel should show administrativeArea in add/update request bodies.
- Validation evidence: extracted source=cursor project=Suzhou Real Estate Monitoring V3.
- Files involved: companyRecord.js, companyBasicInfoShared.js, toB/companyRecord/detail.vue, and companyRecordAgency/change/detail.vue.
- Project: Suzhou Real Estate Monitoring V3; source session ID: edb3ac8c-9101-4ea8-871a-f3e115e70ff8; code baseline: none.

<!-- MEMORY_FIELDS
{
  "category": "technical_pattern",
  "name": "company_change_payload",
  "source_extraction_id": "e89af3197010451c82e4f951e0c5fd15",
  "version": 2,
  "memory_type": "entities"
}
-->