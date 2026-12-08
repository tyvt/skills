# sell_trailing.py
This module implements trailing sell logic and valuation-sell hooks for the fund backtest engine.

## Description
- The script is located at D:\repository\fund\sell_trailing.py.
- `simulate_trades_trailing` iterates sample rows, converts each row to a dict, and reads price from the configured value column and date from `_dt`.
- It supports buy functions, valuation sell functions, staged partial sells, and trailing stop exits.

## Sell Hook Inputs
- When `valuation_sell_fn` is present, the engine injects `recent_signal_buy_avg`, `peak_since_last_buy`, `cost_basis`, and `peak_price` into `val_row`.
- Empty positions pass cost 0 so the extreme tracker clears stale stage state before the next position.
- The engine normalizes the sell function result into `val_is_sell` and `val_fraction`.

## Trade Behavior
- A valuation sell with fraction at least 1.0 triggers a full sell; a fraction greater than 0 and less than 1.0 triggers a partial sell.
- Without `valuation_sell_fn`, staged sells and trailing drawdown logic are used.
- Rebuys after take-profit can be blocked by `rebuy_allowed_after_take_profit` using gain and stage-trigger state.
- Metrics returned include buy_count, sell_count, total_bought, total_sold, final_units, final_price, final_date, final_value, profit, and return_pct.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_module",
  "name": "sell_trailing",
  "source_extraction_id": "869d37ae4c644e6f87c8216ddaac6190",
  "version": 1,
  "memory_type": "entities"
}
-->