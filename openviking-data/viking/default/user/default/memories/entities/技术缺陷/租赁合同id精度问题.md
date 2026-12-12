# 租赁合同ID精度丢失问题
苏州市区租赁一件事 H5 中 leaseContractId 经 Number() 转换造成长整数 ID 精度丢失的缺陷定位与 ID 流排查。

## 缺陷根因
- 路由参数中的 leaseContractId 是字符串长整数，经 `contractIdPayload` 的 `Number(id)` 转换后被 JS 精度破坏，示例结果 `{id: 2130823810067054600}`。
- 精度丢失来源为 `src/utils/leaseContractForm.js` 中 `contractIdPayload`（约第 31-36 行）及第 106 行的两处显式 `Number()` ID 转换。
- 修复方向：leaseContractId 全程按字符串透传，不做 Number 转换。

## 受影响 ID 流
- 通过路由参数传 ID 的位置：`composables/useLeaseContractDetail.js`（options?.id）、`pages/leaseContract/certificate.vue`（contractIdPayload(options?.id)）、`index.vue`、`repeatRecord.vue`（sourceId 存 options.id）。
- 使用 draft.leaseContractId 的位置：`stepHouseInfo.vue`（contractIdPayload(draft.leaseContractId)）、`stepAnnex.vue`（submit({ id: draft.leaseContractId })）、`addPersonInfo.vue`（mapPersonalPartyAddPayload(draft.leaseContractId, ...)）。
- `stores/attachment.js` 的 `toIds()` 取 `f.id || f.uuid`，附件 ID 同样需按字符串处理。

## 修复与验证
- 2026-12-11 经 HAR 实测验证通过：detail 请求 payload 从 `{id:2130823810067054600}`（Number，精度丢失）变为 `{"id":"2130823810067054600"}`（字符串，无精度丢失）。
- 修复实现：`src/utils/leaseContractForm.js` 新增 `normalizeIdString` 统一按字符串承载 ID，`resolveLeaseContractId` 改用它，禁止 Number() 转换。
- 静态构建 `build:h5` 退出码 0；后端返回 400 因使用截图中已舍入的测试 ID、非真实记录，不影响 payload 类型修复结论。

## 关联记录
- 请求封装见 `租赁合同请求封装`，项目与环境背景见 `story1546_lease_h5`。

<!-- MEMORY_FIELDS
{
  "category": "技术缺陷",
  "name": "租赁合同ID精度问题",
  "source_extraction_id": "1f689d2253194eb1a227418fa0a36be6",
  "version": 2,
  "memory_type": "entities"
}
-->