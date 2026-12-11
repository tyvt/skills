# 物业管理信息月报表模块（monthly_report_module）
苏住房防汛C端移动查询H5与苏住房G端中的物业管理信息月报表前端模块，覆盖列表、详情、填报、暂存、提交审批和统计展示。

## 代码位置
- 苏住房防汛C端命中 `src/styles/monthly-report.scss`、`src/utils/monthlyReport.ts`、`src/api/monthlyReport.ts`。
- C端页面包括 `src/pages/monthly-report/index.vue`、`detail.vue`、`form.vue`、`stats.vue`；检索还命中 `src/pages/housing/index.vue`。
- G端实现位于 `zhi2-web-admin/src/views/publicQuery/monthlyReport/`，统计详情页为 `zhi2-web-admin/src/views/publicQuery/monthlyReportStat/detail.vue`；月报详情含 `ReportItemsTable.vue`、`ReportImportDialog.vue`、`ReportAttachment.vue`。
- 苏住房G 代码库中仅 zhi2-web-admin 前端项目包含 monthlyReport 相关实现。

## 接口与约定
- `pageMonthlyReport` POST `property/monthlyReport/page`；`getMonthlyReportDetail` POST `property/monthlyReport/detail`；`saveMonthlyReport` POST `property/monthlyReport/save`；`saveDraftMonthlyReport` POST `property/monthlyReport/saveDraft`；`submitMonthlyReport` POST `property/monthlyReport/submit`；统计接口为 `property/monthlyReportStat/page` 与 `property/monthlyReportStat/detail`。
- `MonthlyReportPageParams` 包含 pageNum/pageSize/reportName/reportYear/reportMonth/regionCode/submitted/bizState；`MonthlyReportSavePayload` 包含 id/saveType/values，value 包含 itemKey/monthValue/historyValue/remark。
- `saveType='1'` 普通保存会自动重算历史累计；saveDraft 对应后端 task 2294，跳过必填校验、与正式保存同一张值表，详情接口同源回填。
- 提交必须带 `busCode='monthlyReport'`；该业务编码对应 SYS_MENU“物业管理信息月报表详情”BUS_CODE=monthlyReport、MENU_ID=2094951571484495903，与苏住房G端 route.meta.busCode 一致；不带 busCode 会被后端工作流判为“业务编码不能为空”。

## C端展示与交互
- `formatItemNameWithUnit(itemName, unitName)` 按 G 端口径 `${name}(${unit})` 拼接检查项标题与单位，单位会 trim，空值转空串；移动端沿用同一口径（禅道 7435）。
- C端详情标题为“物业管理信息月报详情”，月份文本由 reportYear 与 reportMonth 的 `-` 后段组成；submitted 接受 `'1'`、`1`、`'Y'`；items 按 depth≤1 分组、无子节点叶子、有子节点子组递归；编辑跳转 `/pages/monthly-report/form?id=...`。
- C端 index 的统计按钮默认隐藏；`loadPermission` 请求 `/v2.0/system/user/getInfo`，支持展开加密响应解密，权限含 `*:*:*` 或 `property:monthlyReportStat:list` 时显示并跳转 `/pages/monthly-report/stats`。
- C端列表以 pageNum=1、pageSize=100、reportName=keyword 调 pageMonthlyReport；数据兼容 rows/data.records/data.list/data；400/403 或“权限/无权/forbidden/no permission”提示“没有访问权限，请联系管理员”。
- 列表月份标签取 reportMonth 的 `-` 后段并去前导 0，无月时用 reportYear；本地过滤字段为 reportName、reportYear、reportMonth、regionName、submitted。

## G端页面与统计
- G端统计详情页含导出、返回、“本月新增/历史累计”tabs、横向与纵向滚动同步、固定层级列、合计列、行政区域列及 `formatStatMonthCell`/monthEditable 单元格格式化。
- G端月报详情使用 Headline/DetailTemplate、`ReportItemsTable`、`ReportImportDialog`、`ReportAttachment` 和 operation-btn-group；moduleName 为 `property`，businessName 为 `monthlyReport`。
- G端 detail.vue 引用 `@/utils/monthlyReport.js` 的 applyImportValues、buildSaveValues、initLeafValueMap、snapshotMonthValues、syncCumulativeValues、validateLeafValues；提供待提交编辑态可用的暂存（保存时不校验必填完整性）和受 `property:monthlyReport:export` 权限控制的导出按钮。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "技术模式",
  "name": "monthly_report_module",
  "source_extraction_id": "b8fc5ba1032e482d9bad4a3f724185bb",
  "version": 1,
  "memory_type": "entities"
}
-->