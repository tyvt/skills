# Buy Ceiling Calculation
The fund project's buy ceiling shown in criterion details is the lookback low raised by the max_above_low_pct threshold.

## Formula
- The ceiling equals the lookback low multiplied by (1 + max_above_low_pct); the confirmed example is 2,401.94 = 2,183.58 × 1.10.
- 2,183.58 is the 30-day low and 10% is the threshold, so the displayed ceiling is the 30-day low raised by 10%.
- The detail text shows the ceiling and the low but not how the ceiling is derived, which caused user confusion.

## Code Locations
- Generated in price_position.py by make_price_position_criterion, which formats a detail line with the close, lookback low, and a buy ceiling computed by _max_close_above_low.
- Parsed in web/advice_engine.js by extractCeil, which extracts the ceiling number from the detail text for the live-price comparison and re-display.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "fund_project",
  "name": "buy_ceiling_calculation",
  "source_extraction_id": "d2a5f426893f4f10af9faaba4120efba",
  "version": 1,
  "memory_type": "entities"
}
-->