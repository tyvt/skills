# 租赁合同合同编号精度问题
src/utils/leaseContractForm.js 中合同编号转 Number 的实现会导致长备案单号精度丢失。

## 问题
- contractIdPayload（src/utils/leaseContractForm.js:105-108）实现为 `const id = Number(leaseContractId); return Number.isFinite(id) ? { id } : null`，把备案单号转成 Number 导致精度丢失，截图中 id 变为 2130823810067054600。
- 该精度丢失是详情、证书、房源页请求失败的确切疑因。
- resolveLeaseContractId（src/utils/leaseContractForm.js:28-38）同样用 Number(...) 转换 leaseContractId/id，存在同类精度丢失风险。

## 调用点
- contractIdPayload 调用点：useLeaseContractDetail.js:45、pages/leaseContract/certificate.vue:20、pages/leaseContract/stepHouseInfo.vue:33。
- resolveLeaseContractId 调用点：pages/leaseContract/propertyVerify.vue:50、69。
- 另有多处直接透传 draft.leaseContractId：addPersonInfo、stepAnnex、stepLeaser、stepTenantry、index.vue。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "contract_id_precision",
  "source_extraction_id": "8c1095ce0d6c4db88e9a235e11e3273c",
  "version": 1,
  "memory_type": "entities"
}
-->