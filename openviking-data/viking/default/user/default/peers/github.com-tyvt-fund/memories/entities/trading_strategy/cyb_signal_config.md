# CYB Signal Config
Configuration for the ChiNext Index signal thresholds in the fund repository.

## Description
- Expected growth is 0.3906; historical growth fallback is 0.1663.
- Automatic historical growth is enabled with a 5-year window, 756 minimum days, and a 0.1663 floor; it prefers panel rolling 5-year earnings CAGR from close/PE, and the floor can be lowered to 0.10 if stricter low-growth behavior is desired.
- ROE average is 0.1229; the historical PEG buy maximum is 2.2.
- The 2016-2025 ChiNext Index had a low Sharpe ratio of 0.41 and large drawdown, so buy rules were tightened.

## Buy Thresholds
- The market PE percentile gate uses the 000906 CSI All Share Index with upper limit 60.0; values <=0 disable the gate.
- Percentile settings use a 2520-day window, 1260-day dividend percentile window, and 120-day minimum.
- Buy price rules use 0.06 max above low, 30-day low lookback, 252-day high lookback, 0.45 mid-range position, 0.06 mid-range max above low, and imported near-year-low range.
- Trend rules use imported MA days and slope lookback, minimum MA slope -0.015, and maximum downtrend range 0.08.

## Sell Thresholds
- CYB_SELL_ENABLED defaults to True; the single coarse trailing take-profit plan A uses hardcoded 0.15/0.50/90 in cyb_signal.py:87, and the entire sell path must not be disabled.
- Extreme sell is disabled by default for 399006; restoring old behavior requires CYB_SELL_EXTREME_ENABLED=1.
- Extreme sell parameters are PE split percentile 85.0, PE clear percentile 95.0, minimum gain 0.50, trailing drawdown 0.15, and cost lookback 252 days.
- CYB_SELL_STAGES has two stages: 0.50 gain and 1.00 gain, each selling one third of initial holdings.
- 000688 follows the cn_broad branch and is not affected by CYB_SELL_EXTREME_ENABLED; in 8 endpoint sensitivity backtests, not selling was better in 6/8 cases (75%).

## Global Price-Position Defaults
- `config/price_position.py` defaults: `BUY_RANGE_LOOKBACK_DAYS=252`, `BUY_MAX_YEAR_RANGE_PCT=0.58`, `BUY_NEAR_YEAR_LOW_RANGE_PCT=0.20`, `BUY_NEAR_YEAR_LOW_SPREAD_RELAX=10`, `BUY_NEAR_YEAR_LOW_PE_RELAX=12`, `BUY_NEAR_YEAR_LOW_ABOVE_LOW_RELAX=0.04`, `BUY_NEAR_YEAR_LOW_DRAWDOWN_WAIVE_PCT=0.12`, `BUY_TREND_MIN_MA_SLOPE_PCT=-0.02`, and `BUY_TREND_DOWNTREND_MAX_RANGE_PCT=0.10`.
- `effective_max_above_low_pct` defaults are `near_threshold=0.15`, `near_low_relax=0.0`, `mid_range_threshold=0.35`, and `mid_range_cap=0.02`; near-year-low adds `near_low_relax`, mid/high range caps at `mid_range_cap`, otherwise the base cap is used.
- The take-profit rebuy gate uses `SELL_REBUY_MAX_GAIN_PCT` and `SELL_REBUY_GATE_ENABLED`.
- In the 2026-12-09 review, code showed `CYB_BUY_LOW_LOOKBACK_DAYS=30` while the 2026-12-05 memo used 90; the 12-05 and 12-06 backtest baselines recorded 556 and 786 buys respectively.

<!-- MEMORY_FIELDS
{
  "category": "trading_strategy",
  "name": "cyb_signal_config",
  "source_extraction_id": "ec7b5bf8a3f74607b2e5c24901dfd72b",
  "peer_id": "github.com-tyvt-fund",
  "version": 2,
  "memory_type": "entities"
}
-->