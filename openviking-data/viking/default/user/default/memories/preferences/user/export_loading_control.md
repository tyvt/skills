---
audit_status: valid
last_checked: 2026-11-28T09:54:35+08:00
verdict_note: exportLoading 广泛存在；system/user 与 publicPage 的 publicExport 导出接口存在，属实
---

- 偏好为用户管理页复用通用导出时，为导出按钮增加 `exportLoading` 状态以防重复点击。
- 偏好 `handleExport` 先调用 `getQueryParams()` 预检，再 `download('system/user/publicExport')`，预检与下载共用同一套参数。


<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "export_loading_control",
  "source_extraction_id": "75f0953d723c4431871c6b13366ef0f3",
  "version": 1,
  "memory_type": "preferences"
}
-->