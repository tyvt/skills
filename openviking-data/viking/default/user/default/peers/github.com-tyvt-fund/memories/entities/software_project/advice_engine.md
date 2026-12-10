# Advice Engine（记录）


# Advice Engine
The advice engine computes and renders condition details and price-derived buy ceilings in the trading panel.

## Recompute Logic
- `_format_pct_threshold(value)` shows near-integer percentages without decimals and other thresholds with one decimal.
- Threshold helpers are `_max_close_above_low`, `_min_close_for_drawdown`, `_max_close_in_year_range`, and `_min_close_sell_above_low`; criterion generation points are `make_year_range_criterion`, `make_drawdown_from_high_criterion`, and `make_price_position_criterion`; callers include `cn_broad_signal.py`, `core.py`, and `cyb_signal.py` (confirmed 2026-12-08).
- 于 2026-12-08 `config/price_position.py` set `BUY_NEAR_YEAR_LOW_DRAWDOWN_WAIVE_PCT` to 0.12 and `BUY_TREND_DOWNTREND_MAX_RANGE_PCT` to 0.10; buy-ceiling details gained derivation suffixes for low, high, and range conditions, so detail text explains the multiplier or range relation behind the ceiling.
- `web/advice_engine.js` recompute guards null/empty/non-finite thresholds, falls back to `state.config.US_TREND_STOP_NEAR_HIGH_PCT` then 0.05, defaults lookback to 252, extracts buy ceilings from detail text for low/high/range, preserves derivation suffixes, and shows trend details as drawdown plus required threshold only.
- 于 2026-12-08 `recomputeCondition(entry, code, live, baseClose)` was confirmed to depend on `entry.recompute.{high,low,threshold,lookback}` (fixed values computed at export from the base date) plus `live.price`; kind `trend_aux` returns the entry unchanged, and fallback pass logic is `live <= ceil` else `live/low - 1 <= 0.07` for low and `live <= ceilH` else `1 - live/high >= 0.1` for high.
- Because those recompute values are fixed at export time, the frontend cannot recompute historical window indicators from arbitrary historical prices; Python must pre-generate daily data at export time (confirmed 2026-12-08 as the only viable path).
- `export_advice_sqlite.py:45-100` `_config_payload()` sends buy-amount settings, `US_TREND_STOP_NEAR_HIGH_PCT`, dividend gates for `H30269`/`000922`/`930955`, `cn_broad` config and `addon_ladder` for `000688`, and `cyb` config plus `399006` `addon_ladder`; missing `cyb` config falls back to static conditions.

## Source and Sync
- `backtest_html.py:416,464` reads `web/advice_engine.js` and embeds it inline as a script.
- `daily_sync_and_regen.py` documents `python daily_sync_and_regen.py` for sync, judging, and condition regeneration, plus `--dry-run`; appended logs go to `output/daily_sync_and_regen.log` under ignored `output/`.

## Chart and Low-Point Metadata
- The trading-panel artifact has one chart: the backtest price curve in `output/backtest/trade_inception_present.html`, rendered by custom `SelfChart` (confirmed 2026-12-08); `price_position.py` already contains MA200 as a signal (confirmed 2026-12-08).
- `export_advice_sqlite.py:103-119` `_recompute_meta()` treats the condition name as authoritative for lookbacks; for names ending in `日低点` it parses `近(\d+)日低点`, uses that value or `low_lookback_days` or 90, and records `kind`, `lookback`, and `low` from `lookback_low_price`, because a stale fallback to 90 would conflict with the displayed name.


<!-- MEMORY_FIELDS
{
  "category": "software_project",
  "name": "advice_engine",
  "source_extraction_id": "c04f061417854464a1f83b96bbbd6bde",
  "peer_id": "github.com-tyvt-fund",
  "version": 2,
  "memory_type": "entities"
}
-->