# Dual-Innovation Drawdown Addon
The fund project applies drawdown-based buy-amount multipliers to STAR 50 (000688) and ChiNext (399006), replacing their prior legacy multiplier behavior.

## Ladder Rules
- Dual-innovation indices (000688, 399006): drawdown from the 252-day high strictly greater than 20% gives 2x, strictly greater than 30% gives 3x, otherwise 1x; equal-to-threshold does not trigger.
- Confirmed values: 399006 0.20->1.0, 0.21->2.0, 0.30->2.0, 0.31->3.0, None->1.0; 000688 0.25->2.0, 0.35->3.0.
- NDX still uses legacy scaling (0.25->1.5, 0.35->2.0); the old test asserting 000688 stayed legacy (0.31->1.5) was obsolete and updated.
- Dividend ladder stays separate: H30269/000922 strictly >10%->2x and >20%->3x; 930955 strictly >8%->2x with no 3x; None->1x.

## Implementation
- 2026-12-07: cn_broad_signal.py adds the addon row after scoring, so display_score increases by 1 (consistent with the dividend convention, accepted).
- config/buy_amount.py appends the dual-innovation ladder text to the amount note; export_advice_sqlite.py adds get_addon_ladder and addon_ladder fields to cn_broad and cyb config.
- tests/test_valuation_trend_sell.py: test_drawdown_bands_legacy_explicit_index was updated to the new spec and new dual-innovation cases were added.
- Step 5 decision: no frontend JS change. data.amount is the unbuffed base and is not shown in the card/live rows (renderAdviceCard uses conditions only, line 1102 shows only price); real amount display uses backend buy_amount_line, already multiplied, so changing JS would double-multiply (review P1).

## Validation
- Function assertions passed for 399006, 000688, H30269, NDX and None cases.
- pytest: initially 1 failed / 83 passed (legacy explicit-index test), then 85 passed after the test update.
- Full backtest regenerated output/backtest/trade_inception_present.html with the ladder in the amount note; results as of 2026-12-04.

<!-- MEMORY_FIELDS
{
  "category": "fund_feature",
  "name": "dual_innovation_addon",
  "source_extraction_id": "734ba10473fa4313b9e2bf67d28244dc",
  "version": 1,
  "memory_type": "entities"
}
-->