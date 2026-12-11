# 物业管理信息月报模块
苏住房防汛 C 端（zhi2-mobile-query-h5-c）中承载物业管理信息月报填报、列表、详情与统计的前端页面模块，位于 src/pages/monthly-report/。

## 页面文件
- src/pages/monthly-report/index.vue：月报列表页，标题「物业管理信息月报」，按月展示记录，无数据时显示「暂无月报数据」。
- src/pages/monthly-report/form.vue：月报填报页，标题「物业管理信息月报填报」，必填「本月新增」与「历史累计」。
- src/pages/monthly-report/detail.vue：月报详情页，标题「物业管理信息月报详情」，通过 id 调 getMonthlyReportDetail 加载。
- src/pages/monthly-report/stats.vue：月报统计详情页，标题「物业管理信息月报统计详情」，支持「本月新增/历史累计」切换。

## 数据与接口
- 接口来自 @/api/monthlyReport：getMonthlyReportDetail、pageMonthlyReportStat、getMonthlyReportStatDetail；格式化工具在 @/utils/monthlyReport（formatItemNameWithUnit）。
- 核心数值字段：monthValue（本月新增）、historyValue（历史累计）；统计页还有 total、columns、regionValues。
- form.vue 暂存后从详情回填以拿到后端重算的历史累计，历史累计值缺省时校验提示缺少该项。
- detail.vue 按 depth 展开 items 树：depth≤1 为 group、叶子为 leaf、其余为 sub；stats.vue 只保留一级可折叠，二级始终展开。

<!-- MEMORY_FIELDS
{
  "category": "程序",
  "name": "monthly_report_module",
  "source_extraction_id": "957be623f4d84e7dbdf1ad4c6e9a3f3b",
  "version": 1,
  "memory_type": "entities"
}
-->