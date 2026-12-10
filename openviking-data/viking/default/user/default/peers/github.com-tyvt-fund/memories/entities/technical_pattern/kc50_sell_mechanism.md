# KC50 Sell And Take-Profit Mechanism（记录）
Sci-Tech 50 (000688) take-profit configuration and sell decision logic in the fund project; dual-PE clear was enabled 2026-12-07 and the extreme-sell first tier was raised from 85 to 90 on 2026-12-08.

## Current Sell Configuration (as of 2026-12-09)
- Extreme-sell first tier sell_extreme_pe_split_pct=90: raised on 2026-12-08 from 85 as a 000688-only override (global default stays 85). Full sensitivity test showed a split-tier XIRR range of 2.05pp; 90 better fits the right-side preference of not readily giving up cheap chips and keeping about 80% of bull-market profit.
- Extreme clear tier sell_extreme_pe_clear_pct=95; minimum gain sell_extreme_gain_min_pct=0.50; base extreme trailing drawdown sell_extreme_trail_drawdown_pct=0.15.
- 000688 trailing take-profit sell_trailing_drawdown_pct=0.125 (12.5%), sell_trailing_min_hold_days=60, sell_min_unrealized_gain_pct=0.50; tiered sell_stages sell 1/3 of the initial position at +50% gain and another 1/3 at +80% gain.
- 000688 selling stays enabled (in sensitivity only 1 of 5 valid endpoints favored no-sell). Buy-side 000688 overrides: buy_market_pe_pct_max=50, percentile_min_days=250, buy_spread_percentile_min=64, buy_max_above_low_pct=0.07, buy_min_drawdown_from_high_pct=0.14, buy_max_year_range_pct=0.38.

## Sell Decision Logic
- cn_broad_valuation_sell_fn and evaluate_cn_broad_sell check dual-PE clear first, then ExtremeSellTracker; with selling disabled they fall back to legacy trailing (gain>=50% then drawdown>=15% from peak, hold>=90 days).
- pe_clear_sell_hit: market PE percentile and own PE percentile are OR-related, strictly greater than the threshold triggers a clear, and missing values are ignored; only both missing means no trigger; independent of cost or gain.
- ExtremeSellTracker: extreme-valuation clear (PE>=95% and gain>=50% -> sell 100%); valuation-split take-profit (PE>=90% and gain>=50% -> sell 50%, enter stage 1); post-A peak drawdown reaching the threshold clears the remainder (reason text still says "A后高点回撤15%清仓" though 000688 uses 12.5%).
- Repeated evaluation of the same row returns a cached result to avoid double-advancing state; gain<0 resets state.

## Early-Sell Question Background
- Assistant identified the dual-PE clear enabled 2026-12-07 as a likely source of the "selling too early" concern, noting KC50 sell point may have moved from 2025-11-21 to 2025-09-24 (about two months earlier), still pending confirmation.
- The investigation read real parameters in config/cn_broad.py, sell_trailing.py and cn_broad_signal.py; no scope expansion and no changes to the CYB gate.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "technical_pattern",
  "name": "kc50_sell_mechanism",
  "source_extraction_id": "6e68497b18ff450ca90b33cdb0588a9a",
  "version": 1,
  "memory_type": "entities"
}
-->