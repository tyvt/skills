# Backtest Amount Helpers
The backtest amount helpers resolve simulated and charted amounts for per-index trades.

## Amount Resolution
- On 2026-12-08 `backtest_buy_signals.py:829 build_daily_table_range(...)` built daily date/close/buy/buy_amount rows by applying `_resolve_buy_mask(panel, sample, buy_fn, buy_mask_fn, index_code=...)`; callable amounts were resolved per row with `_resolve_row_buy_amount`, and `collect_daily_tables(...)` filtered uppercase index codes, simulated amounts with `_chart_simulate_amount`, and passed each config's `buy_fn`, `buy_mask_fn`, `date_col`, and `price_col`.
- On 2026-12-08 `backtest_buy_signals.py:518 _index_simulate_amount(code, amounts, panel, date_range, buy_fn, date_col="date")` parsed single-index backtest amounts: NDX/SPX return `US_DAILY_DCA_AMOUNT`; otherwise base from `get_backtest_buy_amount` (0 when base <= 0), using `resolve_simulate_amount` when `change_scale`/`tier_scheme`/`annual_budget` is set.
- `backtest_buy_signals.py:545 _chart_simulate_amount(...)` computes HTML chart amounts: NDX/SPX return `US_DAILY_DCA_AMOUNT`; otherwise base from `get_chart_buy_amount`.

## Helpers and Dispatch
- Relevant buy-mask helpers observed on 2026-12-08 were `_skip_or_excluded` (line 107), `_resolve_raw_buy_mask` (272), `_resolve_buy_mask` (283), and `_collect_buy_dates` (746).
- `backtest_buy_signals.py:49` sets `CN_BROAD_BACKTEST_INDICES = CN_BROAD_INDICES`; `:630` sets `US_INDEX_META = {"ndx": NDX_INDEX, "spx": SPX_INDEX}`.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_module",
  "name": "backtest_amount_helpers",
  "source_extraction_ids": [
    "2bad360c24cf4e58ab82b7dbffc46037",
    "90e429f55a9b48059dfbcf02caa6e214"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->