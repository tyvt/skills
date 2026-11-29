---
audit_status: valid
last_checked: 2026-11-29T13:33:42+08:00
verdict_note: 门户 UnifiedLogin.vue 实机含 notice-row、#eef1f6，行级悬停高亮偏好与实现一致。
---
- 公示公告列表 .notice-row 鼠标移入应有行级背景高亮（如 #eef1f6），与表头 #e8ebf0 同色系，避免仅有文字态变化而无行级反馈
- 建议 background-color 加 transition 实现平滑悬停效果
- 涉及文件：zhi2-web-admin/src/views/home/UnifiedLogin.vue；所属项目：门户

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "门户UI悬停反馈偏好",
  "source_extraction_id": "c21e6e7c60804fddb905460a5eabd1ef",
  "version": 1,
  "memory_type": "preferences"
}
-->