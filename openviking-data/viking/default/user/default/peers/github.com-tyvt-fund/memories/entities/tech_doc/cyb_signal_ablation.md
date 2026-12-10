# ChiNext signal ablation task（记录）
The user requested an ablation test of the indicators used for the two ChiNext-style indices in the fund repository on 2026-12-07, and exploration identified the buy-signal components and index scope.

## Request and Scope
- On 2026-12-07 the user asked to run an ablation test on the indicators of "创业板两个指数" (the two ChiNext indices) in the fund repository.
- The shared CYB signal path handles `399006` (创业板指/ChiNext Index; data start 20100601) and `000688` (科创50/STAR 50); both are checked by `snapshot.get("code") in ("399006", "000688")` in `cyb_signal.py:199` and `cn_broad_signal.py:243`.
- `000688` is STAR 50, not strictly a ChiNext index, so the exact meaning of "two ChiNext indices" was still being clarified at the end of the session.

## Buy-Signal Logic to Ablate
- `evaluate_cyb_signal` in `cyb_signal.py` combines PEG (near-5-year growth), price position, and MA trend for buy decisions.
- `compute_peg(pe, growth_rate)` returns `pe / (growth_rate * 100)`, or None when pe/growth_rate is missing or growth_rate <= 0; growth is resolved by `resolve_cyb_historical_growth`.
- A market absolute-valuation veto gate uses `000906` (中证全指/CSI All Share) PE percentile as a one-vote veto; a threshold <= 0 disables the gate entirely.
- Relevant CYB config constants include `CYB_BUY_PEG_HIST_MAX`, `CYB_BUY_MAX_ABOVE_LOW_PCT`, `CYB_BUY_MARKET_PE_PCT_MAX`, `CYB_BUY_NEAR_YEAR_LOW_RANGE_PCT`, plus mid-range and near-year-low price-position relaxes.

## Existing Ablation Framework
- `scripts/ablation_price_gate.py` (dividend price-position gate ablation using a worker subprocess and a monkey-patch of `dividend_data.is_buy_signal_row`) and its result `output/ablation/price_gate_ablation.md` are the existing template and artifact to reuse (details in the price_position_ablation entity).

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "tech_doc",
  "name": "cyb_signal_ablation",
  "source_extraction_id": "64deed26d5d34b6fab9a4fadc85f0ac4",
  "version": 1,
  "memory_type": "entities"
}
-->