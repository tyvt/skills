# fee declare submit edit only（实体记录）

---
audit_status: valid
last_checked: 2026-11-28T12:37:40+08:00
verdict_note: 苏住房G feeDeclare2/detail.vue-176 命中 -showSubmit="formMode != 'edit'" 且无 forceShowSubmit，提交按钮修复属实。
---
# fee_declare_submit_edit_only
在 feeDeclare2/detail.vue 中，提交按钮应由 formMode 控制，而不是由旧逻辑控制。

## 上下文
- detail.vue 文件移除了 forceShowSubmit 并添加了 :showSubmit="formMode != 'edit'" 以在编辑模式下隐藏提交。
- OperationBtnGroup 恢复原始逻辑：仅在查看模式且 bizState == 0 时显示提交。

## 文件与来源
- 涉及文件: property/feeDeclare2/detail.vue, index.vue, components/OperationBtnGroup/index.vue, mixins/detailMixins.js, form.js, declare/components/detail.vue, main.js, ZsSubmit/index.vue.
- 所属项目: 苏住房G; 验证证据: src=苏住房G/052.md; 会话: 9ce5c9a2-4e7d-41cf-bb2c-201ef6f68770.

## 验证与归属
- 验证证据：extracted source=cursor project=苏住房G
- 来源会话：9ce5c9a2-4e7d-41cf-bb2c-201ef6f68770

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "fee_declare_submit_edit_only",
  "source_extraction_id": "365bab52c52f4179bd3a6d0ab0e8c6cc",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "fee_declare_submit_edit_only",
  "source_extraction_id": "365bab52c52f4179bd3a6d0ab0e8c6cc",
  "version": 1,
  "memory_type": "entities"
}
-->