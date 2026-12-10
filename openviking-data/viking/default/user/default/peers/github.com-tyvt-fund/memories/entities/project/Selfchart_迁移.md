# Selfchart 迁移
该 fund 仓库的 self-chart 工作将 `backtest_html.py` 中的 ECharts 图表渲染替换为 Canvas，同时保留现有的图表行为。

## 范围与状态
- 2026-12-07 对 269 个文件的扫描发现，只有 `D:\repository\fund\backtest_html.py` 使用了 ECharts，确认了迁移范围。
- 计划 `D:\plan\fund\20261207-1158-canvas-selfchart.md` 以 88/100 通过评审，P0 阻塞项为 0，`approved_sha256` 为 `859ea97d5f8712c31ee6066cd78105eea26c36e6891f8e211d487d5bd3f08a29`，`approved_version` 为 1。
- 用户于 2026-12-07 选择了“Confirm implementation (recommended)”；助手将该计划标记为已批准并开始实施。

## 需要保留的功能
- 图表图例说明蓝线表示收盘价，绿色点表示买入信号，红色点表示卖出信号；x-axis 使用天数，并支持下方拖动滑块或日期筛选。
- 现有的图表辅助函数包括 `periodLabel`、`describeRange`、`filterSeries`、`formatSignedMoney`、`formatPct`、`aggregateSeries`、`buildStatsText` 和 `buildSampleText`。
- `simulateTradeStats` 使用 `RISK_FREE_RATE = 0.024` 和 `TRADING_DAYS = 252`，过滤有效的收盘日，并计算样本天数、买入次数、收益、年化收益、XIRR、Sharpe、最大回撤、Calmar、平均成本折扣、6 个月和 12 个月边际收益、回撤天数和未恢复状态，以及 6 个月前瞻缺口指标。
- `aggregateSeries` 返回 `labels`、`closes`、`buyPoints`、`sellPoints`、`buyCount`、`sellCount`、`buyAmountTotal` 和 `unit`；daily 模式使用日期标签和单位“day”，而其他粒度按 `periodKey` 分桶，保留最后一次收盘价，统计买入/卖出天数，并汇总买入金额。

## Advice 运行时
- Advice 卡片由 `DAILY_ADVICE_BY_CODE` 渲染；`syncAdviceCard` 选择当前活跃的指数代码并调用 `liveRefresh`。
- `refreshAdviceSidecar` 获取 `stem + ADVICE_SIDECAR_SUFFIX`，将 `body.byCode` 赋值给 `DAILY_ADVICE_BY_CODE`，并调用 `syncAdviceCard`；sidecar 刷新间隔为 120000 ms，live 刷新间隔为 5000 ms。
- 事件监听器处理指数变化、周期变化、apply 和 reset 按钮；窗口调整大小时调用 `chart.resize()`。

## 评审要求
- `chart_canvas.js` 需要针对空数据、`label`/`close` 长度不匹配、NaN 或无限收盘价、单点、越界的买入/卖出点，以及缩放/拖动极端情况添加防护，并提供 e2e 断言。
- 验证必须在文件或行为层面比较生成的产物与生成器输出，并在 e2e 检查和截图中覆盖 `output/backtest/trade_inception_present.html` 与临时生成器 HTML。
- Grep 覆盖应包括“slider”、“drag lower”、“dataZoom”、“echarts”、“jsDelivr”和“bootcdn”。

## 当前工作
- 2026-12-08 开始探索在回测图表中添加 200-day MA 线。
- 图表数据从 `_table_to_series`/`build_chart_payload`（dates、closes、buys、sells、buy_amounts）经过 `filterSeries` 和 `aggregateSeries`（DEFAULT_GRANULARITY='day', GRANULARITY_LABELS year/month/day）流向 `chart.setOption`。。

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "selfchart_migration",
  "source_extraction_id": "074fd358f2944a008fead2d833acd880",
  "peer_id": "github.com-tyvt-fund",
  "version": 2,
  "memory_type": "entities"
}
-->