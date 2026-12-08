# cyb signal strategy
The ChiNext Index (399006) signal strategy in the fund repository combines PEG, price position, and MA trend for buys with a trailing take-profit for sells.

## Scope
- Thresholds are defined in `config/cyb.py` via `_env_float`/`_env_int`/`_env_bool`, so environment variables can override them.
- Buys use PEG (near 5-year growth) + price position + MA trend; sell logic lives in `cyb_signal.py`.

## Buy Valuation and Growth
- `CYB_EXPECTED_GROWTH` default 0.3906; `CYB_HISTORICAL_GROWTH` fallback 0.1663 with auto CAGR enabled (`CYB_HISTORICAL_GROWTH_AUTO=True`) over `CYB_HISTORICAL_GROWTH_YEARS=5`, requiring `CYB_HISTORICAL_GROWTH_MIN_DAYS=756`, floored at `CYB_HISTORICAL_GROWTH_FLOOR=0.1663`.
- Auto CAGR prefers panel rolling 5-year earnings CAGR (close/PE); the floor defaults to the fallback to avoid tightening PEG below the original strategy.
- `CYB_ROE_AVG` default 0.1229; `CYB_BUY_PEG_HIST_MAX` default 2.2, tightened because 2016-2025 ChiNext Sharpe was low (0.41) with large drawdowns.
- Market valuation gate `CYB_BUY_MARKET_PE_PCT_MAX` default 60.0 uses all-market 000906 CSI All Share PE percentile; <=0 disables the gate.
- Percentile settings: `CYB_PERCENTILE_WINDOW=2520`, `CYB_DIV_PERCENTILE_WINDOW=1260`, `CYB_PERCENTILE_MIN_DAYS=120`.

## Buy Price and Trend
- Price/position: `CYB_BUY_MAX_ABOVE_LOW_PCT=0.06`, `CYB_BUY_LOW_LOOKBACK_DAYS=30`, `CYB_BUY_HIGH_LOOKBACK_DAYS=252`, `CYB_BUY_MID_RANGE_POSITION_PCT=0.45`, `CYB_BUY_MID_RANGE_MAX_ABOVE_LOW_PCT=0.06`.
- Trend: `CYB_BUY_TREND_MA_DAYS` and `CYB_BUY_TREND_SLOPE_LOOKBACK_DAYS` inherit `config/price_position.py` values; `CYB_BUY_TREND_MIN_MA_SLOPE_PCT=-0.015`, `CYB_BUY_TREND_DOWNTREND_MAX_RANGE_PCT=0.08`, `CYB_BUY_NEAR_YEAR_LOW_RANGE_PCT` inherits the price_position value.

## Sell Rules
- Sells use a single coarse trailing take-profit (A scheme, hardcoded 0.15/0.50/90, see `cyb_signal.py`); `CYB_SELL_ENABLED=True`.
- Dual-layer extreme take-profit is disabled (`CYB_SELL_EXTREME_ENABLED=False`) because in 8 endpoint sensitivity backtests "no sell" was better in 6/8 cases (75%); valuation-extreme sell points hurt returns, so the trailing fallback is kept and `CYB_SELL_ENABLED` must not be fully disabled.
- Extreme parameters when enabled: `CYB_SELL_EXTREME_PE_SPLIT_PCT=85.0`, `CYB_SELL_EXTREME_PE_CLEAR_PCT=95.0`, `CYB_SELL_EXTREME_GAIN_MIN_PCT=0.50`, `CYB_SELL_EXTREME_TRAIL_DRAWDOWN_PCT=0.15`, `CYB_SELL_COST_LOOKBACK_DAYS=252`.
- `CYB_SELL_STAGES` = [{"gain_pct": 0.50, "fraction_of_initial": 1/3}, {"gain_pct": 1.00, "fraction_of_initial": 1/3}].
- 000688 (STAR 50) goes through the `cn_broad` branch and is not affected by these keys; to restore old behavior set `CYB_SELL_EXTREME_ENABLED=1`.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "trading_strategy",
  "name": "cyb_signal_strategy",
  "source_extraction_id": "505df8873e514ab4baea1bf8e9eed2bc",
  "version": 1,
  "memory_type": "entities"
}
-->