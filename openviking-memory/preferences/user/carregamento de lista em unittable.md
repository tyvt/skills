---
audit_status: invalid
last_checked: 2026-11-29T20:23:13+08:00
verdict_note: 产品2.0/V3 中均无 unitTable 组件文件，buildingId/subTableMixins/immediate 无法定位到所述组件；关键代码不存在，无法证明有效。
---
- 从 `unitTable` 中的 `buildingId` 的 `watch` 移除 `immediate:true`；首次加载应仅使用 `subTableMixins` 的 `init()`。
- 避免由 `init()` 和 `watch(immediate:true)` 均调用该函数而引起的 `getList()` 重复调用。
- `buildingId` 的更改在初始加载后继续通过 `watch` 触发更新。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->