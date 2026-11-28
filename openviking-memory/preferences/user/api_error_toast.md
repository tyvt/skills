---
audit_status: invalid
last_checked: 2026-11-28T06:14:45+08:00
verdict_note: 偏好记忆称showApiErrorToast用于pages/webview/home.vue，但全仓无此符号；extractMaintenanceApiErrorMessage仅见于泰兴仓portal-h5-webview.js，关键符号与描述项目无法证明，判无效。
---
- Prefers API exceptions to extract backend msg/message via extractMaintenanceApiErrorMessage instead of only showing status code
- Uses showApiErrorToast in pages/webview/home.vue for unified error popup
- Returns empty string for 401 to avoid duplicate prompt with portal expiration notice

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "api_error_toast",
  "source_extraction_id": "71711547f6984c3c811af6b30fdf76a0",
  "version": 1,
  "memory_type": "preferences"
}
-->