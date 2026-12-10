---
audit_status: valid
last_checked: 2026-11-26T17:48:04+08:00
verdict_note: VALID；zs-pagination/v-model-page/-page.sync 迁移语法在真实代码命中。
---

- 分页回弹的根本原因：`zs-pagination` 已迁移到 `v-model:current-page`，但许多页面仍使用旧的 `:page.sync`/`:limit.sync` 语法，导致分页回弹。
- 首选修复：在 `zhi2-web-admin/src` 下用正则全局替换 `:page.sync=` 为 `v-model:page=`、`:limit.sync=` 为 `v-model:limit=`，并将 `zs-select` 的 `:value.sync` 迁移为 `v-model:value`。
- 验证：提取的 source=cursor session=73a5ecd2-f9fb-443b-b4b0-8e8521acce74
- 文件：property/complex/index.vue，`@zhi2-web-admin/src/components/zs-pagination/zs-pagination.vue`


<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "pagination_sync_migration",
  "source_extraction_id": "cf9b1ad66f7d46ee805e752b86cc78ab",
  "version": 1,
  "memory_type": "preferences"
}
-->