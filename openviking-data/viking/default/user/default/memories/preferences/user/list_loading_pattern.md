---
audit_status: valid
last_checked: 2026-11-26T19:42:23+08:00
verdict_note: 真实代码中存在 serachPoi（苏住房C newHouse/detail.vue）、onCategoryChange、clearBefore（无锡市区 facility/index.vue），加载态约定有据。
---

- 切换列表分类时，在 `onCategoryChange` 中先清空列表数据（如 `facilityList`），再设置 `listLoading=true`；请求完成后再写回列表，避免闪现旧数据。
- 当 `listLoading` 为 true 时，只渲染加载组件（如 `<uni-load-more status="loading" />`），而不渲染列表内容。
- 首次 `onLoad` 时，也通过加载态调用数据请求（如 `serachPoi(..., { clearBefore: false })`），避免出现空白屏。
- 移除未使用的冗余代码，例如 `nextTick` 和 `onShow`。


<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "list_loading_pattern",
  "source_extraction_id": "fc3fb9aab39b4ba985bc6fe4fdd46249",
  "version": 1,
  "memory_type": "preferences"
}
-->