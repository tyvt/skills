# Backtest Max Drawdown Caliber（记录）
Current production maximum-drawdown calculations use cash-flow-adjusted unitized NAV in Python and HTML, so the earlier cash-inflated-NAV concern is no longer the production behavior as of 2026-12-09; price-column caliber differences are recorded in the separate backtest report mismatch card.

## Current Calculation
- `backtest_metrics.py:184-201`: `unitized_nav(nav, cash_flows)` subtracts same-day cash flows before daily return and starts at 1; the no-cash-flow case returns `nav/base`.
- `backtest_metrics.py:204-215`: `max_drawdown_pct(nav, cash_flows=None)` calls `unitized_nav(nav, cash_flows)` when flows are supplied, then uses `peak=series.cummax()`, `dd=(series-peak)/peak`, and returns `dd.min()*100`.
- `backtest_metrics.py:247-324`: `simulate_nav_series` returns nav, flows, prices, and trading_days; `compute_strategy_metrics` uses `_daily_returns_with_cash_flows(nav, flows)` for Sharpe and `max_drawdown_pct(nav, flows)` for drawdown.
- `backtest_html.py:903-921`: JS builds `unitNavs` with `r=(navs[i]-flows[i]-prev)/prev`, then computes Sharpe and maximum drawdown from those cash-flow-adjusted returns and unit NAVs.
- HTML recovery uses `unitNavs[k] >= peakVal`, sets `result.drawdownDays=recoverIdx-mddPeakIdx` on recovery, and otherwise sets `drawdownUnrecovered=true` plus `drawdownDaysToEnd=unitNavs.length-1-mddPeakIdx`.
- HTML `calmar` uses `result.annualizedPct / Math.abs(result.maxDrawdownPct)`; report max drawdown is negative for a drawdown.

## NAV Simulation and Historical Note
- `simulate_nav_series` adds `units += amount/price` and `cf=amount` on buys, adds `cash += units*price` and sets `units=0.0` on sells, and records `nav=cash+units*price`.
- Cash-flow adjustment now prevents those deposits from being treated as portfolio returns in the current drawdown and Sharpe paths.
- `backtest_trade_signals.py:1239` defines MDD as the maximum decline of strategy holding market value versus its peak (策略持仓市值相对峰值的最大跌幅).
- The cash-flow-inflated NAV issue was found on 2026-12-07 and fixed in the current unitized-NAV path; an earlier temp-script one-off recorded 399006 baseline MDD -81.87% and 000688 -17.98%.

## Duration and Reporting
- Drawdown duration counts trading days from peak, not calendar days; labels as "days" can be mistaken for calendar days.
- The Python report shows only max drawdown and has no drawdown duration.

<!-- MEMORY_FIELDS
{
  "category": "technical_pattern",
  "name": "backtest_mdd_issue",
  "source_extraction_id": "f1029b169e7f405f92951bd8c37d0825",
  "peer_id": "github.com-tyvt-fund",
  "version": 2,
  "memory_type": "entities"
}
-->