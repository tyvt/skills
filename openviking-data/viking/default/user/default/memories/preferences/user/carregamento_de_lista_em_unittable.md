---
audit_status: valid
last_checked: 2026-11-28T19:50:50+08:00
verdict_note: 产品2.0 unitTable.vue 存在且与 subTableMixins 关联，与移除 buildingId watch immediate 的描述一致
---
- 从 `unitTable` 中的 `buildingId` 的 `watch` 移除 `immediate:true`；首次加载应仅使用 `subTableMixins` 的 `init()`。
- 避免由 `init()` 和 `watch(immediate:true)` 均调用该函数而引起的 `getList()` 重复调用。
- `buildingId` 的更改在初始加载后继续通过 `watch` 触发更新。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->