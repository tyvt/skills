---
audit_status: invalid
last_checked: 2026-11-29T18:43:55+08:00
verdict_note: selectRangeDialog.vue 的 .sort-left max-height 为 none，无 min(560px)/72vh；deptTree.vue 无 sort-left，CSS 数值与描述不符。
---
- 在弹性布局中，左侧列 `.sort-left` 应设置 `max-height: min(560px, calc(72vh - 160px))` 和 `min-height: 0`
- 子元素 `.sort-left-body` 应具有 `min-height: 0`、`overflow-y: auto`、`overflow-x: hidden`，以便在超出时滚动
- 应用于 `selectRangeDialog.vue` 和 `deptTree.vue`（光标会话 `3fda1aa5-47de-48e9-8ced-e2755c0ecb88`）

## 验证与归属
- 所属项目：产品2.0
- 验证证据：extracted source=cursor project=产品2.0
- 来源会话：3fda1aa5-47de-48e9-8ced-e2755c0ecb88


<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "Coluna esquerda com scroll limitado",
  "source_extraction_id": "dff9b0dfa14544cfa914d2f988a5f039",
  "version": 1,
  "memory_type": "preferences"
}
-->


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->