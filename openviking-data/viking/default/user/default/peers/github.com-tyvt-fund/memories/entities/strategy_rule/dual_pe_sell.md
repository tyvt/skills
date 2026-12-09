# Dual PE Sell
The dual-PE clear-sell rule is a high-priority sell rule in the fund backtest strategy.

## Trigger
- A clear sell occurs when the broad-market PE percentile is above 90% or the index's own PE percentile is above 90%.
- The rule ignores floating profit when deciding whether to clear a position.
- `DUAL_PE_CLEAR_SELL_PCT` defaults to 90.0 in `config/backtest_risk.py`.
- `DUAL_PE_CLEAR_SELL_ENABLED` defaults to True in `config/backtest_risk.py`.

## Code Usage
- The rule is referenced in both `cn_broad_signal.py` and `cyb_signal.py`.
- The threshold is treated as globally shared in the current code.
- The relevant code was scanned in `D:\repository\fund`.

## Evaluation
- It is more aggressive than layered extreme take-profit because it uses an OR condition and no profit filter.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "strategy_rule",
  "name": "dual_pe_sell",
  "source_extraction_id": "6c19059d8ef342cf90dacb29dbe735fd",
  "version": 1,
  "memory_type": "entities"
}
-->