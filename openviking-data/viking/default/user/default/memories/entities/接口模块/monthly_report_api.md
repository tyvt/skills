# 月报接口模块 monthlyReport.ts
`D:\repository\苏住房防汛C端\src\api\monthlyReport.ts` 封装物业管理信息月报的分页、详情与保存接口，基于 `@/utils/index` 的 `request`。

## 接口函数
- `pageMonthlyReport(data: MonthlyReportPageParams)`：`POST property/monthlyReport/page`，月报分页列表。
- `getMonthlyReportDetail(id: string | number)`：`POST property/monthlyReport/detail`，data 为 `{ id: String(id) }`，返回含 items 三级树的详情。
- `saveMonthlyReport(data: MonthlyReportSavePayload)`：`POST property/monthlyReport/save`，G 端同接口；`saveType='1'` 普通保存会自动重算历史累计。

## 数据结构
- `MonthlyReportPageParams` 字段：`pageNum`、`pageSize`、`reportName`、`reportYear`、`reportMonth`、`regionCode`、`submitted`、`bizState`，均为可选。
- `MonthlyReportValuePayload` 字段：`itemKey`，以及 `string | number | null` 类型的 `monthValue`、`historyValue`，另有 `remark`。
- `MonthlyReportSavePayload` 字段：`id`（string | number）、可选 `saveType`、`values`（`MonthlyReportValuePayload[]`）。


<!-- MEMORY_FIELDS
{
  "category": "接口模块",
  "name": "monthly_report_api",
  "source_extraction_id": "40815a5ea8a348d0a99ebf856a06ad70",
  "version": 1,
  "memory_type": "entities"
}
-->