# 月度报表统计模块
苏住房防汛 C 端移动查询 H5 的物业管理月度报表统计功能，包含列表页与统计页两部分。

## 页面与导航
- 列表页 `src/pages/monthly-report/index.vue` 的统计入口跳转 `/pages/monthly-report/stats`。
- 详情跳转 `/pages/monthly-report/detail?id=...`，表单跳转 `/pages/monthly-report/form?id=...`。
- 统计页 `src/pages/monthly-report/stats.vue` 按 group/sub/leaf 三类行渲染，用 `formatItemNameWithUnit` 显示名称与单位、`cellText` 显示数值。
- 统计页分组行通过 `collapsed[row.key]` 控制展开/收起，表头与首列 sticky 固定，数据列用 `.mr-stat-cell` 的 border-right 画竖线（末列不画）。

## 权限控制
- 统计按钮默认隐藏；`canStats` 读取 `GET /v2.0/system/user/getInfo` 的权限，包含 `*:*:*` 或 `property:monthlyReportStat:list` 才显示。
- getInfo 响应可能是扩展加密格式，需经 `isExpandEncryptedResponse`/`decryptExpandResponse` 解密后取 `permissions` 或 `data.permissions`；失败或缺失一律保持隐藏。

## 数据与样式
- 列表通过 `pageMonthlyReport` 拉取（`pageNum:1`、`pageSize:100`，可按 `reportName` 过滤），本地再按 reportName/reportYear/reportMonth/regionName/submitted 二次筛选。
- `src/styles/monthly-report.scss` 定义 `.mr-stat-btn`（inline-flex、gap 4px）与 `.mr-stat-icon`（16×16）。


<!-- MEMORY_FIELDS
{
  "category": "项目",
  "name": "monthly_report_module",
  "source_extraction_id": "a2e04edee23b48f3a682e37293de3961",
  "version": 1,
  "memory_type": "entities"
}
-->