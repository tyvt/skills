---
audit_status: valid
last_checked: 2026-11-29T11:43:35+08:00
verdict_note: 苏州市房地产监测V3/zhi2-web-admin/src/views/company/companyAdmin/detail.vue 存在 showAgencyFields 与显示条件统一，与记忆描述一致。
---
- src/views/company/companyAdmin/detail.vue view-state contentInfo add() no longer skips empty-value fields; assign '' so DetailTemplate shows '-' placeholder (src=苏州市房地产监测V3-rest/149.md)
- Label text aligned with edit state; display condition unified as !showAgencyFields so both states share the same field caliber (src=苏州市房地产监测V3-rest/149.md)

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "view_state_empty",
  "source_extraction_id": "594543d5a8634a28bf523bd297fd670c",
  "version": 1,
  "memory_type": "preferences"
}
-->