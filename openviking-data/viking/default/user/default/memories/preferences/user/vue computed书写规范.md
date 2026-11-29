---
audit_status: valid
last_checked: 2026-11-29T20:23:13+08:00
verdict_note: 合理编码规范偏好（单一 computed 对象避免键覆盖），无幻觉/测试垃圾/隐私违规。
---
- 在 Vue 组件中应只保留一个 `computed: { ... }` 对象，多个计算属性在其中并列书写，避免重复键覆盖导致属性丢失。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->