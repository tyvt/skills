---
audit_status: valid
last_checked: 2026-11-28T10:56:24+08:00
verdict_note: 苏州市房地产监测V3 FranchiseDialog.vue 实存 suffix-icon/el-icon-search 与 SelectDialog.open，selectdialog 复用描述属实。
---
- 在 `FranchiseDialog.vue` 中，店铺输入框使用 `suffix-icon="el-icon-search"` 代替手动插槽。
- 调用 `SelectDialog.open()` 选择店铺，移除内置的 `zs-select-dialog` 并保持全局注册。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->