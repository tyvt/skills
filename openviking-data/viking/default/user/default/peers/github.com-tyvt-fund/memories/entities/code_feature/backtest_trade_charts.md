# Backtest Trade Charts
The trade-chart path builds per-index backtest tables and generates the trading-panel report artifacts.

## Chart Data
- `backtest_trade_signals.py` `_backtest_cn_broad` passes `buy_fn`, `sell_fn`, `sell_on`, and trailing config into `_run_index_trades` and calls `_attach_risk_metrics`; the CYB path uses `_cyb_signal_fns()` and `CYB_SELL_ENABLED`.
- MA200 signal is defined in `config/price_position.py`.
- The K-line dashboards for 600900/003816 are in a different repository, not the fund repo.
- On 2026-12-08 `backtest_trade_signals.py:895 collect_trade_chart_tables(...)` built per-index trade chart tables with buy/sell markers, skipped zero simulated/base amounts, and appended sell dates via `_append_sell_dates_column` when `sell_dates_fn` was supplied.
- `collect_trade_chart_tables` required dividend panels to include `total_return_close` before adding them to chart dropdowns.

## Main Execution
- `backtest_trade_signals.py` main resolved `--amount`/ranking into `amounts`, ran `backtest_all`, printed tables, collected trade chart tables, formatted Markdown, and saved `trade_inception_present.md` plus optional HTML with `daily_tables`, title 'inception-to-present sub-index buy/sell backtest' (translated from Chinese), `format_backtest_amount_note(amounts)` subtitle, and `resolve_return_pct_by_code` return percentages.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_feature",
  "name": "backtest_trade_charts",
  "source_extraction_ids": [
    "2bad360c24cf4e58ab82b7dbffc46037",
    "90e429f55a9b48059dfbcf02caa6e214"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->