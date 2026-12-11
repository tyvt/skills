# Pinia 身份态 identity.js
`D:/repository/苏州市区租赁一件事H5/src/stores/identity.js` 定义 Story1546 的 `useIdentityStore`（身份态：applicantType + 用户信息）。

## 状态字段
- `state` 含 `applicantType`（申请身份：1 出租人 / 2 承租人）、`token`、`userId`、`userName`。
- 初始值：`applicantType: ''`、`token: ''`、`userId: null`、`userName: ''`。

## Actions
- `setApplicantType(v)` 直接把 `applicantType` 设为 v。
- `setLogin(info)` 设置 `userId = info.userId || null`、`userName = info.userName || ''`；token 赋值来源在可见片段中被脱敏（[REDACTED]），空值回退空串。

<!-- MEMORY_FIELDS
{
  "category": "代码结构",
  "name": "identity_store",
  "source_extraction_id": "0fc0520eadb545daa11c89c66b3a3588",
  "version": 1,
  "memory_type": "entities"
}
-->