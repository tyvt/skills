---
audit_status: valid
last_checked: 2026-11-29T09:16:18+08:00
verdict_note: searchFormVisibility.js 已删(0)，zs-search-form.vue 在多仓保留，列表页自行 formItems 控制，与描述一致
---
- 公共组件 `zs-search-form.vue` 还原，`searchFormVisibility.js` 删除。
- 列表页在各自 `formItems` 计算属性中根据 `$store.state.user.terminalType` 过滤标签如企业名称，避免共享黑盒。
- 适用于约60个列表页的搜索表单字段显隐控制。

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "list_search_filter",
  "source_extraction_id": "d1feece445ef4148b81c08e9d8a871a2",
  "version": 1,
  "memory_type": "preferences"
}
-->