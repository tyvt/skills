
# 禅道 Bug 7303 首页图表坐标轴与图例
禅道 bug 7303 涉及苏州住房防洪 C 端移动 H5 的首页图表坐标轴与图例，通过链 `bug7303-home-chart-axis-legend` 的 2026-12-07 hop 1 跟踪。

## 链与目标
- chain_id `bug7303-home-chart-axis-legend`，hop 1；第 4 节有五个未完成项，因此链继续而非终止。
- 目标：重建 bug7303，在浏览器中验证图表输出，取得用户确认，带禅道回写与附图提交/推送，然后清理产物。
- 约束：使用 8150 端口及 sessionStorage 令牌；不改计划、不重新查询禅道；在图表输出和确认前不得提交或回写；确认即授权提交/推送加回写，不再询问。

## 代码与构建状态
- `src/pages/home/index.vue` 第 255 行在 `repairTrend` 计算值中把月份标签规范化为 `X月`，该计算值读取 `stats.repair.trendList`（含三个系列：add 柱、done 线、undone 线），把 null 值视为 0，并对空数组使用空状态。
- 2026-12-07 重建完成，EXIT=0 且显示“Build complete”（日志 `bug7303-build2.log`）。

## 浏览器验证
- 验证使用 agent-browser 会话 `bug7303-4382d7d38d88`、缓存于 `C:/Users/Administrator/AppData/Local/Temp/bug7303-token2.txt` 的令牌，以及 URL `http://localhost:8150/?v=7303c#/pages/home/index`；首页加载出新闻、待办项和底部导航。
- 验证仍在进行中，正在渲染页面上查找图表标签页。


<!-- MEMORY_FIELDS
{
  "category": "tech_issue",
  "name": "zentao_bug_7303",
  "source_extraction_id": "cb4a558b4ceb4122bb3b1cd78267d786",
  "version": 1,
  "memory_type": "entities"
}
-->