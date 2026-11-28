---
audit_status: valid
last_checked: 2026-11-28T05:46:08+08:00
verdict_note: 苏住房G 命中 accountDisclosureDialog.vue 与 accountOpen/components/detail.vue，公开弹窗修复属实
---
# 开户申请公开弹窗修复（苏住房G）
苏住房G 项目中「设置账户公开」弹窗不显示「公开/不公开」选项的问题已修复。

## 修复内容
- 弹窗在开户申请详情页重新点击按钮可验证
- 涉及文件：zhi2-web-admin/src/views/maintenance/accountOpen/components/detail.vue、zhi2-web-admin/src/views/property/propertyAccount/components/accountDisclosureDialog.vue

## 验证与归属
- 所属项目：苏住房G；来源会话：c4bbc29a-b056-48bc-b316-df2dda31ac81
- 验证证据：extracted source=cursor project=苏住房G

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "account_disclosure_dialog_fix",
  "source_extraction_id": "fcdaef81ba1e46148b85f174762cf478",
  "version": 1,
  "memory_type": "entities"
}
-->