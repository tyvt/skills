# valuation_trend_sell.py
valuation_trend_sell.py contains the drawdown add-on multiplier logic used for fund buy amounts.

## Drawdown Multiplier
- `drawdown_amount_multiplier(pct_below_high, index_code=None)` returns the 252-day-high drawdown add-on multiplier.
- Dividend indices H30269, 000922, and 930955 always return 1.0 because their drawdown add-on was removed.
- Double-innovation indices 399006 and 000688 use `get_addon_ladder` with a 20%/30% ladder, strict > thresholds, and `pct_below_high` expressed as 0-1 decimals.
- Other indices or `index_code=None` keep the legacy 25%/35% ladder with >= thresholds.
- The legacy ladder returns 2.0 for drawdown >= 0.35, 1.5 for drawdown >= 0.25, and 1.0 otherwise; a None drawdown returns 1.0.

## Configuration
- The function imports `DIVIDEND_B_GATE_INDEX_CODES` and `get_addon_ladder` from `config`.
- A nearby formatting helper returns "—" for None, non-finite, negative, or greater-than-1 values and otherwise formats `value * 100` with one decimal and a percent sign.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_file",
  "name": "valuation_trend_sell",
  "source_extraction_id": "43644dd0c2174e5d8fcd1be7b0c457dc",
  "version": 1,
  "memory_type": "entities"
}
-->