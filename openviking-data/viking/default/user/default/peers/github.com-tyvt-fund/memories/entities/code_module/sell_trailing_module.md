# Sell Trailing Module
Shared module in the fund repository for cost-basis-tracked trailing take-profit sell signals.

## Purpose
- The sell_trailing.py module implements trailing take-profit sell points shared by backtesting and live trading.
- simulate_trades_trailing simulates daily buys and uses trailing take-profit first, with optional valuation sell points.
- It imports _cooldown_buy_fn, _filter_panel, and _resolve_buy_amount from backtest_trade_signals, and applies _cooldown_buy_fn when index_code and buy_fn are provided.

## Helpers
- row_field reads fields from both DataFrame.iterrows Series and itertuples namedtuple rows.
- attach_buy_signal_column computes a reusable buy-signal column named _is_buy_signal using itertuples for speed.
- compute_recent_signal_buy_avg_from_column averages closes on buy-signal days in the recent lookback window, default 252 days.
- compute_peak_since_last_buy_from_column finds the highest close since the latest buy signal; last_buy_date_from_column and last_buy_signal_price_from_column return the latest buy details.
- _normalize_sell_result converts None, bool, and dict outputs into (is_sell, fraction) pairs, with bool True mapping to 1.0 and None mapping to (False, 0.0).

## Rebuy Rules
- rebuy_allowed_after_take_profit defaults to max_gain_pct 0.30 and first_stage_gain_pct 0.50.
- After staged take-profit or a peak gain reaching 0.50, rebuy is allowed only when current gain is <= max_gain_pct.
- When cost basis is missing or nonpositive, when gate_enabled is False, or when no take-profit condition has activated, rebuy is not blocked.
- After clearing a position, callers must clear stages to restore buying.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_module",
  "name": "sell_trailing_module",
  "source_extraction_id": "359169f306e9480fa6fa4554f77b78f0",
  "version": 1,
  "memory_type": "entities"
}
-->