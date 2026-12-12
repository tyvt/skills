# 租赁合同 C 端接口层与 Mock 状态
`src/api/leaseContract.js` 定义 Story1546 3.1–3.11 的 C 端租赁备案接口，统一使用 `request` 封装，前缀 `/leaseContract/c`，数据按登录态隔离、前端不传 userId（2026-12-11 查证）。

## 导出接口
- 基础接口：`loginByTicket`（`/user/loginByTicket`）、`propertyRightVerification`、`verificationInfo`、`save`、`detail`、`mine`、`submit`、`certificate`、`extensionSave`。
- `lessee` 提供 list/add/update/delete；`lessor` 提供 list/add/update/delete；`coOwner` 提供 save/list，均挂在 `/leaseContract/c` 下。
- API 文件本身全部是真实 `request` 调用，未包含 Mock 分支。

## 残留 Mock
- 页面层仍有 `Promise.resolve` 占位：`propertyVerify.vue:43` 返回 `draft.leaseContractId`，`:59` 为 `patch ? saveLeaseContract(patch) : Promise.resolve()`，`:71` 为 `id ? persistApplicantTypeIfNeeded(id) : Promise.resolve()`。
- `stepLeaser.vue:47` 存在 `Promise.resolve(draft.leaseContractId ? persistLease() : null)` 占位。


<!-- MEMORY_FIELDS
{
  "category": "前端接口",
  "name": "lease_contract_api",
  "source_extraction_id": "5cac0f65c2a74e08a3a8601c00fb7e52",
  "version": 1,
  "memory_type": "entities"
}
-->