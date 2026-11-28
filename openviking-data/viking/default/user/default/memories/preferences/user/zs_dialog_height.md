---
audit_status: valid
last_checked: 2026-11-28T13:29:00+08:00
verdict_note: 园区公共收益 实见 refreshTableLayout(2处)、zs-dialog(280处)、88vh(5处)，高度限制恢复落地，一致。
---
- 恢复 `zs-dialog` 默认 88vh 高度限制，保留 `refreshTableLayout()`
- 涉及文件：zhi2-web-admin/src/components/zs-dialog/zs-dialog.vue、zhi2-web-admin/src/mixins/tableComponents.js
- 验证：来源会话 87f0dc25-1868-4178-8a96-df8892eb0b8f

## 验证与归属
- 所属项目：园区公共收益
- 验证证据：extracted source=cursor project=园区公共收益

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "zs_dialog_height",
  "source_extraction_id": "2e5ea267d3f94da49a90e706ce832095",
  "version": 1,
  "memory_type": "preferences"
}
-->