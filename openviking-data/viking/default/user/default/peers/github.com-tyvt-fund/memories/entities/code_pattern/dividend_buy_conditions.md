# Dividend Buy Conditions
Dividend index buy decisions require all conditions to pass (one-veto logic); is_buy_signal() at dividend_data.py:223 reads thresholds through get_dividend_signal_config(index_code).

## Core Conditions
- spread > buy_spread_min (default 2.8%, config/dividend.py:25); spread_percentile >= buy_spread_percentile_min (documented default 38, :28); pe_percentile <= buy_pe_percentile_max (documented default 72, :31).
- pct_above_low <= buy_max_above_low_pct (default 5%, 90-day window, :49); pct_below_high >= buy_min_drawdown_from_high_pct (default 12%, 252-day window, :58).
- Dividend sustainability at dividend_data.py:298: PE >= 5.0 excludes false low PE from deteriorating earnings; dividend-yield spike multiple <= 1.50x excludes value traps from crash-driven yield increases.

## Exemptions And Tightening
- near_low (within one-year range low) relaxes the absolute spread threshold by -1.2 percentage points, spread percentile, PE percentile cap, and rise-from-low; extremely low absolute spread (<=5%) exempts the absolute spread hard threshold (dividend_data.py:248-261).
- Near one-year low exempts the "drawdown from high >=12%" rule (price_position.py:194); near one-year extreme low (<=10%) exempts the 1.5x yield-spike check but keeps the PE lower bound (config/dividend.py:84).
- Range position >35% tightens the maximum rise-from-low to 2% to avoid chasing rebounds (price_position.py:207).

## Configuration And Overrides
- Per-index suffix overrides include BUY_SPREAD_MIN, BUY_SPREAD_PERCENTILE_MIN, BUY_PE_PERCENTILE_MAX, and related settings (config/dividend.py:88); H30269, 930955, and 931446 historically had different thresholds.
- Environment variables use DIVIDEND_{suffix} or DIVIDEND_{index_code}_{suffix}, such as DIVIDEND_H30269_BUY_SPREAD_PERCENTILE_MIN; get_dividend_signal_config reads os.environ dynamically each call, so subprocess values take effect.
- Common A/B variables include DIVIDEND_BUY_SPREAD_PERCENTILE_MIN, DIVIDEND_BUY_LOW_LOOKBACK_DAYS (default 90), and DIVIDEND_BUY_MAX_ABOVE_LOW_PCT; mid/high-range tightening uses DIVIDEND_BUY_MID_RANGE_MAX_ABOVE_LOW_PCT.
- config/dividend.py uses per-index split thresholds for H30269; comments state defaults were tuned by a 2016-2025 backtest: spread 2.8%, H30269 spread percentile 40 and PE 74.

## Current State
- 2026-12-05 A/B3 (commit 0952cb4) changed H30269 and 000922 buy_max_above_low_pct from 0.06 to None (config/dividend.py:124-138), disabling the near-90-day low condition and making price_position_ok always True; PE percentile 74, spread percentile 40, and 252-day high drawdown 0.10 stayed unchanged, and A/B1 did not change.
- The 2026-12-05 full-window A/B3 conclusion recorded that removing the near-90-day low condition is redundant for H30269 and 000922; 000922 initially reused H30269's four settings and 930955 initially reused 000922's four settings pending separate tuning.
- config/dividend.py sets DIVIDEND_B_GATE_INDEX_CODES to ("H30269", "000922", "930955") and threshold ladders H30269 ((0.20, 3.0), (0.10, 2.0)), 000922 ((0.20, 3.0), (0.10, 2.0)), and 930955 ((0.08, 2.0),).
- Dividend indices have buy thresholds only; selling does not use this logic (config/dividend.py:22). Historical 3.4% to 3.0% values are old thresholds; the current default is 2.8%; the 2026-12-06 new-rule A/B did not change production code (add-on ladder is tracked separately).

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_pattern",
  "name": "dividend_buy_conditions",
  "source_extraction_id": "d5ca2fab094f44ceb2d2dae2544ec237",
  "version": 1,
  "memory_type": "entities"
}
-->