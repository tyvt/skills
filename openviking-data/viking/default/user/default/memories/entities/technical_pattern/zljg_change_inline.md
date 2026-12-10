# Rental Institution In-Page Change（记录）
Suzhou Real Estate Monitoring V3 changed rental institution "change" to switch view/edit within the current menu page instead of jumping to the agency menu path.

## Implementation
- Added rental B-end shell pages `zljg/companyRecord/detail.vue` and `zljg/agencyRecord/detail.vue` as filePath aliases; they use logic like `toB/agencyRecord/detail` and include `CompanyOrganProvider`.
- `AgencyBasicInfoDetail` treats the current route as an in-page change whitelist entry, including `zljg/*` and `toB/agencyRecord/detail`; changing only updates the query with `formMode=edit` and leaves the path unchanged.
- `toB/agencyRecord/detail` returns to the current path in view mode after submitting a change and no longer hardcodes the agency menu path.

## Menu Configuration
- The "机构基本信息" component should be configured as `zljg/companyRecord/detail` or `zljg/agencyRecord/detail`.

## Verification And Ownership
- The record was checked as valid on 2026-11-26T15:21:01+08:00; the verdict confirmed that both `zljg/companyRecord/detail.vue` and `zljg/agencyRecord/detail.vue` exist, `CompanyOrganProvider` is present in code, and in-page change is implemented.
- Verification evidence: extracted source `cursor`, project `Suzhou Real Estate Monitoring V3`.
- Involved files: `zljg/companyRecord/detail.vue`, `zljg/agencyRecord/detail.vue`, `LeaseEntryNetworkSections.vue`, and `agencyBasicInfoContent.js`.
- Project: Suzhou Real Estate Monitoring V3; source session ID `015a09b1-527e-4f9f-b78f-3ba02a284fe9`; code baseline `none`.

<!-- MEMORY_FIELDS
{
  "category": "technical_pattern",
  "name": "zljg_change_inline",
  "source_extraction_id": "bd00b68faf754600acbed1b09bf7d831",
  "version": 2,
  "memory_type": "entities"
}
-->