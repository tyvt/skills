# cn broad signal
The CN broad signal module configures and evaluates broad-index buy and sell signals.

## Config Mapping
- `config/cn_broad.py:16-49` defines `_CN_BROAD_CFG_SUFFIX` for buy keys (`buy_spread_percentile_min`->`BUY_SPREAD_PERCENTILE_MIN`, `buy_require_spread`->`BUY_REQUIRE_SPREAD`, `buy_min_applicable_criteria`->`BUY_MIN_APPLICABLE_CRITERIA`, `buy_min_pass_score_floor`->`BUY_MIN_PASS_SCORE_FLOOR`, `percentile_window`->`PERCENTILE_WINDOW`, `percentile_min_days`->`PERCENTILE_MIN_DAYS`, `buy_max_above_low_pct`->`BUY_MAX_ABOVE_LOW_PCT`, `buy_low_lookback_days`->`BUY_LOW_LOOKBACK_DAYS`, `buy_high_lookback_days`->`BUY_HIGH_LOOKBACK_DAYS`, `buy_min_drawdown_from_high_pct`->`BUY_MIN_DRAWDOWN_FROM_HIGH_PCT`, `buy_max_year_range_pct`->`BUY_MAX_YEAR_RANGE_PCT`, `buy_near_year_low_range_pct`->`BUY_NEAR_YEAR_LOW_RANGE_PCT`, `buy_near_year_low_spread_relax`->`BUY_NEAR_YEAR_LOW_SPREAD_RELAX`, `buy_near_year_low_above_low_relax`->`BUY_NEAR_YEAR_LOW_ABOVE_LOW_RELAX`, `buy_near_year_low_drawdown_waive_pct`->`BUY_NEAR_YEAR_LOW_DRAWDOWN_WAIVE_PCT`, `buy_mid_range_position_pct`->`BUY_MID_RANGE_POSITION_PCT`, `buy_mid_range_max_above_low_pct`->`BUY_MID_RANGE_MAX_ABOVE_LOW_PCT`, `buy_range_lookback_days`->`BUY_RANGE_LOOKBACK_DAYS`, `buy_trend_ma_days`->`BUY_TREND_MA_DAYS`, `buy_trend_slope_lookback_days`->`BUY_TREND_SLOPE_LOOKBACK_DAYS`, `buy_trend_min_ma_slope_pct`->`BUY_TREND_MIN_MA_SLOPE_PCT`, and `buy_trend_downtrend_max_range_pct`->`BUY_TREND_DOWNTREND_MAX_RANGE_PCT`).
- It also maps sell/market keys (`sell_trailing_drawdown_pct`->`SELL_TRAILING_DRAWDOWN_PCT`, `sell_min_unrealized_gain_pct`->`SELL_MIN_UNREALIZED_GAIN_PCT`, `sell_trailing_min_hold_days`->`SELL_TRAILING_MIN_HOLD_DAYS`, `sell_cost_lookback_days`->`SELL_COST_LOOKBACK_DAYS`, `sell_extreme_enabled`->`SELL_EXTREME_ENABLED`, `sell_extreme_pe_split_pct`->`SELL_EXTREME_PE_SPLIT_PCT`, `sell_extreme_pe_clear_pct`->`SELL_EXTREME_PE_CLEAR_PCT`, `sell_extreme_gain_min_pct`->`SELL_EXTREME_GAIN_MIN_PCT`, `sell_extreme_trail_drawdown_pct`->`SELL_EXTREME_TRAIL_DRAWDOWN_PCT`, and `buy_market_pe_pct_max`->`BUY_MARKET_PE_PCT_MAX`); `_CN_BROAD_INT_KEYS` includes `buy_min_applicable_criteria`, `buy_min_pass_score_floor`, `percentile_window`, `percentile_min_days`, `buy_low_lookback_days`, `buy_high_lookback_days`, `buy_range_lookback_days`, `buy_trend_ma_days`, `buy_trend_slope_lookback_days`, `sell_trailing_min_hold_days`, and `sell_cost_lookback_days`.
- `_cn_broad_index_defaults(**overrides)` says it constructs complete default thresholds for one broad index, with five indices independent and only for initialization; shown defaults include `buy_spread_percentile_min: 55` and `buy_require_spread: True`.

## Signal Evaluation
- `cn_broad_valuation_sell_fn(index_code, snapshot)` checks cfg `sell_extreme_enabled`; `cn_broad_signal.py:50-59` imports `ExtremeSellTracker` and enables it with `pe_split_pct`, `pe_clear_pct`, `gain_min_pct`, and `trail_drawdown_pct` from cfg.
- `evaluate_cn_broad_sell` calls `trailing_sell_hit` with `trailing_drawdown_pct=0.15` and uses cfg `sell_extreme_enabled`.
- Buy evaluation lines 262-273 sets `base_buy` from `spread_ok` or not `buy_require_spread`, score >= need, total >= `buy_min_applicable_criteria`, then price position, drawdown from high, year range, and market checks; `buy_only` returns `{"is_buy": is_buy}` before sell evaluation.
- If buy and not `buy_only`, the rebuy gate uses `SELL_REBUY_GATE_ENABLED`/`SELL_REBUY_MAX_GAIN_PCT`, `sell_stages` first `gain_pct` or fallback `sell_min_unrealized_gain_pct`/0.50, and `rebuy_allowed_after_take_profit`; `is_sell = sell_eval["is_sell"] and not is_buy`, and `_resolve_cn_broad_signal_short` sets `signal_short`.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "software_component",
  "name": "cn_broad_signal",
  "source_extraction_id": "146647d4caf24f658cc6d4fca3c24572",
  "version": 1,
  "memory_type": "entities"
}
-->