# Agency Phone Validation
The zhi3 agency record change form validates legal-person and office phone fields with a reusable contact-phone validator that preserves unchanged backend masked values.

## Rule Binding
- In `zhi2-web-admin/src/views/company/companyRecordAgency/change/detail.vue`, `legalPersonPhone` has a required rule with message `法定代表人联系电话不能为空` and `contactPhoneValidator('legalPersonPhone')` on blur.
- `adminPhone` has only the required message `管理员联系电话不能为空`; `officePhone` uses `contactPhoneValidator('officePhone')` on blur.
- Required rules cover `legalPersonName`, `legalPersonIdType`, `legalPersonIdNumber`, `adminName`, `adminIdType`, `adminIdNumber`, and `registeredAssets`; non-lease organizations also require `brandId` and `businessAddress`.

## Validator Behavior
- `contactPhoneValidator(field)` skips format validation when `value === this.originForm[field] || value === this.beforeForm[field]`, so unchanged API values including backend masked values such as `136****5155` pass.
- Empty values are accepted by the validator so the required rule handles them.
- Changed nonempty values are tested with `this.patterns.contactPhone`; failures call `new Error('请输入正确的联系电话')`.
- `validateDetailRequiredParams()` returns true when `formMode === 'add'` only if `sourceCompanyRecordId` is truthy, otherwise it requires `companyRecordChangeId`.
- Created add-form mode calls `loadSourceRecord()`.

## Current Form Evidence
- On 2026-12-09, agent-browser session `zentao7389-cc910e265cf3` was on `http://localhost:8103/#/jjjg/agencyRecordChange/add?formMode=add&backUrl=%2Fjjjg%2FagencyRecordChange&id=2101482338589515778`.
- The phone inputs showed `请输入联系电话` with value `13771896542` and `请输入公司联系电话` empty; Vue form data for `AgencyRecordChangeDetail` had `legalPersonPhone: "13771896542"` and `officePhone: ""`.
- The inspected source file revision was `55cb095684924bef8359c429bf61afafd91e2bce5dfcc42a5fae4ad21e40a840` with 370 total lines; lines 178-232 were read.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "tech_pattern",
  "name": "agency_phone_validation",
  "source_extraction_id": "d53ec662b8af461cbd2021ca570f1921",
  "version": 1,
  "memory_type": "entities"
}
-->