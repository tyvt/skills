---
audit_status: valid
last_checked: 2026-11-29T05:46:18+08:00
verdict_note: styles/index.scss 命中 map-append/min-width-96px/inline-flex，append样式规范属实
---
- `zs-form` 中 `map-append` 在三列栅格里较窄时，append 区域需设最小宽度避免图标与文字挤压
- `zhi2-web-admin/src/styles/index.scss` 中 `map-append` 的 append：`min-width: 96px`
- 内层 `div` 使用 `inline-flex` + 适当布局
- 所属项目：苏州市房地产监测V3

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "GIS地图按钮附件区域样式规范",
  "source_extraction_id": "940ed0bf06184a5aa9852525a5299afc",
  "version": 1,
  "memory_type": "preferences"
}
-->