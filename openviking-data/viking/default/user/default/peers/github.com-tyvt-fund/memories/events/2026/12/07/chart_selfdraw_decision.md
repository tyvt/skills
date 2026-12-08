# Summary
On 2026-12-07 the user decided to replace the ECharts-based backtest chart with a self-drawn Canvas/SVG implementation: no zoom slider because the date filters above the chart suffice, while keeping the other functions (crosshair tooltip, buy/sell scatter points, resize). The assistant had found the current chart is a hard ECharts dependency with no fallback: `backtest_html.py:487` calls `echarts.init(...)` at top level, so a CDN load failure raises `ReferenceError` and disables the whole inline script including stats text and filter/reset/period controls, while advice cards are a separate script block and remain unaffected. The assistant proposed three routes (inline ECharts, a lightweight library such as uPlot, or self-drawing) before the user chose self-drawing.
# 2026-12-07 (Monday) ChatLog:
**assistant [peer=github.com-tyvt-fund]**: 有可能。当前是**硬依赖、无降级**：`backtest_html.py:487` 顶层直接 `echarts.init(...)`，CDN 一旦加载失败，`ReferenceError` 会中断整段内联脚本——不仅图表空白，统计文本和「筛选/重置/区间切换」也全部失效（建议卡片是独立脚本块，不受影响）。

可行路线有三条：

1. **保留 echarts，去掉 CDN**：把 `echarts.min.js`（5.6.0 约 1MB）像 `advice_engine.js` 一样内联进 HTML。交互能力（双 dataZoom、十字准星 tooltip、买卖散点、resize）零改动，文件完全自包含。代价是 HTML 从约 836KB 涨到约 1.8MB。
2. **换轻量库**（如 uPlot，约 40KB）：体积小，但折线+买卖散点+双缩放+十字准星要按它的 API 重写，仍有外部依赖或需内联。
3. **纯 Canvas/SVG 自绘**：彻底无第三方依赖，但 dataZoom 内侧拖拽、滑块、十字 tooltip、坐标刻度都要自己实现，工作量最大。

如果你的目标是「面板拷走也能离线跑」，路线 1 最划算——只是上次内联 `advice_engine.js` 的同样动作再对 echarts 做一次。要我按路线 1 改吗？
**user [peer=github.com-tyvt-fund]**: 自绘吧，滑块不需要，我可以在上面用日期筛选，其余功能保留

<!-- MEMORY_FIELDS
{
  "event_name": "chart_selfdraw_decision",
  "goal": "decide chart rendering approach",
  "summary": "On 2026-12-07 the user decided to replace the ECharts-based backtest chart with a self-drawn Canvas/SVG implementation: no zoom slider because the date filters above the chart suffice, while keeping the other functions (crosshair tooltip, buy/sell scatter points, resize). The assistant had found the current chart is a hard ECharts dependency with no fallback: `backtest_html.py:487` calls `echarts.init(...)` at top level, so a CDN load failure raises `ReferenceError` and disables the whole inline script including stats text and filter/reset/period controls, while advice cards are a separate script block and remain unaffected. The assistant proposed three routes (inline ECharts, a lightweight library such as uPlot, or self-drawing) before the user chose self-drawing.",
  "ranges": "164-168",
  "source_extraction_id": "1847f79994164238becc22722987b4e6",
  "version": 1,
  "memory_type": "events"
}
-->