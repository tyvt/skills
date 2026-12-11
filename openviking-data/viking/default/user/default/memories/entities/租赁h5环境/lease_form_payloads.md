# 租赁合同表单载荷
`src/utils/leaseContractForm.js` 与 `propertyVerify.vue` 负责把产权信息表单转成后端载荷并推进 Story1546 租赁 H5 草稿。

## 映射配置
- 行政区域标签映射为 `ECONOMIC_INSTITUTIONS_REGION` 字典值：姑苏区=8、工业园区/苏州工业园区=9、高新区/苏州高新区=10、吴中区=6、相城区=7、吴江区=5、张家港市=1、常熟市=2、太仓市=3、昆山市=4。
- `obligeeCardType` 映射为不动产权证=0、房产证=1；默认 `idType`=1。
- 于 2026-12-11，`propertyVerify.vue` 改为行政区域未选时显示“请选择行政区域”，不再默认“姑苏区”；配置区域为“姑苏区”“工业园区”“高新区”“吴中区”，证书类型为“不动产权证”“房产证”。

## 载荷与流程
- `buildVerificationPayload` 生成字段 `administrativeArea/obligeeCardType/obligeeCardNo/propertyOwner/idType/idNumber`。
- `buildPropertyDraftSavePayload(id, identity.applicantType, form)` 另带 `currentStep='property'`、`bizState='0'`（服务端维护）。
- `resolveLeaseContractId` 从 `data.leaseContractId ?? data.id` 取合同编号。
- `propertyVerify.vue` 表单字段 `region/certType/certNo/ownerName/ownerIdNo`，产权核验调 `propertyRightVerification`，下一步跳 `/pages/leaseContract/stepHouseInfo`，暂存用 `draft.patch({currentStep:1, houseInfo:{...form}})`。


<!-- MEMORY_FIELDS
{
  "category": "租赁H5环境",
  "name": "lease_form_payloads",
  "source_extraction_id": "2c5be9a9ede2402d9325c57d43f2fa3a",
  "version": 1,
  "memory_type": "entities"
}
-->