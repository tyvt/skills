---
audit_status: valid
last_checked: 2026-11-27T04:14:03+08:00
verdict_note: businessScope/businessItemTable广泛命中(含多个zhi2-web-admin)，详情由DetailTemplate渲染的约定与代码一致。
---

- 详情页经营范围必须由 DetailTemplate 渲染；勿用 `zs-textarea` 替换，否则会破坏双列纯文本布局。
- `AgencyEntryNetworkSections.vue` 应删除 `zs-textarea` 块，让 `basicInfo` 返回包含经营范围的 `items`。
- `agencyBasicInfoContent.js` 应移除 `omitBusinessScopeDetailItems` 函数。


<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "business_scope_render",
  "source_extraction_id": "c897409ca5db4fc997b9baffac0093bb",
  "version": 1,
  "memory_type": "preferences"
}
-->