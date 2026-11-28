---
audit_status: valid
last_checked: 2026-11-28T18:17:02+08:00
verdict_note: modelValue 在园区物管2.0源码广泛使用，v-model-visible 无命中，与 Vue3 弹窗 v-model 约定一致。
---
- 在 2-0 项目 Vue3 迁移中，弹窗统一用 `v-model` 绑定（modelValue prop），不再使用 `v-model:visible`。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->