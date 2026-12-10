# Sell Rule Implementation（记录）
The sell-rule implementation records the current implemented take-profit rule, its validation notes, and its display text.

## Current Sell Rule
- On 2026-12-08 the implemented sell rule was plan A: a single coarse trailing take-profit unified across three indices, selling when unrealized gain is at least 50%, drawdown from the holding peak is at least 15%, and holding is at least 90 days (`backtest_trade_signals.py:147`; `config/cyb.py:52` hardcodes 0.15, 0.50, and 90).
- The old valuation plus MA200-breakdown batch-sell logic was deleted (`valuation_trend_sell.py:3`), and `tests/test_sell_a_plan.py` tests boundary cases.
- `scripts/sensitivity_cyb_dual.py` records `_UNIFIED_SELL_TRAILING` as a module-level dict shared by ChiNext (399006) and STAR 50 (000688), so parameters are globally synced rather than isolated; valuation-extreme selling is enabled by default only for 000688, with 399006 marked N/A.

## Metrics Validation
- In `backtest_metrics.py`, `_attach_risk_metrics` computes `max_drawdown_pct` using `sell_fn` rather than `valuation_sell_fn`, so reported MDD is invariant to PE sell-rule changes (confirmed 2026-12-07); PE-sell sensitivity cases all showed MDD -60.01 for CYB and -46.24 for KC, so NAV-level drawdown (CapitalTracker) is needed to validate drawdown targets.

## Display Text
- On 2026-12-08 sell-rule display text feeding the markdown report came from `format_markdown` at `backtest_trade_signals.py:1083/:1158`: broad-market and ChiNext use batch take-profit plus trailing take-profit, ChiNext also adds valuation percentile/PEG, and US stocks use trailing take-profit plus valuation.
- The config snapshot displayed ChiNext as "valuation percentile (PE/PB ≥78%) + PEG ≥3.0 + 12% trailing take-profit" and US as "trailing take-profit + valuation"; the markdown also showed ChiNext sell as "valuation percentile (PE/PB ≥78%) + PEG ≥3.0 + 12% trailing take-profit" and NDX/SPX as "trailing take-profit + valuation".
- On 2026-12-08 the static `output/backtest/trade_inception_present.html` did not contain the Chinese text "移动止盈"; it embedded `sell_trailing_*` config fields including `sell_trailing_drawdown_pct` 0.125, `sell_min_unrealized_gain_pct` 0.5, and `sell_trailing_min_hold_days` 60.0.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "software_project",
  "name": "sell_rule_implementation",
  "source_extraction_id": "687e174e9de1485a96c74a79c68680c5",
  "version": 1,
  "memory_type": "entities"
}
-->