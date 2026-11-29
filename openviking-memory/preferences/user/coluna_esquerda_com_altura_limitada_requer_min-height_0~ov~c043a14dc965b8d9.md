---
audit_status: valid
last_checked: 2026-11-29T17:27:07+08:00
verdict_note: 产品2.0 selectRangeDialog.vue 实见 .sort-left 及 min-height-0/overflow-y-auto 弹性滚动结构，属实
---
- 在弹性布局中，左侧列 `.sort-left` 定义 `max-height: min(560px, calc(72vh - 160px))` 和 `min-height: 0`。
- 子元素 `.sort-left-body` 定义 `min-height: 0`、`overflow-y: auto`、`overflow-x: hidden`，以便在内容超出时启用滚动。
- 验证证据: cursor session=3fda1aa5-47de-48e9-8ced-e2755c0ecb88; 涉及文件: d:/repository/产品2.0/zhi2-web-admin/src/views/system/message/components/selectRangeDialog.vue, d:/repository/产品2.0/zhi2-web-admin/src/views/system/message/components/deptTree.vue

## 验证与归属
- 所属项目：产品2.0
- 验证证据：extracted source=cursor project=产品2.0
- 来源会话：3fda1aa5-47de-48e9-8ced-e2755c0ecb88

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->