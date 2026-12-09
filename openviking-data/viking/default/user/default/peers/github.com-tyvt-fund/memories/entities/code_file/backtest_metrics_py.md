# backtest_metrics.py
backtest_metrics.py is a Python module in the fund repository that computes backtest risk and return metrics.

## Purpose
- Path: D:\repository\fund\backtest_metrics.py.
- Computes Sharpe ratio, max drawdown, annualized return, capital time utilization, and XIRR for backtests.
- Defines `capital_utilization_pct` as None by default and, when computable, as `avg_deployed / total_bought * 100`; it is returned under the key `"capital_utilization_pct"`.
- Defines `unitized_nav(nav, cash_flows: pd.Series | None = None)` and computes strategy metrics with it when `cash_flows` is not None.
- Uses BACKTEST_RISK_FREE_RATE and BACKTEST_TRADING_DAYS_PER_YEAR from config.

## Drawdown Calculation
- max_drawdown_pct(nav) computes peak = nav.cummax(), dd = (nav - peak) / peak, and returns dd.min() * 100, with negative values indicating drawdown.
- compute_strategy_metrics calls max_drawdown_pct on the nav series returned by simulate_nav_series.
- simulate_nav_series builds each day's nav as cash + units * price, so injected buy capital is included in the series used for max drawdown.
- _daily_returns_with_cash_flows strips cash flows for Sharpe using returns = (nav - cf - prev) / prev.

<!-- MEMORY_FIELDS
{
  "category": "code_file",
  "name": "backtest_metrics_py",
  "source_extraction_id": "b718d6547ba340e4a87f1e0a5d425824",
  "peer_id": "github.com-tyvt-fund",
  "version": 2,
  "memory_type": "entities"
}
-->