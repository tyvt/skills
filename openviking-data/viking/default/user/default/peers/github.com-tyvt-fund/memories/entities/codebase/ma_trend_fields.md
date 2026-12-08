# MA Trend Fields
The fund repository uses `ma_slope_pct` and `below_ma` as moving-average trend fields for panels, signal scoring, and backtests.

## Field Meaning And Calculation
- `price_position.py:122` describes the panel fields as moving-average trend columns: `ma_slope_pct` is the N-day MA change rate and `below_ma` marks close below MA.
- `price_position.py:128` normalizes `ma_slope_pct` with `pd.to_numeric`; `price_position.py:131` computes `below_ma` as `out[close_col].astype(float) < ma`.
- `live_snapshot.py:150` computes `out["ma_slope_pct"]` with `ma_slope_for_simulated_close`; `live_snapshot.py:159` sets `below_ma` to `live_close < ma_val` when `ma_val` exists, otherwise preserves the current value.
- `drop_to_buy.py:318` and `drop_to_buy.py:464` assign `ma_slope` to `ma_slope_pct`; `drop_to_buy.py:405` calls `ma_slope_for_simulated_close` for simulated closes.

## Data Reads And Snapshots
- `cn_broad_data.py:216-218` reads `ma_slope_pct` as float when not null; `cn_broad_data.py:221-222` reads `below_ma` as bool when not null; `cn_broad_data.py:252` includes `ma_slope_pct` in row fields.
- `cyb_data.py:427-428` reads `ma_slope_pct` as float when not null; `cyb_data.py:432-433` reads `below_ma` as bool when not null; `cyb_data.py:463` includes `ma_slope_pct` in row fields.
- `us_index_data.py:681-683` reads `ma_slope_pct` as float when not null.
- `signal_scoring.py:97` reads `slope = snapshot.get("ma_slope_pct")`.

## Backtest And Configuration
- `backtest_buy_signals.py` reads `ma_slope_pct` from rows at lines 491, 512, 702, and 791.
- `backtest_trade_signals.py` reads `ma_slope_pct` at lines 306 and 332 and `below_ma` at line 333.
- `config/cn_broad.py:37` maps `buy_trend_min_ma_slope_pct` to `BUY_TREND_MIN_MA_SLOPE_PCT`; `config/cn_broad.py:89` sets the default to -0.02.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "codebase",
  "name": "ma_trend_fields",
  "source_extraction_id": "353b790066ed4e28abb37a8386a901e9",
  "version": 1,
  "memory_type": "entities"
}
-->