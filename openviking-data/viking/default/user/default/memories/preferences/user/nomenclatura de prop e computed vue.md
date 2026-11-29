---
audit_status: invalid
last_checked: 2026-11-29T20:23:13+08:00
verdict_note: OperationBtnGroup/index.vue 仍以 businessName 同时作 prop(-71)与模板/permission 依赖，且无 effectivePermissionPrefix；记忆所称修复未落地，与现状不符。
---
- 避免在 OperationBtnGroup 中将 'businessName' 定义为 prop 同时作为计算属性，因为这会触发 Vue 的警告；使用新的计算属性 'effectivePermissionPrefix' 提供给按钮 :permission 以避免冲突。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->