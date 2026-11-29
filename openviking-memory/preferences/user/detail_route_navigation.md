---
audit_status: valid
last_checked: 2026-11-29T10:11:19+08:00
verdict_note: 实机核对：苏州市房地产监测V3 命中 isRoutablePath、buildNavigationByFilePath、buildDetailNavigation，与"优先按 filePath/routeName+query、push 前 isRoutablePath 校验"一致。
---
- For detail navigation without `:tableid`, prefer `buildNavigationByFilePath` or align the `routeName`+`query` branch of `ruoyi.js`'s `buildDetailNavigation` over concatenating `${basePath}/${changeId}` with `query.id` (causes 404).
- Validate the resolved target with `isRoutablePath` before `push`.

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "detail_route_navigation",
  "source_extraction_id": "bcc5eb16dfe3422e81daada6b8ca98b0",
  "version": 1,
  "memory_type": "preferences"
}
-->