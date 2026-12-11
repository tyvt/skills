# 租赁表单映射工具
记录 `src/utils/leaseContractForm.js` 在 2026-12-11 中用于 C 端产权核验表单到后端 DTO 的字段映射与辅助函数。

## 字典映射
- 文件注释标明 Story1546：`administrativeArea` 使用 `ECONOMIC_INSTITUTIONS_REGION` 字典值，`obligeeCardType` 为 `0` 不动产证、`1` 房产证。
- 区域标签映射：姑苏区 `8`、工业园区 `9`、高新区 `10`、吴中区 `6`、相城区 `7`、吴江区 `5`、张家港市 `1`、常熟市 `2`、太仓市 `3`、昆山市 `4`、苏州工业园区 `9`、苏州高新区 `10`。
- 证书类型映射为“不动产权证”→`0`、“房产证”→`1`；`DEFAULT_ID_TYPE` 为 `'1'`。

## 字段构建
- `buildVerificationPayload(form)` 生成 `administrativeArea`、`obligeeCardType`、`obligeeCardNo`、`propertyOwner`、`idType` 和 `idNumber`，其中编号、产权人姓名和身份证号均做 trim。
- `buildPropertyDraftSavePayload(leaseContractId, applicantIdentity, form)` 返回上述核验字段，并加入 `leaseContractId`、`currentStep:'property'`、`applicantIdentity || undefined` 与 `bizState:'0'`。
- `hasMinVerificationInput(form)` 只要求 `form.region`、trim 后的 `form.certNo` 和 trim 后的 `form.ownerIdNo` 均存在。

## ID 解析
- `resolveLeaseContractId(data)` 对 `null` 返回 `null`；数字或字符串转为有限数字，否则返回 `null`。
- 对象输入优先取 `data.leaseContractId ?? data.id`，取不到或不能转为有限数字时返回 `null`。

<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "技术模式",
  "name": "lease_form_map",
  "source_extraction_id": "a78da96f16394614ac947aea1eee40fe",
  "version": 1,
  "memory_type": "entities"
}
-->