# zhi2-web-admin 月报信息功能
苏住房G zhi2-web-admin 的物业管理信息月报表功能，包含树形表格、导入、暂存和导出。

## 代码位置
- 工具函数 `src/utils/monthlyReport.js`：树形表格与校验工具，含 HIERARCHY_DEPTH=3、STAT_HIERARCHY_FIRST_COL_WIDTH=280，以及 isLeafNode、collectLeafPaths、initLeafValueMap、applyImportValues 等函数。
- 月报页面 `src/views/publicQuery/monthlyReport/`：detail.vue、index.vue、components/ReportImportDialog.vue、components/ReportItemsTable.vue。
- 相关模块：`src/views/publicQuery/monthlyReportStat/` 与 `src/views/publicQuery/monthlyReportTemplate/`。

## 功能与权限
- 导入分「导入本月」和「导入全部」，导入全部受权限点 `property:monthlyReport:importall` 控制。
- 导出受权限点 `property:monthlyReport:export` 控制，任意单据状态可用。
- 暂存用于待提交的编辑态，保存时不校验必填完整性。
- 表格列含工作内容、本月新增、历史累计、备注、填写说明；本月/历史列按 monthEditable/historyEditable 控制可编辑。

## 关键改动
- bug#5334 改动 B：`/detail` 返回的试算基值 `historyBaseValue`（上月已存累计）仅用于本地即时试算，不参与保存。


<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "monthly_report_feature",
  "source_extraction_id": "d1fcb35167b54545a0e2e2dcf6660ea3",
  "version": 1,
  "memory_type": "entities"
}
-->