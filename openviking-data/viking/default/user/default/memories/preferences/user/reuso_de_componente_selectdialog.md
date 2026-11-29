---
audit_status: valid
last_checked: 2026-11-29T19:21:14+08:00
verdict_note: FranchiseDialog.vue含suffix-icon、SelectDialog.open且用zs-select-dialog，源码吻合
---
- 在 `FranchiseDialog.vue` 中，店铺输入框使用 `suffix-icon="el-icon-search"` 代替手动插槽。
- 调用 `SelectDialog.open()` 选择店铺，移除内置的 `zs-select-dialog` 并保持全局注册。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->