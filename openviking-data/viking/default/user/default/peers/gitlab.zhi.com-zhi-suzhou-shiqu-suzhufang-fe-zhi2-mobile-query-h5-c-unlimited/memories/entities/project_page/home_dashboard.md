# Home Dashboard Page（记录）
The home dashboard page of the Suzhou housing flood-control C-end mobile H5 shows revenue, repair, benefit, and property-management evaluation panels.

## Tabs
- The revenue tabs are "historical cumulative" (历史累计), "current-month increment" (当月新增), and "chart trend" (图表趋势).
- The repair tabs are "historical cumulative" (历史累计), "current-month data" (当月数据), and "chart trend" (图表走势).
- The property management standardization evaluation tabs are "historical cumulative" (历史累计) and "current-year data" (本年数据).

## Data And Charts
- Repair composition is calculated from repairNum and incidentNum; the historical cumulative tab uses cumulative metrics, while other tabs use current-month metrics.
- The repair trend uses stats.repair.trendList with three series: added count as bars, completed count and uncompleted count as lines; null values are treated as 0 and empty arrays show the empty state.
- The benefit trend uses stats.benefit.trendList with bars for orgNum, accountNum, and agreementNum plus a fundAmount line; null values are treated as 0 and empty arrays show the empty state.
- Property management standardization evaluation has no matching backend endpoint in this backend and is fixed to 0 by G-end product decision, without fake fallback data.

## Evaluation
- The evaluation legend items are "rectified" (已整改), "within deadline" (限期内), and "overdue unrectified" (逾期未改), all with value 0.
- The evaluation cards are "property self-inspection" (物业自查), "street/town inspection" (街镇检查), "district/county inspection" (区县检查), and "municipal inspection" (市级检查), with fixed zero values.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "project_page",
  "name": "home_dashboard",
  "source_extraction_id": "70f7b5f1b10d4eebaee1f1db266e4bd2",
  "version": 1,
  "memory_type": "entities"
}
-->