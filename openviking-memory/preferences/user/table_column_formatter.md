---
audit_status: valid
last_checked: 2026-11-29T12:16:04+08:00
verdict_note: 产品2.0 mixins/area.js 提供 subdistrictFormatter/communityFormatter，多列表页使用，格式化约定与代码一致。
---

- `common` store 预加载 `subdistrictList` 和 `communityList`；`formatters/index.js` 提供 `subdistrictFormatter` 和 `communityFormatter`，用于根据编码解析显示名称。
- 当未设置显式 formatter 时，`zs-table-column.vue` 会为 `subdistrict`/`subdistrictCode`/`community`/`communityCode` 列自动应用这些 formatter，覆盖列表页和 `SelectDialog`。
- 避免为街道/社区编码列在每个页面手动配置 formatter。


<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "table_column_formatter",
  "source_extraction_id": "af94b58d979143c19a16f0e09c99abc7",
  "version": 2,
  "memory_type": "preferences"
}
-->