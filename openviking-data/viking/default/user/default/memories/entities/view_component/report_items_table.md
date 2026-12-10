# ReportItemsTable（实体记录）
ReportItemsTable.vue is the monthly report item table component in zhi2-web-admin.
## Table Layout
- The component title was 月报信息.
- Buttons were 导入本月 and 导入全部 with permission property:monthlyReport:importall, emitting import 'month'/'all'.
- Columns were 工作内容 spanning 3, 本月新增, 历史累计, 备注, and 填写说明.
## Cell Rendering
- Rows came from buildReportTableRows(items), rowValues came from leafValueMap[row.itemKey], and non-monthEditable rows displayed '/'.
- zs-input-number was bound to monthValue with getInputProps(unitAttr) and a required mark.
- displayValue was blank for null, undefined, or empty string.
- getInputProps used getUnitAttrInputProps with min 0, precision, step, and controls false.
## Styling
- CSS used overflow auto, min-width 1200px, fixed layout, bordered padded cells, and styled header, hierarchy, data, remark, instruction, required, and align cells.

<!-- MEMORY_FIELDS
{
  "category": "view_component",
  "name": "report_items_table",
  "source_extraction_id": "e89af3197010451c82e4f951e0c5fd15",
  "version": 1,
  "memory_type": "entities"
}
-->