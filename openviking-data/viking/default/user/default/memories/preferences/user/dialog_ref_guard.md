---
audit_status: valid
last_checked: 2026-11-28T20:50:46+08:00
verdict_note: 通用编码偏好；全仓 dialogFormMode==='view' 50 处、resetFields 大量存在，view 模式跳 reset 约定与代码惯例一致。
---
- Dialog onClose should guard this.$refs['form'].resetFields() with a ref-existence check, or skip reset when dialogFormMode === 'view', because view mode renders DetailTemplate without a ref='form' zs-form so this.$refs.form is undefined.

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "dialog_ref_guard",
  "source_extraction_id": "5ce0a0c981c640988963387d2655a557",
  "version": 1,
  "memory_type": "preferences"
}
-->