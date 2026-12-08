# valuation_trend_sell.py
A fund repository module that calculates 252-day-high drawdown addon multipliers.

## Description
- Located at D:\repository\fund\valuation_trend_sell.py; the provided excerpt covers lines 20-46 of 46.
- Defines drawdown_amount_multiplier(pct_below_high, index_code=None) for 252-day-high drawdown addon multipliers.
- Converts pct_below_high with _num and returns 1.0 when the value is None.

## Ladder Rules
- Imports get_addon_ladder from config and uses index_code-specific ladders when available.
- The dividend indices H30269, 000922, and 930955 use the index-specific B ladder.
- The 399006 and 000688 indices use a 20%/30% ladder with strict > thresholds and 0-1 decimal input.
- Other indices, or index_code=None, keep the legacy 25%/35% >= ladder for backward compatibility.

## Legacy Multipliers
- With a custom ladder, the function returns the multiplier for the first threshold where drawdown > threshold, otherwise 1.0.
- With the legacy ladder, drawdown >= 0.35 returns 2.0.
- With the legacy ladder, drawdown >= 0.25 returns 1.5.
- Otherwise the function returns 1.0.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_module",
  "name": "valuation_trend_sell",
  "source_extraction_id": "93018c9fbd23497597532f05ae5bc891",
  "version": 1,
  "memory_type": "entities"
}
-->