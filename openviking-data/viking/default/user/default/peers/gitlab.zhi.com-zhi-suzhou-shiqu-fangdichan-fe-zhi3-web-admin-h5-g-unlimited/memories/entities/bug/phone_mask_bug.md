# Agency Phone Mask Validation Bug（记录）
This bug covers masked phone numbers failing format validation during agency account changes.

## Symptoms And Evidence
- The active work log used the build log name `bug7389-build.log` for this agency account-change phone validation bug.
- The bug report step said that, during an agency account change, the contact phone number was not modified but saving still validated the masked phone number as a format error.
- The reported save error was "请输入正确的联系电话" ("Please enter a correct contact number").
- The user-stated root-cause comment had id `107694` and was dated 2026-12-09.
- The relevant fix file in the current work was `src/views/toB/agencyRecord/detail.vue`.

## Technical Root Cause
- `companyRecordAgency/change/detail.vue` validates `legalPersonPhone` and similar `officePhone` fields with the `patterns.contactPhone` regex.
- Interface-returned masked phone values such as `136****5155` contain `*`, so the regex inevitably marks them invalid.
- `originForm` is initialized in `src/mixins/form.js` as cached original form values.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "bug",
  "name": "phone_mask_bug",
  "source_extraction_id": "731bf389ddac4df88fb4e5d6f9351370",
  "version": 1,
  "memory_type": "entities"
}
-->