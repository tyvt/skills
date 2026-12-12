# Story1546 租赁表单字段映射
src/utils/leaseContractForm.js（共 241 行）负责 C 端产权核验表单到后端 DTO 的字段映射。

## 字典
- REGION_LABEL_TO_DICT：姑苏区=8、工业园区=9、高新区=10、吴中区=6、相城区=7、吴江区=5、张家港市=1、常熟市=2、太仓市=3、昆山市=4、苏州工业园区=9、苏州高新区=10。
- CERT_TYPE_TO_OBLIGEE：不动产权证=0、房产证=1；DEFAULT_ID_TYPE='1'，ID_TYPE_LABEL（第177行）把 1 映射为「居民身份证」。
- 文件注释标明 administrativeArea 对应 ECONOMIC_INSTITUTIONS_REGION 字典值，obligeeCardType 的 0 为不动产证、1 为房产证。
- 行锚点：REGION_LABEL_TO_DICT:6-19、CERT_TYPE_TO_OBLIGEE:21-24、buildVerificationPayload:50-62、dictAreaLabel/DICT_TO_REGION_LABEL:99-106；后者被 useLeaseContractDetail.js:31、stepHouseInfo.vue:205 用于「字典值→中文」回显。
- 改接字典时需定 label→dictValue 策略：直接用字典 value 或保留 label 兼容层。

## 映射函数
- buildVerificationPayload(form[, applicantType]) 将 form.region 经 REGION_LABEL_TO_DICT 转为 administrativeArea，将 form.certType 经 CERT_TYPE_TO_OBLIGEE 转为 obligeeCardType，缺省为 '0'；核验入参含 trim 后的 obligeeCardNo、propertyOwner、idNumber、idType=DEFAULT_ID_TYPE，申请身份有效时附加 applicantType。
- normalizeApplicantType 仅接受字符串 '1' 或 '2'，其他值返回空字符串。
- buildPropertyDraftSavePayload(leaseContractId, applicantIdentity, form)：在核验字段外（含 administrativeArea）附加 currentStep='property'、applicantIdentity、bizState='0'。
- buildApplicantTypePatch 返回 leaseContractId、currentStep='property'、applicantType、bizState='0'。
- resolveLeaseContractId(data) 对 number/string 经 normalizeIdString 转成 trim 后的字符串，否则从 data.leaseContractId ?? data.id 提取并同样规范化，null/空返回 null；ID 统一以字符串承载、禁止 Number() 转换，避免 19 位 Long 雪花 ID 精度丢失；contractIdPayload(leaseContractId) 在 id 为有限数字时返回 { id }，否则返回 null。

## 工具函数
- hasMinVerificationInput(form) 要求 region、certNo、ownerIdNo 均非空。
- dictAreaLabel(dictValue) 反查区域名，过滤苏州前缀键；空值返回空串，否则返回标签或原值字符串。
- formatDate(value)/formatDateTime(value) 把值格式化为 YYYY-MM-DD（toISOString 截取），解析失败回退 String(value).slice(0,10)。
- parsePayType(label) 用 `/^付(\d+)个月\s*·\s*押(\d+)个月/` 解析 paymentMethodPay、paymentMethodLock，缺省 { paymentMethodPay:'3', paymentMethodLock:'1' }。
- mapLeaseTypeToDict(label)：LEASE_TYPE_UI_TO_DICT 整租='0'、合租='1'，缺省 '0'。

## 租赁信息
- buildLeaseSavePayload(leaseContractId, applicantType, leaseForm) 映射 leaseContractId、applicantType、signDate、leaseStartDate、leaseEndDate、leaseMouths、monthlyRent、paymentMethodPay、paymentMethodLock、leaseType、rentalArea、remark 到 /save。

<!-- MEMORY_FIELDS
{
  "category": "codebase",
  "name": "lease_contract_mapping",
  "source_extraction_id": "76d82e4b9a4b404a81f96ee029d87f36",
  "peer_id": "D--repository----------H5",
  "version": 6,
  "memory_type": "entities"
}
-->