# Canvas 自绘图表
基金仓库中的自绘 Canvas 图表取代了生成的回测面板中的 ECharts CDN 图表。

## 实现
- 2026-12-07，用户报告已创建 `D:\repository\fund\web\chart_canvas.js` 作为自绘 Canvas 图表模块；计划文件 `D:\plan\fund\20261207-1158-canvas-selfchart.md` 报告已成功更新。
- 2026-12-07，编辑了 `backtest_html.py` 以移除图表 CDN、内联图表脚本、替换图表初始化和 `setOption`、更新图例；修补了 `output/backtest/trade_inception_present.html`，使其内联 JavaScript 与生成器一致，静态检查报告 ECharts/CDN/dataZoom 无残留，并且内联内容精确匹配 9,802 个字符。

## 验证
- 生成器验证通过 `GENERATOR_RENDER_OK 50558`；浏览器验证报告 canvas 1216×520 且带有 context，`hasSelfChart` 为 object，`hasEcharts` 为 undefined。
- 已验证图例：蓝线为收盘价，绿色点为买入信号，红色点为卖出信号，x 轴为日线，并支持鼠标滚轮缩放、拖拽平移和日期筛选；浏览器统计显示 XIRR +18.5%、相对持仓成本折价 +26.7%、最大回撤 -25.5%、回撤持续 306 天，以及在 2,874 个有效事件中触发/未触发的后续差异 +5.2%。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "project",
  "name": "canvas_selfchart",
  "source_extraction_id": "1bb207f5d9c545d9914edb0eb54a3759",
  "version": 1,
  "memory_type": "entities"
}
-->