# cyb signal（记录）
The CYB signal module configures and evaluates ChiNext Index buy and sell signals.

## Config Defaults
- `config/cyb.py` sets `CYB_BUY_PEG_HIST_MAX=2.2`, `CYB_BUY_MARKET_PE_PCT_MAX=60.0`, `CYB_BUY_MAX_ABOVE_LOW_PCT=0.06`, `CYB_BUY_LOW_LOOKBACK_DAYS=30`, `CYB_BUY_HIGH_LOOKBACK_DAYS=252`, `CYB_BUY_MID_RANGE_POSITION_PCT=0.45`, `CYB_BUY_MID_RANGE_MAX_ABOVE_LOW_PCT=0.06`, `CYB_BUY_TREND_MA_DAYS=BUY_TREND_MA_DAYS`, `CYB_BUY_TREND_SLOPE_LOOKBACK_DAYS=BUY_TREND_SLOPE_LOOKBACK_DAYS`, `CYB_BUY_TREND_MIN_MA_SLOPE_PCT=-0.015`, `CYB_BUY_TREND_DOWNTREND_MAX_RANGE_PCT=0.08`, and `CYB_BUY_NEAR_YEAR_LOW_RANGE_PCT=BUY_NEAR_YEAR_LOW_RANGE_PCT`.
- `config/cyb.py` sets `CYB_SELL_ENABLED=True`, `CYB_SELL_EXTREME_ENABLED=True`, `CYB_SELL_EXTREME_PE_SPLIT_PCT=85.0`, `CYB_SELL_EXTREME_PE_CLEAR_PCT=95.0`, `CYB_SELL_EXTREME_GAIN_MIN_PCT=0.50`, `CYB_SELL_EXTREME_TRAIL_DRAWDOWN_PCT=0.15`, `CYB_SELL_COST_LOOKBACK_DAYS=252`, and `CYB_SELL_STAGES` entries `{"gain_pct": 0.50, "fraction_of_initial": 1 / 3}` and `{"gain_pct": 1.00, "fraction_of_initial": 1 / 3}`.

## Signal Evaluation
- `cyb_signal.py` imports `CYB_SELL_EXTREME_ENABLED`, `CYB_SELL_EXTREME_GAIN_MIN_PCT`, `CYB_SELL_EXTREME_PE_CLEAR_PCT`, `CYB_SELL_EXTREME_PE_SPLIT_PCT`, `CYB_SELL_EXTREME_TRAIL_DRAWDOWN_PCT`, `CYB_SELL_STAGES`, and `trailing_sell_hit`; it defines `compute_peg(pe, growth_rate)` at line 50 and `_snapshot_first(snapshot, *names)` at line 57.
- `cyb_valuation_sell_decision(snapshot)` is defined at line 75 and checks `CYB_SELL_EXTREME_ENABLED` and `trailing_sell_hit`; `cyb_valuation_sell_fn(snapshot)` is at line 104, `evaluate_cyb_signal(snapshot)` at line 115, and line 226 falls back to `CYB_SELL_STAGES[0]["gain_pct"]` or `0.50` when stages are absent.
- `format_cyb_section(snapshot, signal_eval)` is at line 259 and `format_cyb_report(snapshot, section)` at line 321.

## Buy Decision Logic
- `evaluate_cyb_signal(snapshot)` composes `is_buy` from PEG on 5-year growth (`peg_hist_ok` when `peg_historical <= CYB_BUY_PEG_HIST_MAX`), price position (`price_position_ok(pct_above_low, max_above_low)`), and market PE percentile (`market_ok`), with `max_above_low` from `effective_max_above_low_pct`; its docstring names PEG + price position + MA trend, but MA trend is display-only.
- Market PE gate: `market_limit=CYB_BUY_MARKET_PE_PCT_MAX`; if `market_limit<=0` the gate is skipped (`market_ok=True`, `applicable=False`); otherwise `market_pe_percentile` must be a valid non-NaN value `<= market_limit`, and missing/invalid values fail.
- After the buy conditions pass, `is_buy` can still be vetoed by `rebuy_allowed_after_take_profit(close, cost_basis=recent_signal_buy_avg, peak_price=peak_since_last_buy, max_gain_pct=SELL_REBUY_MAX_GAIN_PCT, first_stage_gain_pct=CYB_SELL_STAGES[0]["gain_pct"] or 0.50, gate_enabled=SELL_REBUY_GATE_ENABLED)`; a False result sets `is_buy=False`.
- For codes 399006/000688, a "回撤加码" (drawdown add-on) criterion from `drawdown_amount_multiplier`/`format_drawdown_pct` shows `>20%→2x`, `>30%→3x` (strictly greater); it is display-only and excluded from scoring and `is_buy`.
- `score` counts passed criteria after filtering by `applicable`.

<!-- MEMORY_FIELDS
{
  "category": "software_component",
  "name": "cyb_signal",
  "source_extraction_id": "ec7b5bf8a3f74607b2e5c24901dfd72b",
  "peer_id": "github.com-tyvt-fund",
  "version": 2,
  "memory_type": "entities"
}
-->