# Summary
On 2026-12-09, investigation traced bug7389's blocked save to zhi2-web-admin/src/views/company/companyRecordAgency/change/detail.vue:184, which applied the contactPhone regex to legalPersonPhone; the change-detail API returns that field desensitized (for example 136****5155), and the asterisk characters fail the regex. Browser reproduction was blocked because the UAT site was unreachable (connection refused, no nginx process), so diagnosis relied on code and screenshot evidence. Codebase convention in formatters/index.js:17 and maskPersonName.js:11 treats values containing * as already desensitized.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom=D:\repository\苏州市房地产监测V3; cwdSource=workingDirectory.]
=== FILE: D:\repository\苏州市房地产监测V3\zhi2-web-admin\src\views\company\companyAdmin\detail.vue (Lines 470-489 of 1092) ===
[Notice: revision=4ff2300357b2c5814b82d76bab50b1425e9fc3bcee38860a46816900ec993f59; bytes=45365.]
470 |       return this.form.companyAdminId || ''
471 |     },
472 |     rules() {
473 |       const required = (message) => ({ required: true, message, trigger: ['blur', 'change'] })
474 |       const base = {
475 |         name: [required('请输入姓名')],
476 |         idType: [required('请选择证件类型')],
477 |         idNumber: [required('请输入证件号码')],
478 |         phone: [
479 |           required('请输入联系电话'),
480 |           { pattern: this.patterns.contactPhone, message: '请输入正确的联系电话', trigger: 'blur' }
481 |         ]
482 |       }
483 |       if (this.showAgencyFields) {
484 |         base.personnelType = [required('请选择人员类型')]
485 |         base.householdAddress = [required('请输入住所')]
486 |       }
487 |       return base
488 |     },
489 |     canEditInHeader() {
[Notice: 20 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=490; omitted=603; matched=1092; failed=0.]
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom=D:\repository\苏州市房地产监测V3; cwdSource=workingDirectory.]
=== FILE: D:\repository\苏州市房地产监测V3\zhi2-web-admin\src\formatters\index.js (Lines 1-30 of 309) ===
[Notice: revision=2d217377ca2db011fc8a109bbc1c4a7ef759c0b566825b85fe645ce22ae51a13; bytes=10590.]
1 | import dayjs from 'dayjs'
2 | import patterns from '@/patterns/index.js'
3 | import store from '@/store/index.js'
4 | import { maskIdNumber } from '@/utils/maskIdNumber.js'
5 | import { maskPersonName } from '@/utils/maskPersonName.js'
6 |
7 | function formatDateCell(cellValue, pattern) {
8 |   if (cellValue == null || cellValue === '') return ''
9 |   const parsed = dayjs(cellValue)
10 |   return parsed.isValid() ? parsed.format(pattern) : String(cellValue)
11 | }
12 |
13 | /** 手机号列表展示脱敏，如 138****1234 */
14 | export function maskPhoneNumber(phone) {
15 |   const raw = String(phone ?? '').trim()
16 |   if (!raw) return raw
17 |   if (raw.includes('*')) return raw
18 |   if (raw.length < 8) return raw
19 |   return `${raw.slice(0, 3)}${'*'.repeat(raw.length - 7)}${raw.slice(-4)}`
20 | }
21 |
22 | function incrementDecimalString(numStr) {
23 |   const digits = numStr.split('')
24 |   let carry = 1
25 |   for (let i = digits.length - 1; i >= 0 && carry; i--) {
26 |     const sum = Number(digits[i]) + carry
27 |     if (sum >= 10) {
28 |       digits[i] = '0'
29 |       carry = 1
30 |     } else {
[Notice: 30 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=31; omitted=279; matched=309; failed=0.]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: Root cause confirmed: `companyRecordAgency/change/detail.vue:184` applies `contactPhone` regex to `legalPersonPhone`, but the change-detail API returns it desensitized (`136****5155`). The regex rejects `*`, blocking save. Codebase convention (`formatters/index.js:17`, `maskPersonName.js:11`) treats `*` as "already desensitized, skip".

Let me check whether I can bring up the site for the later verification gate.

<!-- MEMORY_FIELDS
{
  "event_name": "masked_phone_diagnosis",
  "goal": "Identify masked phone save failure",
  "summary": "On 2026-12-09, investigation traced bug7389's blocked save to zhi2-web-admin/src/views/company/companyRecordAgency/change/detail.vue:184, which applied the contactPhone regex to legalPersonPhone; the change-detail API returns that field desensitized (for example 136****5155), and the asterisk characters fail the regex. Browser reproduction was blocked because the UAT site was unreachable (connection refused, no nginx process), so diagnosis relied on code and screenshot evidence. Codebase convention in formatters/index.js:17 and maskPersonName.js:11 treats values containing * as already desensitized.",
  "ranges": "75-83,118-130",
  "source_extraction_id": "c7e99ea4e51d4eecbc2c6b19863c8ed3",
  "version": 1,
  "memory_type": "events"
}
-->