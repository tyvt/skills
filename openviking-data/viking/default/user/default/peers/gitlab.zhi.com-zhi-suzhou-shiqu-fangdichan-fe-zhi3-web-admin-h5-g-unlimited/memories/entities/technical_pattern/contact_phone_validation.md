# Contact Phone Validation（记录）
Contact phone validation in zhi2-web-admin uses multiple validators and inconsistent maxlength settings across agency and developer forms.

## Agency Rules
- On 2026-12-10, `company/companyRecordAgency/change/detail.vue` computed `rules` used `contactPhoneValidator('legalPersonPhone')` for `legalPersonPhone` and `contactPhoneValidator('officePhone')` for `officePhone`; `contactPhoneValidator(field)` is defined near line 209.
- The agency phone validator shows a contact phone format error when validation fails.
- `AgencyBasicInfoForm.vue` defines both `legalPersonPhone` and `officePhone` as `v-model.trim` inputs with `maxlength="20"` and change tooltips.
- A search also found a `zs-form` rules block in `companyRecordAgency/components/AccountStateDialog.vue`.

## Developer And Detail Views
- `DeveloperBasicInfoForm.vue` line 78 defines `legalPersonPhone` as `v-model.trim` with `maxlength="20"`.
- `companyManagement/components/detail.vue` shows `legalPersonPhone` with `maxlength="11"` at both the early edit field and the later form field, with a beforeForm tooltip on the first.
- `AgencyEntryNetworkSections.vue` line 80 renders `form.legalPersonPhone` as disabled.

## Detail Rules
- In `companyManagement/components/detail.vue`, `legalPersonPhone` rules require a non-empty value and use `patterns.contactPhone` with the message "请输入正确的手机号".
- The same file's `contactPhone` field has the same required and `patterns.contactPhone` rules.
- The same detail file validates `legalPersonIdNumber` with `patterns.IDCardNumber` when `form.legalPersonIdType == '30250001'`.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "technical_pattern",
  "name": "contact_phone_validation",
  "source_extraction_id": "6baeeb1934d44fa6bb89f8377f1da37a",
  "version": 1,
  "memory_type": "entities"
}
-->