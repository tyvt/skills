# buy_amount_change.py
buy_amount_change.py is the fund repository helper that converts daily change percentages into buy-amount multipliers and live amount display lines.

## Functions
- `change_multiplier(daily_change_pct, *, sensitivity=None, min_mult=None, max_mult=None)` exists and should be reused instead of extracting a new function from JS `changeMultiplierFromPct`.
- `backtest_html.py` imports `buy_amount_change.change_multiplier`.
- `buy_amount_config.py` imports `format_change_amount_line`, `make_change_amount_fn`, `resolve_change_scaled_amount`, and `row_daily_change_pct` from this module.
- The function returns 1.0 when `daily_change_pct` is None or NaN; otherwise raw = 1.0 - sensitivity * daily_change_pct, clamped to [min_mult, max_mult].
- `daily_change_pct` is a decimal, so 0.03 means +3%.

## Calculation
- It computes `amount = base * clamp(1 - sensitivity * daily_change, min, max)` using `BUY_AMOUNT_CHANGE_*` config constants.
- With sensitivity=10, a 3% drop maps to 1.30x and a 3% rise maps to 0.70x.
- `sensitivity`, `min_mult`, and `max_mult` can be overridden per call.
- Default values come from `BUY_AMOUNT_CHANGE_SENSITIVITY`, `BUY_AMOUNT_CHANGE_MIN_MULT`, and `BUY_AMOUNT_CHANGE_MAX_MULT`.

## Reuse Guidance
- The function is the intended shared implementation for date-based multiplier generation in backtest HTML.
- `make_change_amount_fn` and `format_change_amount_line` support simulated and live buy amount display through `buy_amount_config.py`.


<!-- MEMORY_FIELDS
{
  "category": "code_file",
  "name": "buy_amount_change",
  "source_extraction_id": "43644dd0c2174e5d8fcd1be7b0c457dc",
  "peer_id": "github.com-tyvt-fund",
  "version": 2,
  "memory_type": "entities"
}
-->