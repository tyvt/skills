# buy_amount_config.py
buy_amount_config.py resolves simulated and live buy amounts for the fund repository using base amounts, annual budgets, and daily-change scaling.

## Configuration and Imports
- `ALL_BUY_INDEX_CODES` is ("H30269", "000922", "930955", "000688", "399006", "NDX", "SPX").
- The module imports `format_change_amount_line`, `make_change_amount_fn`, `resolve_change_scaled_amount`, and `row_daily_change_pct` from `buy_amount_change`.
- `_change_scale_enabled(amounts)` honors `amounts["change_scale"]` when present; otherwise it uses `config.BUY_AMOUNT_CHANGE_SCALE_ENABLED`.

## Simulation
- `resolve_simulate_amount` returns 0 when `base_amt <= 0`.
- When annual budget is enabled, it uses `amounts["reference_by_code"][code]` as `reference_base` when available and delegates to `make_annual_amount_fn`.
- When daily-change scaling is disabled it returns `base_amt`; otherwise it delegates to `make_change_amount_fn` with `date_col`, `close_col="close"`, and `index_code=code`.

## Live Display
- `format_live_buy_amount_line` uses `format_change_amount_line` when `BUY_AMOUNT_CHANGE_SCALE_ENABLED` is true.
- Otherwise it formats the current close, previous close, and `live_price_delta_pct` into the live amount line.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_file",
  "name": "buy_amount_config",
  "source_extraction_id": "43644dd0c2174e5d8fcd1be7b0c457dc",
  "version": 1,
  "memory_type": "entities"
}
-->