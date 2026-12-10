# AgencyBasicInfoForm（实体记录）
AgencyBasicInfoForm is the Vue basic-information form used by company cancellation and agency change detail pages in zhi2-web-admin.

## Fields Observed
- On 2026-12-10, `legalPersonIdType` is a `zs-select` using `legalPersonIdTypeOptions` and `dictLabel`, and `legalPersonIdNumber` is `v-model.trim` with `maxlength="30"`.
- `legalPersonPhone` and `officePhone` are `zs-input` controls with `v-model.trim` and `maxlength="20"`; the office phone placeholder is "请输入公司联系电话".
- `brandId` is a `zs-select` with `brandName` label and `brandOptions`, and `businessAddress` is a `zs-input` with `maxlength="256"`; both are shown only when `!isLeaseOrgan`.
- `businessScope` is a `zs-textarea` with `maxlength="500"`, `show-word-limit`, `:rows="2"`, and `isQxtLocked('businessScope')` disabling.
- Additional basic fields are unified social credit code, enterprise name, short name, and organization type.

## Conditional Sections
- `AgencyBusinessScenarioSection` renders when `!isLeaseOrgan` and receives `form`, `businessScenarioOptions`, `disabled="isView"`, `show-change-tooltip="showChangeTooltip && !isView"`, and `beforeForm`.
- The form contains the QXT button `extractCompanyInfo` (data-testid `record-change-btn-extract`) that fetches business registration information; fetched fields are locked by `isQxtLocked`, while enterprises not covered by QXT can still maintain all fields manually.
- Leasing institutions in view mode show the license, legal representative, and administrator sections.
- Administrator information is read-only because institution basic-information changes no longer carry administrator changes.

## Relations
- `companyCancel/detail.vue` imports `AgencyBasicInfoForm` from `../companyManagement/components/AgencyBasicInfoForm.vue`.
- `company/companyRecordAgency/change/detail.vue` imports the same component from `../../companyManagement/components/AgencyBasicInfoForm.vue`.
- `getForm` uses the `beforeForm` snapshot to lock the unified social credit code.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "frontend_component",
  "name": "agency_basic_form",
  "source_extraction_id": "6baeeb1934d44fa6bb89f8377f1da37a",
  "version": 1,
  "memory_type": "entities"
}
-->