# Agency Record Change Detail
AgencyRecordChangeDetail is the Vue detail page for agency institution record change applications and records in zhi2-web-admin.
## Page Configuration
- operation-btn-group uses moduleName company, businessName companyRecordChange, primaryKey companyRecordChangeId, bizState changeBizState, busCode changeFlowBusCode, formModeOverride formMode, showSave showSaveBtn, showSubmit showSubmitBtn, submit-always-visible, showApproval showChangeApproval, showAttachment false, showBack true, audit-button-text "流程查看", @save handleSave, and @update getDetail.
- AgencyBasicInfoForm receives form, is-view isFormDisabled, before-form beforeForm, show-change-tooltip !isFormDisabled, uniform-social-credit-code-disabled, and region, legal-person-id-type, company-type, industry-association, and business-scenario options.
- AppendixPackageSection receives bus-code licenseBusCode, bus-id companyRecordChangeId, is-view isFormDisabled, detail form, operable licenseOperable, and requirement-grid.
## Computed State
- isLeaseOrgan uses isLeaseOrganType(resolvedOrganType || form.organType); companyRecordChangeId comes from resolveChangeId(form.companyRecordChangeId) in add mode and route.query.id/params.tableid/form.companyRecordChangeId otherwise; sourceCompanyRecordId is route.query.id || form.companyRecordId; formMode is route.query.formMode || 'view'.
- isFormDisabled is true in view mode or when resolveAgencyChangeToolbarBizState(form) is not '0'; licenseOperable is !isFormDisabled.
- licenseBusCode returns AGENCY_CHANGE_APPENDIX_BUS_CODE when the form is not lease, with a comment referencing ZenTao 5445 and jjjgbgxq; otherwise it returns resolveAgencyRecordAppendixBusCode($route, form.organType).
- showChangeApproval is isChangeRecordPage && formMode === 'view'; showSaveBtn is !isFormDisabled; showSubmitBtn is isChangeApplyPage && Boolean(companyRecordChangeId) && isFormDisabled && shouldShowAgencyChangeSubmit(form).
- changeFlowBusCode uses resolveCompanyRecordChangeFlowBusCode($route, 'agency') || AGENCY_CHANGE_FLOW_BUS_CODE.
## Data Loading and Saving
- init() calls getDetail(); initDict() loads ECONOMIC_INSTITUTIONS_REGION to administrativeAreaOptions, document_type to legalPersonIdTypeOptions, company_type to companyTypeOptions, INDUSTRY_ASSOCIATION to industryAssociationOptions, and company_business_scenario to businessScenarioOptions with catch to [].
- loadSourceRecord() warns "缺少机构备案ID" without sourceCompanyRecordId; it fetches getCompanyRecordDetail(sourceCompanyRecordId), normalizes data.companyRecord || data, sets beforeForm, and builds form from defaults and record with companyRecordChangeId undefined, companyRecordId, organType record.organType || resolvedOrganType, bizState '0', displayStatus '1', changeBizState '0', and an originForm copy.
- getDetail() warns "缺少机构入网信息变更ID" without companyRecordChangeId; it fetches getCompanyRecordChangeDetail, normalizes data.companyRecordChange, sets changeBizState from resolveAgencyChangeToolbarBizState, fills form from defaults plus change, and uses change.originInfo or companyRecord/detail for beforeForm.
- getForm() returns lockAgencyUniformSocialCreditCode(buildCompanyRecordChangeSavePayload(form, { companyRecordChangeId, organType: form.organType || resolvedOrganType }), beforeForm); validateAppendix() checks required appendix using licenseBusCode and companyRecordChangeId unless no change ID exists.
- handleSave() validates the form and appendix, chooses updateCompanyRecordChange when companyRecordChangeId exists else addCompanyRecordChange, derives savedId from string/number data or data.companyRecordChangeId/id, and after a new save replaces the /add path with formMode 'view' and id in query; for existing changes it calls changeFormState('view') and getDetail().
## Validation Rules
- Required rules cover companyName, uniformSocialCreditCode, administrativeArea, companyType, registeredAddress, registeredAssets, legalPersonName, legalPersonIdType, legalPersonIdNumber, legalPersonPhone, adminName, adminPhone, adminIdType, and adminIdNumber; legalPersonPhone and officePhone use patterns.contactPhone with message "请输入正确的联系电话".
- When isLeaseOrgan is false, brandId is required; officePhone has only the contactPhone pattern rule.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "view_component",
  "name": "agency_change_detail",
  "source_extraction_id": "e89af3197010451c82e4f951e0c5fd15",
  "version": 1,
  "memory_type": "entities"
}
-->