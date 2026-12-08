# Summary
On 2026-12-08, the plan for showing the hovered historical trading day's recommendation metrics, suggested ChiNext/STAR multiplier, and price change in the backtest chart tooltip was marked approved with human confirmation recorded.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: ...bytes=4876.]
1 | ---
2 | session: 20261208-1455-chart-tooltip-historical-daily-metrics
3 | status: approved
4 | human_confirmed: true
5 | approved_sha256: de53b2459df94e386589b1680040b06994ba110105200436bd31f231c9148bc4
6 | ---
7 |
8 | # 回测图表 hover 历史交易日显示「该日建议指标」（逐日滚动窗口口径）
9 |
10 | ## ① 前因后果
11 | 回测面板 hover 图表时 tooltip 只显示单行历史日期/收盘/MA200。用户要求 hover 历史某交易日 D 时，tooltip 显示 **D 那一天**的建议指标（每指标一行）+ D 日双创倍数 + D 日涨跌幅，随 hover 日期变化。hop1 已交付「今天实时卡片」口径（无日期参数，所有日期都显示今天的值），被用户明确否决；...

<!-- MEMORY_FIELDS
{
  "event_name": "tooltip_plan_approved",
  "goal": "Record approved tooltip plan",
  "summary": "On 2026-12-08, the plan for showing the hovered historical trading day's recommendation metrics, suggested ChiNext/STAR multiplier, and price change in the backtest chart tooltip was marked approved with human confirmation recorded.",
  "ranges": "98-101",
  "source_extraction_id": "2b0ec19ae45a40b58e640026729556b4",
  "version": 1,
  "memory_type": "events"
}
-->