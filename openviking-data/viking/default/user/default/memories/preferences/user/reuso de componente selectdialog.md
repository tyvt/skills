---
audit_status: valid
last_checked: 2026-11-29T18:49:54+08:00
verdict_note: FranchiseDialog.vue-12 suffix-icon="el-icon-search"、-58 SelectDialog 引入均在，描述属实。
---
- 在 `FranchiseDialog.vue` 中，店铺输入框使用 `suffix-icon="el-icon-search"` 代替手动插槽。
- 调用 `SelectDialog.open()` 选择店铺，移除内置的 `zs-select-dialog` 并保持全局注册。

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "Reuso de componente SelectDialog",
  "source_extraction_id": "a4c1b4b28e954766b9f8128b10303b6f",
  "version": 1,
  "memory_type": "preferences"
}
-->

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->