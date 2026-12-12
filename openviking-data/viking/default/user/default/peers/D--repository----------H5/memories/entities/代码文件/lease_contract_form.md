# 租赁合同表单工具 leaseContractForm.js
src/utils/leaseContractForm.js 负责 C 端产权核验表单到后端 DTO 的字段映射（Story1546）。

## 字段映射
- 注释说明：`administrativeArea` 取 ECONOMIC_INSTITUTIONS_REGION 字典 dictValue；`obligeeCardType` 为 0 不动产证 / 1 房产证。
- `REGION_LABEL_TO_DICT`：姑苏区=8、工业园区=9、高新区=10、吴中区=6、相城区=7、吴江区=5、张家港市=1、常熟市=2、太仓市=3、昆山市=4、苏州工业园区=9、苏州高新区=10。
- `CERT_TYPE_TO_OBLIGEE`：不动产权证=0、房产证=1；`DEFAULT_ID_TYPE` = '1'。
- `buildVerificationPayload(form, applicantType)` 返回 administrativeArea、obligeeCardType、obligeeCardNo(form.certNo trim)、propertyOwner(form.ownerName trim)、idType、idNumber(form.ownerIdNo trim)，applicantType 有效时才附带该字段。
- `normalizeApplicantType` 只接受 '1' 或 '2'，其余返回空字符串。
- `hasMinVerificationInput` 要求 region、certNo、ownerIdNo 均非空；`DICT_TO_REGION_LABEL` 由映射反推并过滤以「苏州」开头的键。

## ID 与编号处理
- `normalizeIdString` 将值转 String 后 trim，null/空返回 null；注释强调 ID 统一用字符串承载、禁止 Number() 转换，避免 19 位 Long 雪花 ID 精度丢失。
- `resolveLeaseContractId(data)` 对 number/string 直接规范化，否则从 `data.leaseContractId ?? data.id` 提取。

<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "代码文件",
  "name": "lease_contract_form",
  "source_extraction_id": "9160aad77e854404b0fa044966d4500f",
  "version": 1,
  "memory_type": "entities"
}
-->