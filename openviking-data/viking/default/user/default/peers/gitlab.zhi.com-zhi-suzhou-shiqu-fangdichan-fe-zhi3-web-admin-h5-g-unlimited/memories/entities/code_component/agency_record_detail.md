# agency record detail（实体记录）
`src/views/toB/agencyRecord/detail.vue` is the B-end institution record detail and company-record-change page in zhi2_web_admin.

## Change Loading
- Institution change detail in add mode requires `sourceCompanyRecordId`; otherwise it requires `companyRecordChangeId`; `loadSourceRecord` initializes `bizState '0'`, `displayStatus '1'`, and `changeBizState '0'`.
- `getDetail` parses `changeBizState` from the change-detail API and builds `beforeForm` from `change.originInfo`, or fetches `getCompanyRecordDetail(change.companyRecordId)` and uses `recordResponse.data?.companyRecord || recordResponse.data || {}` when origin info is missing.
- For non-lease institutions, when `form.businessScenario` is blank, the page backfills it from `beforeForm.businessScenario`; this preserves original filing values for ZenTao 5445 because historical change orders did not copy business scenario and could show blank business scope or appendix upload.
- `initDict()` loads `ECONOMIC_INSTITUTIONS_REGION`, `document_type`, `company_type`, `INDUSTRY_ASSOCIATION`, and `company_business_scenario` into option arrays and resets `administrativeAreaOptions`, `industryAssociationOptions`, and `businessScenarioOptions` to [] on request failure.
- The `changeDetailLoadTrigger` computed value is `[formMode, companyRecordChangeId, showChangeForm].join(':')`, and `recordChangeRouteFilePath` uses route meta `filePath` or `toB/agencyRecord/detail`.

## Form Submission
- `getForm()` removes `provinceCityArea`, applies `lockAgencyUniformSocialCreditCode(..., beforeForm)`, and includes `companyRecordChangeId` plus `organType: this.form.organType || this.resolvedOrganType`.
- Brand "无" is represented by sentinel `brandId='none'`; because backend `brandId` is a Long, `getForm()` changes it to `undefined` and sets `brandName='无'`, matching `buildEntryNetworkSavePayload` in institution network save.
- `getForm()` calls `stripAdminFields(form)` so administrator fields are read-only display fields and are not submitted with basic information changes; administrator changes go through "管理员维护-变更".
- `validateAppendix()` blocks when `companyRecordChangeId` is absent, warns "请先保存基本信息", and otherwise calls `checkRequiredAppendix(this, ...)`.

## Display And Routing
- `activeChangeRouteId` is `resolveChangeId(this.$route.query.id, this.$route.params.tableid, this.getId()) || undefined`.
- `showChangeForm` is false for lease institutions because lease opening-information changes use the separate `zljg/leaseRecordChange/detail` page; it is true for `isChange`, `formMode === 'edit'`, or view mode with an active change route ID.
- `isLeaseOrgan` uses `isLeaseOrganType(this.resolvedOrganType || this.form.organType)`.
- `isFormDisabled` is true in view mode; otherwise it is true when `resolveAgencyChangeToolbarBizState(this.form) !== '0'`.
- `formMode` comes from `this.$route.query.formMode || 'view'`; `businessName` is `companyRecordChange` and `primaryKey` is `companyRecordChangeId`.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "code_component",
  "name": "agency_record_detail",
  "source_extraction_id": "ee2748f3607c46138df78963bdac38a4",
  "version": 1,
  "memory_type": "entities"
}
-->