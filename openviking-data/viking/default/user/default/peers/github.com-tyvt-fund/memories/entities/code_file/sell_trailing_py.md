# sell_trailing.py
sell_trailing.py is a fund repository Python file implementing trailing-sell logic with average-cost tracking.

## Average Cost
- Computes `avg_cost = cost_basis / units` when units > 0, otherwise None (line 246).
- Uses `avg_cost` for `val_cost` (line 253) and for `gain = (price - avg_cost) / avg_cost` only when `avg_cost > 0` (line 267).

## Cost Basis Handoff
- Passes `cost_basis=avg_cost` on partial sells when units are exhausted and trailing is enabled and avg_cost exists (lines 293-296).
- Passes `cost_basis=avg_cost` on a buy when units > 0 and avg_cost exists (lines 304-307).

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_file",
  "name": "sell_trailing_py",
  "source_extraction_id": "b718d6547ba340e4a87f1e0a5d425824",
  "version": 1,
  "memory_type": "entities"
}
-->