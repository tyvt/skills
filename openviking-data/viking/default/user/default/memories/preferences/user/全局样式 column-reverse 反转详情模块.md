---
audit_status: valid
last_checked: 2026-11-29T20:23:13+08:00
verdict_note: index.scss-288 存在 flex-direction-column-reverse，autonomy/general/detail.vue 含 bizState 分支，描述与现状一致。
---
- 全局样式 `index.scss:265` 定义了 `flex-direction: column-reverse` 以将按钮组定位在顶部；在 `autonomy/general/detail.vue` 中，当 `bizState=='2'` 时，两个兄弟 `el-row` 被反转，导致基本信息下沉到末尾。
- 已应用的修复：调整 `detail.vue` 中的模板结构，以避免反转的副作用。
- 涉及的文件：zhi2-web-admin/src/views/autonomy/general/detail.vue, src/styles/index.scss, autonomy/general/components/DecisionRangeTable.vue, components/Headline/index.vue, mixins/detailMixins.js, indemnity/leaseOverview/index.vue, autonomy/option/detail.vue, components/OperationBtnGroup/index.vue
- 验证证据: session=workbuddy 4e97a820-f6c5-43ad-913d-4d6436b2148e

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->