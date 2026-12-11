# 租赁合同接口 leaseContract.js
`D:/repository/苏州市区租赁一件事H5/src/api/leaseContract.js` 基于统一 `request` 封装暴露租赁合同备案接口。

## 已见接口
- 第 12 行 `save(data)` 调用 `request({ url: `${P}/save`, data })`。
- 第 32 行协作者保存调用 `request({ url: `${P}/coOwner/save`, data })`，同样走 `POST`（`request` 默认方法）。
- `P` 是接口路径前缀，可见片段未给出其具体值。

<!-- MEMORY_FIELDS
{
  "category": "代码结构",
  "name": "lease_contract_api",
  "source_extraction_id": "0fc0520eadb545daa11c89c66b3a3588",
  "version": 1,
  "memory_type": "entities"
}
-->