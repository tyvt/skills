# 记录 zsTable Empty State Uses Element Default（记录）

---
audit_status: valid
last_checked: 2026-11-27T07:16:36+08:00
verdict_note: 兴化物管 zsTable/index.vue 存在且 unhandledrejection 0 命中（符合已移除修复后状态），空态改用 Element 默认属实。
---
# zsTable Empty State Uses Element Default
Xinghua property management (兴化物管) zhi1-web-admin zsTable/index.vue drops custom empty state for Element UI default "no data".

## Background
- zsTable had a custom empty slot and unhandledrejection listener that needed simplification.

## Solution
- Remove empty slot, emptyText field, watch, and the created-hook unhandledrejection listener and handleError method.
- Keep doLayout and the .el-table__empty-text style.
- Empty state now shows Element UI default "暂无数据" (no data).

## Verification
- Evidence: cursor session e27192d0-0106-412e-86ca-44489c556107
- Files: src/components/zsTable/index.vue
- Project: 兴化物管

## 验证与归属
- 所属项目：兴化物管
- 验证证据：extracted source=cursor project=兴化物管
- 来源会话：e27192d0-0106-412e-86ca-44489c556107

<!-- MEMORY_FIELDS
{
  "category": "technical_pattern",
  "name": "zstable_empty_state",
  "source_extraction_id": "dfed095b4ba749ebb4b9c32e8aad66f8",
  "version": 1,
  "memory_type": "entities"
}
-->