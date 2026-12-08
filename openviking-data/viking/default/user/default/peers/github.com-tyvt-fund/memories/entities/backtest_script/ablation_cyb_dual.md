# ablation_cyb_dual.py
This script runs indicator ablation tests for CYB (399006) and STAR 50 (000688) index backtests.

## Description
- The script is located at D:\repository\fund\scripts\ablation_cyb_dual.py.
- It uses independent worker subprocesses for each case.
- Each case sets environment variables or monkey-patches module constants before importing the backtest modules and running `backtest_all`.
- The script is designed not to change production code or default values.

## Backtest Scope
- It targets index codes 399006 and 000688.
- It sets LOOKAHEAD to 20.
- Sentinel values include HUGE_PCT=1e9, HUGE_POSITIVE=1e9, and HUGE_NEGATIVE=-1e9.

## Ablation Cases
- Baseline uses all default parameters and is marked quick.
- Buy-gate cases are no_peg, no_price, and no_market.
- Price-location subparameter cases are no_year_range, no_drawdown, no_trend, and no_mid_range; no_drawdown applies only to 000688.
- no_sell disables all selling via sell env flags and uses the no_trailing patch.
- no_extreme_sell disables only valuation extreme selling and keeps trailing take-profit.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "backtest_script",
  "name": "ablation_cyb_dual",
  "source_extraction_id": "869d37ae4c644e6f87c8216ddaac6190",
  "version": 1,
  "memory_type": "entities"
}
-->