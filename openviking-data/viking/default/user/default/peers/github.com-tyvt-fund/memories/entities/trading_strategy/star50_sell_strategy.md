# STAR 50 Sell Strategy
The STAR 50 sell strategy in the fund backtest code has three sell layers.

## Sell Layers
- The first layer is the high-priority dual-PE clear-sell rule.
- The second layer sells 50% when the PE percentile is at least 90% and floating profit is at least 50%.
- The second layer clears the position when the PE percentile is at least 95%.
- The second layer clears on a 15% drawdown from the A high.
- The old trailing-take-profit fallback is no longer effective.

## Backtest Results
- A 2026-12-06 system test covered 2015, 2021, and September 24 market segments and six variants: valuation, trailing, moving average, A, B, and C.
- The test concluded that later-sell changes were worse than the current rules.
- The current rules produced STAR 50 net value 1.50 and maximum drawdown -18%, described as the best overall result.

## Dated Changes
- On 2026-12-07, enabling dual-PE clear sell moved the STAR 50 sell point from 2025-11-21 to 2025-09-24.
- On 2026-12-08, the extreme first-tier threshold changed from 85% to 90%.
- On 2026-12-08, the old trailing-take-profit fallback was removed from the panel.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "trading_strategy",
  "name": "star50_sell_strategy",
  "source_extraction_id": "6c19059d8ef342cf90dacb29dbe735fd",
  "version": 1,
  "memory_type": "entities"
}
-->