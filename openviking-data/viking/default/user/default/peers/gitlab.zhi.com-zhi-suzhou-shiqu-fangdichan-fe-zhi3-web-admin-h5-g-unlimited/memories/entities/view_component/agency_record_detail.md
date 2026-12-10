# Agency Record Detail（记录）
toB/agencyRecord/detail.vue is the B-end agency institution record detail page in zhi2-web-admin that shows AgencyBasicInfoDetail in view mode and an editable change form otherwise.

## Structure
- Renders `AgencyBasicInfoDetail` when `!showChangeForm` with `show-back=false` and `change-route-file-path=recordChangeRouteFilePath`; otherwise renders a `zs-form` with `AgencyBasicInfoForm`, `AppendixPackageSection` in the appendix slot, and `operation-btn-group`.
- `operation-btn-group` receives moduleName company, businessName companyRecordChange, primaryKey companyRecordChangeId, bizState changeBizState, busCode changeFlowBusCode, formModeOverride formMode, showSaveBtn, showSubmit false, showChangeEditBtn, showApproval when formMode is view, showBack true, showAttachment false, and audit-button-text "流程查看"; it emits back, save (handleSaveFromGroup), and update (getDetail).
- A `zs-button` shown when `showSubmitBtn` uses data-testid "agency-change-submit-btn", calls `handleSubmitChange`, and displays "提交".
- `AgencyBasicInfoForm` receives form, is-view isFormDisabled, before-form beforeForm, show-change-tooltip !isFormDisabled, uniform-social-credit-code-disabled, and administrative area, legal person id type, company type, industry association, and business scenario options.

## Computed State
- `companyRecordChangeId` uses resolveChangeId(route.query.id, route.params.tableid, getId(), form); `licenseBusCode` returns AGENCY_CHANGE_APPENDIX_BUS_CODE for non-lease organs (ZenTao 5445 comment about jjjgbgxq) else resolveAgencyRecordAppendixBusCode($route, organType); `licenseOperable` is !isFormDisabled.
- `changeFlowBusCode` uses resolveCompanyRecordChangeFlowBusCode($route, 'agency') || AGENCY_CHANGE_FLOW_BUS_CODE; `showSaveBtn` requires !isFormDisabled and displayStatus in ['1','4',1,4].
- `showSubmitBtn` requires isFormDisabled, a companyRecordChangeId, and shouldShowAgencyChangeSubmit(form); `showChangeEditBtn` requires formMode 'view' and resolveAgencyChangeToolbarBizState(form) === '0'.

## Validation And Known Issue
- Required rules cover companyName, uniformSocialCreditCode, administrativeArea, companyType, registeredAddress, registeredAssets, legalPersonName, legalPersonIdType, legalPersonIdNumber, and legalPersonPhone; admin info is read-only without required rules, and officePhone has only a contactPhone pattern rule; non-lease organs also require brandId and businessAddress.
- `getDetail` requires companyRecordChangeId, fetches getCompanyRecordChangeDetail, uses applyChangeDetail, and falls back to loadChangeDetailFromOwnCompany via getOwnCompany normalized with normalizeCompanyBasicForm.
- On 2026-12-10 the root cause of the B-end agency-basic-information edit validation failure was identified: `legalPersonPhone` in this page still uses `pattern: this.patterns.contactPhone` and does not skip validation for masked original values the way the change detail page does.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "view_component",
  "name": "agency_record_detail",
  "source_extraction_id": "8e59cdf48dea44f28578ef4bc26831a5",
  "version": 1,
  "memory_type": "entities"
}
-->