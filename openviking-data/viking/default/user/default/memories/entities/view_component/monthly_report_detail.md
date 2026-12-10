# monthlyReport/detail.vue（实体记录）
monthlyReport/detail.vue is the 2026-12-08 public query monthly report detail page in zhi2-web-admin.
## Layout and Attachments
- The page had Headline "基本信息" with DetailTemplate contentInfo.
- ReportItemsTable used v-if="form.id", items, leafValueMap, editable, loading, and @import="handleOpenImport".
- ReportAttachment used v-if="form.id", bus-id String(form.id), attachments, disabled !editable, and @refresh="getDetail".
- operation-btn-group used moduleName, businessName, form, primaryKey, bizState, and showEdit for bizState 0, plus save, update, and refresh handlers.
## Save and Export
- The "暂存" button was visible when editable, used loading draftLoading and handleSaveDraft, and saved without required-field completeness validation.
- Export was available in any document state, controlled only by property:monthlyReport:export, with exportLoading and handleExport.
- ReportImportDialog used visible.sync="importVisible", mode, report-id String(form.id||''), and @imported="handleImported".
## Data and Editability
- Data included primaryKey id, moduleName property, businessName monthlyReport, apiMethod post, empty items/leafValueMap/attachments, and monthSnapshot for detecting manual current-month changes and recalculating two cumulative columns.
- Data included importVisible false, importMode 'month'/'all', saveType '1' for normal/import current month with backend recalculation, saveType '2' for import all without recalculation, draft/export loading flags, and form fields id, reportName, reportYear, reportMonth, regionCode, regionName, submitted, bizState, approveState, and submitTime.
- Editability required formMode 'edit' and bizState 0.
- contentInfo labels were 填报月份 and 行政区域.

<!-- MEMORY_FIELDS
{
  "category": "view_component",
  "name": "monthly_report_detail",
  "source_extraction_id": "e89af3197010451c82e4f951e0c5fd15",
  "version": 1,
  "memory_type": "entities"
}
-->