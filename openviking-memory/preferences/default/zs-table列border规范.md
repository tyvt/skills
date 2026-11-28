---
audit_status: valid
last_checked: 2026-11-28T05:48:14+08:00
verdict_note: 偏好规范：voteTable.vue 存在(产品2.0 maintenance)，zs-table-column 组件存在，border 规范描述与现状一致
---
- `maintenance` 目录下所有 `<zs-table-column>` 的 `:border="border"` 需移除
- `<zs-table>` 上的 `:border="border"` 保留
- 示例文件 `voteTable.vue` 已应用此规则并通过 lint

<!-- MEMORY_FIELDS
{
  "user": "default",
  "topic": "zs-table列border规范",
  "source_extraction_id": "1b00b3b68d274fa1adfaf22891771f0a",
  "version": 1,
  "memory_type": "preferences"
}
-->