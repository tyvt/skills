---
audit_status: valid
last_checked: 2026-11-28T23:26:25+08:00
verdict_note: 小程序 portal-user.js 命中 refreshPortalProfile/mergeCtUserIdentityHouseIntoPortalUser/devRefreshPortalHouseIfEmpty。
---

- 偏好让 house 接口链式调用 refreshPortalProfile，而不是仅在 develop 中调用 devRefreshPortalHouseIfEmpty
- 接受 extractPropertyPageRows 和 isPropertyApiSuccess 支持 res.data 为数组，以避免解析失败
- 使用 mergeCtUserIdentityHouseIntoPortalUser 调用 property/ctUserIdentity/pageByToken，将房产数据串联进 portal user


<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "house_data_chain",
  "source_extraction_id": "71711547f6984c3c811af6b30fdf76a0",
  "version": 1,
  "memory_type": "preferences"
}
-->