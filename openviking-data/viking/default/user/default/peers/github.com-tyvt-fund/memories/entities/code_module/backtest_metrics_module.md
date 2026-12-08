# Backtest Metrics Module
backtest_metrics.py computes performance and NAV-series metrics for the fund backtests.

## Functions
- `backtest_metrics.py` includes `max_drawdown_pct`, `annualized_return_pct`, `index_daily_returns`, `_daily_returns_with_cash_flows`, and `simulate_nav_series`.
- `_daily_returns_with_cash_flows` computes `(nav - cf - prev) / prev` for rows where previous NAV is positive, with missing cash flows filled as zero.

## NAV Simulation Caveat
- `simulate_nav_series` builds daily NAV from `buy_fn` and `sell_fn` (not `valuation_sell_fn`): buys add units and record a deposit cash flow, sells convert units to cash, and NAV is `cash + units * price`.
- The simulator does not decrement cash on buy, so drawdown analysis should use cashflow-adjusted unit NAV and make any `CapitalTracker.record_buy` instrumentation match the same convention.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_module",
  "name": "backtest_metrics_module",
  "source_extraction_ids": [
    "2bad360c24cf4e58ab82b7dbffc46037",
    "90e429f55a9b48059dfbcf02caa6e214"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->