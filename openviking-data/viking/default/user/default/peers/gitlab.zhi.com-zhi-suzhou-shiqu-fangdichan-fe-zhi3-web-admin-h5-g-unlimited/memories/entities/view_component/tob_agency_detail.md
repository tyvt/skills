# TOB Agency Record Detail（记录）
`D:\repository\苏州市房地产监测V3\zhi2-web-admin\src\views\toB\agencyRecord\detail.vue` is the B-end agency record detail shell that toggles between basic-info display and in-page change editing.

## Template
- When `!showChangeForm`, it renders `AgencyBasicInfoDetail` with `show-back=false` and `change-route-file-path=recordChangeRouteFilePath`; otherwise it renders the change form container with loading and `detail-container company-record-change-detail`.
- The change-form `operation-btn-group` uses `moduleName`, `businessName`, `form`, `primary-key`, `biz-state=changeBizState`, `bus-code=changeFlowBusCode`, `form-mode-override=formMode`, `show-save=showSaveBtn`, `show-submit=false`, `show-edit=showChangeEditBtn`, `show-form-info=false`, `show-approval=(formMode === 'view')`, `show-back=true`, `show-attachment=false`, `audit-button-text=流程查看`, and `@back`, `@save`, `@update` handlers.
- A slot `zs-button` is shown by `showSubmitBtn`, has `type=primary`, `data-testid=agency-change-submit-btn`, `@click=handleSubmitChange`, and label `提交`.
- `AgencyBasicInfoForm` receives `form`, `is-view=isFormDisabled`, `before-form=beforeForm`, `show-change-tooltip=!isFormDisabled`, `uniform-social-credit-code-disabled`, and region/legal-person-id-type/company-type/industry-association/business-scenario options; its appendix slot uses `AppendixPackageSection` with `bus-code=licenseBusCode`, `bus-id=companyRecordChangeId`, `is-view=isFormDisabled`, `detail=form`, `operable=licenseOperable`, and `requirement-grid`.

## Script And State
- Imports include `detailMixins`, `getRouteMetaValue`, `ensureFlowConfigured`, `resolveCompanyRecordChangeFlowBusCode`, `AgencyBasicInfoDetail`, `AgencyBasicInfoForm`, and a truncated `Appendix...` import.
- Search results show the file checks `!this.companyRecordChangeId || !this.showChangeForm`, uses a computed key from `[this.formMode, this.companyRecordChangeId, this.showChangeForm].join(':')`, and falls back to `getRouteMetaValue(this.$route, 'filePath') || 'toB/agencyRecord/detail'`.

## Validation
- `legalPersonPhone` has `{ validator: this.contactPhoneValidator('legalPersonPhone'), trigger: ['blur'] }`.
- `officePhone` has `{ validator: this.contactPhoneValidator('officePhone'), trigger: ['blur'] }`.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "view_component",
  "name": "tob_agency_detail",
  "source_extraction_id": "bd00b68faf754600acbed1b09bf7d831",
  "version": 1,
  "memory_type": "entities"
}
-->