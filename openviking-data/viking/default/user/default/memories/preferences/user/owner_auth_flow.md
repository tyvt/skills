---
audit_status: valid
last_checked: 2026-11-28T21:52:25+08:00
verdict_note: 苏住房C 编译产物命中 verifyAndSubmitOwnerByToken(对应的 property.js 源)，业主认证拆步与统一 loading 属实。
---
- Owner authentication (`property.js` `verifyAndSubmitOwnerByToken`) is split into pre-verify and submit steps with full-process loading handled by the wrapper.
- On pre-verify failure, silently retry once then show prompt; errors are parsed via `resolveOwnerAuthErrorMessage`.
- Pages like `addHouse.vue` must remove duplicate loading/toast and rely on the encapsulated function uniformly.

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "owner_auth_flow",
  "source_extraction_id": "4656c42590084da4bf12a8a609364eb0",
  "version": 1,
  "memory_type": "preferences"
}
-->