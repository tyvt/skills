# 月报填报功能（monthlyReport）
跨管理后台与 C 端 H5 的月报填报与补生成功能，核心字段含填报月份、行政区域、提交状态与业务状态。

## 管理后台列表页
- `zhi2-web-admin/src/views/publicQuery/monthlyReport/index.vue`：模块 `property`、业务 `monthlyReport`、`apiMethod: 'post'`。
- 查询参数含 `reportName`/`reportYear`/`reportMonth`/`regionCode`/`submitted`/`bizState`，分页 `pageNum/pageSize`。
- 字典来源：`monthly_report_submitted`（是否提交）、`biz_state`（业务状态）、`transaction_region_real`（行政区域）。
- 操作按钮：`模板配置`（权限 `property:monthlyReportTemplate:config`，跳转 `/publicQuery/monthlyReportTemplate`）与 `补生成`（权限 `property:monthlyReport:generate`）。
- `补生成` 弹窗选填报月份后调用 `POST /property/monthlyReport/generate`，参数 `reportMonth` 格式 `YYYY-MM`。

## 管理后台详情页
- `zhi2-web-admin/src/views/publicQuery/monthlyReport/detail.vue`：`POST /property/monthlyReport/detail`，参数 `id`。
- `editable` 条件为 `formMode === 'edit'` 且 `bizState` 为 `0`/`'0'`/`undefined`/空。
- bug#5334 改动 B：深度监听 `leafValueMap` 并调用 `syncCumulativeValues(leafValueMap, monthSnapshot)` 即时试算两列累计，与后端 `/save` 同口径（本月未变则不动、手工值优先）。
- 导入：`all` 以文件为准并只刷快照不试算；`month` 用 `applyImportValues(..., { onlyMonth: true })` 合并历史累计。

## C 端 H5 表单
- `苏住房防汛C端/src/pages/monthly-report/form.vue`：Vue3 `script setup` + TS，接口 `getMonthlyReportDetail`/`saveMonthlyReport`/`saveDraftMonthlyReport`/`submitMonthlyReport`（`@/api/monthlyReport`）。
- 按 `detail.items` 树形遍历生成分组，叶子键存 `monthValue`/`historyValue`，`manualHistory` 标记手工历史值。
- `progress`/`progressPercent` 依据各组 `monthValue` 是否填写统计完成度。


<!-- MEMORY_FIELDS
{
  "category": "功能模块",
  "name": "monthly_report",
  "source_extraction_id": "742904a509084992aec0247d73e81f84",
  "version": 1,
  "memory_type": "entities"
}
-->