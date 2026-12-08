# CYB Dual-Index Ablation
The CYB dual-index ablation in `D:\repository\fund` covers 399006 (ChiNext) and 000688 (STAR 50).

## Plan and Artifacts
- Plan: `D:\plan\fund\session-cyb-dual-index-ablation-20261207.md`.
- Scripts `D:\repository\fund\scripts\ablation_cyb_dual.py` and `scripts\ablation_cyb_sell_sensitivity.py` use subprocess env/monkey-patch injection without production changes; syntax check passed; no npm baseline.
- Results `output/ablation/cyb_dual_index_ablation.md` and `output/ablation/cyb_dual_sell_sensitivity.md` are gitignored; only scripts remain untracked new files.
- `cn_broad_signal.py` scan found `evaluate_cn_broad_buy`, `evaluate_cn_broad_sell`, `cn_broad_valuation_sell_fn`, and mask/format helpers; `evaluate_cn_broad_buy(snapshot, *, buy_only=False)` needs keyword-only `buy_only` because positional use errors.

## Backtest and Technical State
- CYB path uses `panels.cyb_panel()`, `CYB_INDEX["code"]`, `get_backtest_buy_amount`, `_cyb_signal_fns()`.
- CYB trades are skipped by `_skip_or_excluded_trade(... has_sell=CYB_SELL_ENABLED ...)`, resolved by `_resolve_trade_amount`, executed by `_run_index_trades(... CYB_SELL_ENABLED, trailing_cfg=_cyb_trailing_cfg())`.
- `_attach_risk_metrics` attaches risk metrics; trade stats include `return_pct`; result objects expose `buy_count`, `max_drawdown_pct`, `xirr_pct`, `annualized_return_pct` (confirmed at `scripts\ablation_price_gate.py:62-74`).
- On 2026-12-07, `backtest_trade_signals.py:396` said `has_sell=False` means buy-and-hold only; `CYB_SELL_ENABLED` passed at :662/:701, so sell-off means buy-and-hold, not removed sell logic.
- 2026-12-07 scan: `ma_slope_pct` in `signal_scoring.py:97` `_trend_component` and `compute_signal_strength` at :129; `signal_enrich.py:26` imports `compute_signal_strength` and `detect_near_buy`, so `ma_slope_pct` is not purely display-only until checked.

## Gate Results
- 12 cases used full history (each index base date to present, ~3 minutes); trigger-diff window 20 trading days; deltas relative to baseline.
- Price-position gate matters most: disabling gave 399006 buys +218 / XIRR -0.29pp and 000688 buys +222 (+69%) / XIRR -2.82pp; both worsened, keep it.
- Broad PE percentile gate stable/effective: disabling gave both indices buys +49, XIRR -0.21pp / -1.57pp.
- PEG only affects 399006: disabling gave buys +407, XIRR -1.04pp, drawdown worsened 3.98pp; 000688 uses stock-bond spread with no PEG, 0 change.
- Price-position sub-params mostly inert: no_drawdown/no_trend/no_mid_range 0 change both; `cyb_signal.py:214-218` `is_buy` uses only PEG + price position + broad PE; `below_ma`/`pct_below_high` display-only for `is_buy`; only `no_year_range` weakly affected 000688 (+12 buys, XIRR -0.04pp).

## Sell Side and Follow-Up
- Sell side: only valuation-extreme sell is effective (`no_extreme_sell`=`no_sell`); loose/strict trailing equal baseline; trailing at `{}`/0.15/0.25 unchanged sell_count/XIRR because one valuation sell clears all holdings at `backtest_trade_signals.py:459` (`units = 0.0`), making trailing a fallback, not dead code.
- Valuation sell was a negative contributor in the single-endpoint run: disabling gave 399006 XIRR +0.72pp and 000688 +0.35pp; the 2026-12-07 recheck still found 399006 at 6/8 endpoints but 000688 endpoint-biased at 1/5, so sell handling must be index-specific and blanket `CYB_SELL_ENABLED=False` would hurt 000688.
- 399006 had weak timing value (20-day forward trigger diff -0.22%, buy days slightly worse) vs 000688 +1.35%; baseline buys 879/320 differed from README:296-297's 3913/1467 because README includes multi-tier additions and different start points, as noted in the report.
- 2026-12-07 plan: disable valuation sell only for 399006, keep 000688 unchanged, keep `CYB_BUY_MID_RANGE_*` because `effective_max_above_low_pct()` dynamically modifies the validated price-position gate.
- Dual-layer take-profit SOP is feasible only with a monthly approximation: 000906 PE percentile spans 2007 to present, full-market `trading_value` 60-day average is complete, BIAS 60/120-day MA data is available, while ChiNext PE has only 204 monthly rows and no daily data.

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "cyb_dual_ablation",
  "source_extraction_id": "3c52781c930d4a71b0a69f55db04e1e7",
  "peer_id": "github.com-tyvt-fund",
  "version": 5,
  "memory_type": "entities"
}
-->