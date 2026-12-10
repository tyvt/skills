---
audit_status: valid
last_checked: 2026-11-28T21:52:25+08:00
verdict_note: 苏住房C 编译产物命中 verifyAndSubmitOwnerByToken(对应的 property.js 源)，业主认证拆步与统一 loading 属实。
---

- 业主认证（`property.js` 的 `verifyAndSubmitOwnerByToken`）拆分为预校验和提交两步，全流程 loading 由包装函数处理。
- 预校验失败时静默重试一次再提示；错误通过 `resolveOwnerAuthErrorMessage` 解析。
- 像 `addHouse.vue` 这样的页面必须移除重复的 loading/toast，统一依赖封装函数。


<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "owner_auth_flow",
  "source_extraction_id": "4656c42590084da4bf12a8a609364eb0",
  "version": 1,
  "memory_type": "preferences"
}
-->