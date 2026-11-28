---
audit_status: invalid
last_checked: 2026-11-29T00:44:58+08:00
verdict_note: businessName确为OperationBtnGroup prop，但effectivePermissionPrefix/permissionPrefix在源码不存在（仅见记忆存档），具体修复无法证实
---
- Vue 组件中 computed 属性不可与 prop 同名，否则触发 Vue warn，须重命名
- OperationBtnGroup 内 businessName 为 prop，新增 effectivePermissionPrefix 计算属性及 permissionPrefix 等 props，按钮 :permission 改用 effectivePermissionPrefix，接口提交仍传 businessName prop

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->