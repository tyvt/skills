# buy_amount_change.py
buy_amount_change.py is the fund repository helper that computes buy-amount multipliers from daily change percentages.

## Function
- `change_multiplier(daily_change_pct, *, sensitivity=None, min_mult=None, max_mult=None)` already exists and should be reused instead of extracting a new function from JS `changeMultiplierFromPct`.
- It computes `amount = base * clamp(1 - sensitivity * daily_change, min, max)` using `BUY_AMOUNT_CHANGE_*` config constants.

## Reuse Guidance
- With sensitivity=10, a 3% drop maps to 1.30× and a 3% rise maps to 0.70×.
- The function is the intended shared implementation for date-based multiplier generation in backtest HTML.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_file",
  "name": "buy_amount_change",
  "source_extraction_id": "d617b639fad84382a516af21d0e9c9c4",
  "version": 1,
  "memory_type": "entities"
}
-->