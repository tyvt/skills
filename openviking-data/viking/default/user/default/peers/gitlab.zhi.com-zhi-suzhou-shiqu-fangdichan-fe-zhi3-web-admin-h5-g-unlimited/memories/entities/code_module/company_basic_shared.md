# companyBasicInfoShared（实体记录）


# companyBasicInfoShared
companyBasicInfoShared.js 是 zhi2-web-admin 中用于企业备案基本信息的共享 Vue 表单辅助模块。
## 表单归一化
- normalizeCompanyBasicForm(data = {}) prioritizes administrativeArea over the legacy provinceCityArea field and sets administrativeArea to administrativeArea || provinceCityArea || undefined.
- The helper destructures provinceCityArea from the input and sets provinceCityArea to undefined in the normalized form.
## 类型与列表辅助
- isAgencyOrganType(organType) returns true only when String(organType || '').toLowerCase() equals 'agency'; isLeaseOrganType(organType) returns true only when it equals 'lease'.
- resolveShareholderListFromDetailPayload(data = {}) returns data.shareholderList ?? data.companyRecord?.shareholderList when it is an array, otherwise [].
## 表单默认值
- createCompanyBasicFormDefaults returns fields including companyRecordId, companyId, companyName, uniformSocialCreditCode, companyAlias, provinceCityArea, administrativeArea, registeredAddress, companyType, registeredAssets, foundingDate, legalPersonName, legalPersonIdType, legalPersonIdNumber, legalPersonPhone, officePhone, industryAssociation, brandId, brandName, businessTermStart, businessTermEnd, registeredRecordDept, businessScope, businessScenario, businessAddress, allowOpeningBusinessFlag, contactName, contactPhone, adminName, adminPhone, adminIdType, adminIdNumber, email, fax, businessLat, businessLng, approveState, organType, and bizState.
- In those defaults, businessScenario is a comma-separated multi-select dictionary field for company_business_scenario, and allowOpeningBusinessFlag represents whether lease opening is allowed as 0 for no and 1 for yes.
- In those defaults, adminType is '0' and isChanging is false.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "code_module",
  "name": "company_basic_shared",
  "source_extraction_id": "e89af3197010451c82e4f951e0c5fd15",
  "version": 1,
  "memory_type": "entities"
}
-->