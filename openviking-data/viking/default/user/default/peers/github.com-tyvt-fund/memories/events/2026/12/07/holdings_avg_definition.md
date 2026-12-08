# Summary
On 2026-12-07, the user confirmed that the new '持仓均值' (holdings average) metric for the backtest HTML panel should use the '持仓成本均价' (holdings cost average) definition: total buy amount divided by total buy units, which equals the avgCost already computed inside simulateTradeStats in backtest_html.py. The added metric should appear in the stats row and change with the date-range filter.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: {"answers":[{"id":"metric_def","selected":["持仓成本均价（推荐）"]}]}
**assistant [peer=github.com-tyvt-fund]**: 用户确认了口径：**持仓成本均价**（= 区间总买入金额 ÷ 总买入份额，即现有折价率公式里的 `avgCost`）。

让我查全剩余事实再写计划：生成入口、当前 git 状态（避免覆盖已有改动）、可复用的格式化函数、计划目录命名。

<!-- MEMORY_FIELDS
{
  "event_name": "holdings_avg_definition",
  "goal": "Confirm metric definition",
  "summary": "On 2026-12-07, the user confirmed that the new '持仓均值' (holdings average) metric for the backtest HTML panel should use the '持仓成本均价' (holdings cost average) definition: total buy amount divided by total buy units, which equals the avgCost already computed inside simulateTradeStats in backtest_html.py. The added metric should appear in the stats row and change with the date-range filter.",
  "ranges": "160-161",
  "source_extraction_id": "105390065b2840cb94d02779fe854d92",
  "version": 1,
  "memory_type": "events"
}
-->