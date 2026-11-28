---
audit_status: invalid
last_checked: 2026-11-28T20:56:54+08:00
verdict_note: 描述的解法 effectivePermissionPrefix 全仓现网代码为 0，仅见于迁移归档；OperationBtnGroup 存在但宣称的新计算属性未落地。
---
- 避免在 OperationBtnGroup 中将 'businessName' 定义为 prop 同时作为计算属性，因为这会触发 Vue 的警告；使用新的计算属性 'effectivePermissionPrefix' 提供给按钮 :permission 以避免冲突。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->