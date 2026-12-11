# 租赁合同表单字段映射
src/utils/leaseContractForm.js 负责租赁合同备案产权核验表单、保存入参与草稿辅助函数，字段映射按 Story1546 约定执行。

## 函数与字段
- 提供 buildVerificationPayload、normalizeApplicantType、buildApplicantTypePatch、buildPropertyDraftSavePayload、resolveLeaseContractId、hasMinVerificationInput 等；合同编号转换风险详见 `contract_id_precision`。
- buildVerificationPayload 将 form.region 通过 REGION_LABEL_TO_DICT 转为 administrativeArea，将 form.certType 通过 CERT_TYPE_TO_OBLIGEE 转为 obligeeCardType，缺省为 '0'。
- 核验入参包含 trim 后的 obligeeCardNo、propertyOwner、idNumber，以及 idType=DEFAULT_ID_TYPE；申请身份有效时附加 applicantType。
- normalizeApplicantType 仅接受字符串 '1' 或 '2'，其他值返回空字符串。
- buildApplicantTypePatch 返回 leaseContractId、currentStep='property'、applicantType 和 bizState='0'。
- buildPropertyDraftSavePayload 返回 currentStep='property' 的产权暂存入参，并携带 administrativeArea 与 applicantType。
- buildLeaseSavePayload（src/utils/leaseContractForm.js:132）映射字段：leaseContractId、applicantType、signDate、leaseStartDate、leaseEndDate、leaseMouths、monthlyRent、paymentMethodPay、paymentMethodLock、leaseType、rentalArea、remark。

## 字典值
- administrativeArea：姑苏区=8、工业园区与苏州工业园区=9、高新区与苏州高新区=10、吴中区=6、相城区=7、吴江区=5、张家港市=1、常熟市=2、太仓市=3、昆山市=4。
- obligeeCardType：不动产权证=0、房产证=1；默认证件类型 DEFAULT_ID_TYPE=1。
- 暂存时 currentStep='property'、bizState='0'。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "lease_contract_mapping",
  "source_extraction_ids": [
    "08f88bb2a96d47f3bc5b621415f0b250",
    "8c1095ce0d6c4db88e9a235e11e3273c"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->