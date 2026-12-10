# 摘要
# companyBasicInfoShared
companyBasicInfoShared.js is a shared Vue form helper module in zhi2-web-admin for company record basic information.

## Form Normalization
- normalizeCompanyBasicForm(data = {}) prioritizes administrativeArea over legacy provinceCityArea, setting administrativeArea to administrativeArea || provinceCityArea || undefined.
- The helper destructures provinceCityArea from input and sets provinceCityArea to undefined in normalized form.

## Type And List Helpers
- isAgencyOrganType(organType) returns true only when String(organType || '').toLowerCase() equals 'agency'; isLeaseOrganType(organType) returns true only when it equals 'lease'.
- resolveShareholderListFromDetailPayload(data = {}) returns data.shareholderList ?? data.companyRecord?.shareholderList when it is an array, otherwise [].

## Form Defaults
- createCompanyBasicFormDefaults returns fields including companyRecordId, companyId, companyName, uniformSocialCreditCode, companyAlias, provinceCityArea, administrativeArea, registeredAddress, companyType, registeredAssets, foundingDate, legalPersonName, legalPersonIdType, legalPersonIdNumber, legalPersonPhone, officePhone, industryAssociation, brandId, brandName, businessTermStart, businessTermEnd, registeredRecordDept, businessScope, businessScenario, businessAddress, allowOpeningBusinessFlag, contactName, contactPhone, adminName, adminPhone, adminIdType, adminIdNumber, email, fax, businessLat, businessLng, approveState, organType, and bizState.
- In those defaults, businessScenario is a comma-separated multi-select dictionary field for company_business_scenario, and allowOpeningBusinessFlag represents whether lease opening is allowed as 0 for no and 1 for yes.
- In those defaults, adminType is '0' and isChanging is false.



（正文技术细节保留英文。）

<!-- MEMORY_FIELDS
{
  "category": "code_module",
  "name": "company_basic_shared",
  "source_extraction_id": "5b1fd434ea524a6cabad57222bc7ac96",
  "version": 1,
  "memory_type": "entities"
}
-->