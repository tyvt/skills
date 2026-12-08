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


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "trading_strategy",
  "name": "cyb_signal_config",
  "source_extraction_id": "359169f306e9480fa6fa4554f77b78f0",
  "version": 1,
  "memory_type": "entities"
}
-->