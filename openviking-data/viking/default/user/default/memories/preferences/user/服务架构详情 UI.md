---
audit_status: invalid
last_checked: 2026-11-29T18:43:32+08:00
verdict_note: companyScheme/detail.vue 无 FORM_COL/section-form/textarea/richtext/label-position，三列网格及服务内容改 textarea 的描述未落地。
---
- 在 `companyScheme/detail.vue` 编辑模式使用三列网格（`section-form`）且统一 `label-position: left`
- 查看模式 `detailItems` 使用 `FORM_COL_THREE`/`FORM_COL_FULL`；"服务内容" 从 `richtext` 改为 `textarea` 以避免 `v-html` 风险
- 验证证据: src=苏州市房地产监测V3-rest/096.md; 涉及文件: companyScheme/detail.vue, detail-form.scss, AgencyBasicInfoForm.vue, detail-template.vue, detailLayout.js, SupervisionAddDialog.vue, toB/agencyRecord/detail.vue, companyRecordAgency/detail.vue; 会话: 3186cfc4-7158-4eb1-b135-f23262301582

## 验证与归属
- 所属项目：苏州市房地产监测V3
- 验证证据：extracted source=cursor project=苏州市房地产监测V3
- 来源会话：3186cfc4-7158-4eb1-b135-f23262301582


<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "主题标题: 服务架构详情 UI",
  "source_extraction_id": "49cdd093c09f43ab9dcf740eb82cca87",
  "version": 1,
  "memory_type": "preferences"
}
-->


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->