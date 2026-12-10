# 摘要
# Agency Record Routing
Agency record routes in zhi2-web-admin are split between core pages, county wrappers, todo registry entries, and change-flow helpers.

## Registry And Helpers
- `src/constants/todoRouteRegistry.js` maps todo code `030100` to `company/companyRecordAgency/detail` and `jjjjgbgxq` to `company/companyRecordAgency/change/detail`.
- `src/utils/companyRecordChangeRoute.js` defines `AGENCY_RECORD_CHANGE_LIST_FILE_PATH = 'company/companyRecordAgency/change/index'`.
- The same utility recognizes agency change routes when `filePath.includes('companyRecordAgency')` or `/agencyRecordChangeApply/i.test(String(route.path))`.
- `src/api/company/companyRecord.js` includes the file paths `company/companyRecordAgency/detail` and `company/companyRecordAgency/change/detail`.
- `src/views/company/companyChangeManage/index.vue` maps `ORGAN_TYPE_AGENCY` to `company/companyRecordAgency/change/detail`.

## County Wrappers
- `src/views/zljg/companyRecordAgency/index.vue` imports `CorePage` from `company/companyRecordAgency/index.vue`; `detail.vue` imports it from `company/companyRecordAgency/detail.vue`.
- `src/views/zljg/agencyRecordChangeApply/index.vue` imports `CorePage` from `company/companyRecordAgency/change/index.vue`; its `detail.vue` imports from `company/companyRecordAgency/change/detail.vue`.
- `src/views/zljg/agencyRecordChange/index.vue` and `detail.vue` both import `CorePage` from `company/companyRecordAgency/change/index.vue`.

## Detail Shell
- `company/companyRecordAgency/detail.vue` is a 13-line shell that renders `AgencyEntryNetworkAdminDetail` and names the component `CompanyRecordAgencyDetail`.
- Its comment says institution access details are consistent with developer enterprise access confirmation and use `entryNetwork/detail` plus approval.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "category": "technical_pattern",
  "name": "agency_record_routing",
  "source_extraction_id": "bd00b68faf754600acbed1b09bf7d831",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "version": 2,
  "memory_type": "entities"
}
-->