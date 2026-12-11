# Summary
2026-12-11 用户报告 propertyVerify.vue 与 leaseContractForm.js 已更新，使租赁合同备案产权核验和暂存 payload 携带 applicantType，normalizeApplicantType 仅接受 1 或 2。
# 2026-12-11 (Friday) ChatLog:
**user [peer=D--repository----------H5]**: <path>D:\repository\苏州市区租赁一件事H5\src\utils\leaseContractForm.js</path>
<type>file</type>
<content>
38: }
39:
40: export function buildVerificationPayload(form, applicantType) {
41:   const administrativeArea = REGION_LABEL_TO_DICT[form.region]
42:   const obligeeCardType = CERT_TYPE_TO_OBLIGEE[form.certType] ?? '0'
43:   const t = normalizeApplicantType(applicantType)
44:   return {
45:     administrativeArea,
46:     obligeeCardType,
47:     obligeeCardNo: (form.certNo || '').trim(),
48:     propertyOwner: (form.ownerName || '').trim(),
49:     idType: DEFAULT_ID_TYPE,
50:     idNumber: (form.ownerIdNo || '').trim(),
51:     ...(t ? { applicantType: t } : {})
52:   }
53: }
54:
55: function normalizeApplicantType(applicantType) {
56:   const v = applicantType == null ? '' : String(applicantType).trim()
57:   if (v === '2') return '2'
58:   if (v === '1') return '1'
59:   return ''
60: }
61:
62: /** 产权核验后补写申请身份（与 /mine 列表 applicantType 一致） */
63: export function buildApplicantTypePatch(leaseContractId, applicantType) {
64:   const t = normalizeApplicantType(applicantType)
65:   if (!t) return null
66:   return {
67:     leaseContractId,
68:     currentStep: 'property',
69:     applicantType: t,
70:     bizState: '0'
71:   }
72: }
73:
74: /** 产权核验步暂存：currentStep=property，bizState=0 由服务端维护 */
75: export function buildPropertyDraftSavePayload(leaseContractId, applicantType, form) {
76:   const verify = buildVerificationPayload(form)
77:   const t = normalizeApplicantType(applicantType)
78:   return {
79:     leaseContractId,
80:     currentStep: 'property',
81:     ...(t ? { applicantType: t } : {}),
82:     administrativeArea: verify.administrativeArea,

(Showing lines 38-82 of 237. Use offset=83 to continue.)
</content>
**user [peer=D--repository----------H5]**: The file D:\repository\苏州市区租赁一件事H5\src\pages\leaseContract\propertyVerify.vue has been updated successfully.
**user [peer=D--repository----------H5]**: The file D:\repository\苏州市区租赁一件事H5\src\pages\leaseContract\propertyVerify.vue has been updated successfully.
**assistant [peer=D--repository----------H5]**: 正在修复 `buildPropertyDraftSavePayload` 的传参，并在后端 `save` 与 `CendMineItemVo` 中落库 `applicantType`。
**user [peer=D--repository----------H5]**: The file D:\repository\苏州市区租赁一件事H5\src\utils\leaseContractForm.js has been updated successfully.
**user [peer=D--repository----------H5]**: The file D:\repository\苏州市区租赁一件事H5\src\utils\leaseContractForm.js has been updated successfully.
**user [peer=D--repository----------H5]**: The file D:\repository\苏州市区租赁一件事H5\src\utils\leaseContractForm.js has been updated successfully.

<!-- MEMORY_FIELDS
{
  "event_name": "C端申请身份入参补齐",
  "goal": "补齐前端入参",
  "summary": "2026-12-11 用户报告 propertyVerify.vue 与 leaseContractForm.js 已更新，使租赁合同备案产权核验和暂存 payload 携带 applicantType，normalizeApplicantType 仅接受 1 或 2。",
  "ranges": "90-109",
  "source_extraction_id": "111d9d87089343af91d284808e12f76e",
  "version": 1,
  "memory_type": "events"
}
-->