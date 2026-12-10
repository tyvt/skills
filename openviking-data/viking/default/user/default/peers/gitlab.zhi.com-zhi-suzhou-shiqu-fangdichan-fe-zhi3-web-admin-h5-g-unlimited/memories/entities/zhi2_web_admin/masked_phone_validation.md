# Masked Phone Validation Fix（记录）
Fixed frontend validation so backend-returned masked phone values pass unchanged while invalid numbers are still rejected.

## Problem
- The agency change detail page rejected masked phone values such as `137****6542` because pattern-based validation treats `*` as invalid.
- Validation should skip format checks when the value exactly matches the loaded original (`originForm`/`beforeForm`), but the old rule did not handle this branch reliably.

## Fix
- Replaced the phone field's `pattern` validation rule with a field-specific `validator` that skips format checking when the value is unchanged from the loaded original.
- Changed file: `zhi2-web-admin/src/views/company/companyRecordAgency/change/detail.vue`.

## Verification
- On 2026-12-09, real-machine testing confirmed masked value `137****6542` produced no validation error on blur, while illegal numbers still showed the required error message.
- Saving returned backend error "请求参数格式错误或类型不匹配" for both the masked value and the genuine full phone `13771896542`, proving the error was a UAT data-completeness issue unrelated to phone validation.
- Project: 苏州市房地产监测V3 (zhi2-web-admin).

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "zhi2_web_admin",
  "name": "masked_phone_validation",
  "source_extraction_id": "ecc4ee98c0d740969db786682c002479",
  "version": 1,
  "memory_type": "entities"
}
-->