# Backtest Metrics Logic
On 2026-12-09, `backtest_metrics.py` and `backtest_html.py` implemented return, risk, and cash-flow-adjusted NAV calculations used by the fund backtest panel.

## Python Calculations
- `backtest_metrics.py` covers Sharpe ratio, maximum drawdown, annualized return, and capital-time utilization, importing risk-free rate and trading-days settings from `config`.
- `CapitalTracker` tracks `deployed_daily` and dated cash flows; buys are negative, sells and terminal value are positive, and `finalize(..., include_sell_flows=False)` excludes internal sell flows from XIRR.
- `xirr_annual_pct(amounts, dates)` needs at least two paired flows with both signs, uses 365.25-day years, and bisects NPV over `[-0.999, 10.0]` for 80 iterations with an `1e-8` tolerance.
- `unitized_nav(nav, cash_flows)` subtracts same-day external flows before daily returns; no-flow mode divides by the first NAV, and mismatched flow length raises `ValueError("cash_flows 与 nav 长度必须一致")`.
- `max_drawdown_pct(nav, cash_flows)` uses unitized NAV when flows are supplied and returns a negative percent for drawdown; `annualized_return_pct` annualizes total return by configured or overridden periods; `index_daily_returns` is `pct_change().dropna()`.

## Panel Calculation State
- `simulate_nav_series(sample, amount, val_col, buy_fn, sell_fn=None, has_sell=False)` simulates daily market value and cash flows and returns `(nav, cash_flows, trading_days)`.
- `simulateTradeStats` initializes `returnPct`, `annualizedPct`, `xirrPct`, `sharpe`, `maxDrawdownPct`, `calmar`, holding-cost metrics, marginal-return metrics, and drawdown-duration fields.
- It computes return as `(terminal - totalBought) / totalBought * 100`, annualizes with `Math.pow(mult, TRADING_DAYS / tradingDays) - 1`, and computes XIRR from negative buy flows plus terminal value.
- The JS unitized NAV uses `(navs[i] - flows[i] - prev) / prev`; Sharpe requires at least 20 returns, uses daily risk-free rate `(1 + RISK_FREE_RATE) ** (1 / TRADING_DAYS) - 1`, and annualizes by `sqrt(TRADING_DAYS)`.
- Drawdown statistics track peak, trough, recovery, `drawdownDays`, or `drawdownUnrecovered` with `drawdownDaysToEnd`; Calmar is `annualizedPct / abs(maxDrawdownPct)` when both are available.

## Display And Marginal Returns
- On 2026-12-09, `buildStatsText` formats XIRR, holding-cost average, holding-cost discount, maximum drawdown, and drawdown duration; `buildSampleText` formats sample days and buy count.
- Holding-cost discount is `(marketAvg - avgCost) / marketAvg * 100`, where `avgCost = totalBought / totalUnitsBought`.
- Marginal 6/12-month return is the forward-return difference between buys above the median positive buy amount and buys at or below it; windows are `H6 = round(TRADING_DAYS / 2)` and `H12 = TRADING_DAYS`, and `marginalValidCount` uses the 6-month counts.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "codebase",
  "name": "backtest_metrics_logic",
  "source_extraction_id": "121bd8da6d7640c5810b3373ec182612",
  "version": 1,
  "memory_type": "entities"
}
-->