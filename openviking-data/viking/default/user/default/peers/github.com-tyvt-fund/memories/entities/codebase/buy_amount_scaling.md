# Buy Amount Scaling
On 2026-12-09, `buy_amount_change.py` scaled buy amounts by daily index moves and drawdown add-ons for the fund backtest and advice pipeline.

## Inputs And Multipliers
- `row_daily_change_pct(row)` reads `live_price_delta_pct` first, then `daily_change_pct`, then computes `close / close_prev - 1` when both close values are valid.
- `change_multiplier(daily_change_pct, sensitivity=None, min_mult=None, max_mult=None)` uses `amount = base * clamp(1 - sensitivity * daily_change, min, max)`, with defaults from `BUY_AMOUNT_CHANGE_SENSITIVITY`, `BUY_AMOUNT_CHANGE_MIN_MULT`, and `BUY_AMOUNT_CHANGE_MAX_MULT`; missing or NaN change returns `1.0`.
- A sensitivity of `10` makes a 3% fall produce `1.30x` and a 3% rise produce `0.70x`.

## Resolved Amounts
- `resolve_change_scaled_amount(base_amount, row, min_amount=10.0, index_code=None)` multiplies the daily-change multiplier by `drawdown_amount_multiplier(row_field(row, "pct_below_high"), index_code)` and returns `max(min_amount, round(base_amount * mult))`.
- `make_change_amount_fn(base_amount, panel=None, date_col="date", close_col="close", scale=1.0, index_code=None)` creates a backtest `amount_fn(row)` using effective base `base_amount * scale` and a panel-derived daily-change map keyed by `YYYY-MM-DD`.
- The generated function falls back from row fields to panel changes, applies the same drawdown multiplier, and enforces a `10.0` minimum amount.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "codebase",
  "name": "buy_amount_scaling",
  "source_extraction_id": "121bd8da6d7640c5810b3373ec182612",
  "version": 1,
  "memory_type": "entities"
}
-->