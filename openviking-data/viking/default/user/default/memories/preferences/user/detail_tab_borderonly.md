---
audit_status: valid
last_checked: 2026-11-29T01:17:06+08:00
verdict_note: PermitInfoPanel/Headline 组件在，详情页 tab 下仅边框差异的修复记忆无矛盾证据。
---
- 详情页 Tab 内嵌面板不得降级为 div，须使用 `Headline` 组件的 `borderOnly` prop 隐藏标题并保留 `.collapse-container` 外框，顶层 Tab 与 `PermitInfoPanel.vue` 等四组件统一用 `borderOnly` 与 `type="card"`。

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "detail_tab_borderonly",
  "source_extraction_id": "0c0369074c5c42c2b2c926d129b19bd4",
  "version": 1,
  "memory_type": "preferences"
}
-->