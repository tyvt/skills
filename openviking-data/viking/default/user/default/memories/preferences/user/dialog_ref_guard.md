# 摘要
- Dialog onClose should guard this.$refs['form'].resetFields() with a ref-existence check, or skip reset when dialogFormMode === 'view', because view mode renders DetailTemplate without a ref='form' zs-form so this.$refs.form is undefined.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "dialog_ref_guard",
  "source_extraction_id": "becbd0192a5e4eef9a825bdcb171efd1",
  "version": 2,
  "memory_type": "preferences"
}
-->