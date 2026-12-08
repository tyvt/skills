# Chart Tooltip Real Daily Metrics Plan
This is the approved 2026-12-08 implementation plan for backtest chart hover tooltips that show D-day real metric readings and pass states.

## Approval
- Plan file: `D:/plan/fund/20261208-1522-chart-tooltip-real-daily-metrics.md`; session identifier `20261208-1522-chart-tooltip-real-daily-metrics`; status approved, `human_confirmed=true`, `approved_version=1`, `risk=medium`.
- `approved_sha256=f1034de098acc445523c30ce0557d75c81cdab73e7476e17fb89aa5d43b8bb5c`; the new plan is authoritative and hop4's `20261208-1455-...md` plan is archived and invalid.
- It replaces hop5's "rewrite the plan" todo and hop4's rejected behavior, and follows the user's decisive requirement to show values from that day so a historical buy day shows all conditions met.
- Approval was required because hop4 only recomputed price-like conditions and echoed today's snapshots for PEG, percentiles, spread, and drawdown add-on.

## Implementation Design
- Add `daily_conditions_by_code(code, panel, ...)` in `backtest_buy_signals.py`: assemble snapshots from the four `BacktestPanels` daily metric columns, call the relevant evaluator for `criteria`, filter applicable conditions, and produce `{date: {conditions: [{name, passed, detail}]}}`; if an evaluator or column is missing, record detail "—" and `passed=false` instead of failing.
- Exact evaluator dimensions: broad/CN indices use `evaluate_cn_broad_buy(snapshot, *, buy_only=False)`, CYB uses `evaluate_cyb_signal(snapshot)`, and US uses `evaluate_signal(key, snapshot)`; dividend's `is_buy_signal_row(row, index_code)` returns only a boolean, so criteria/detail must be assembled from panel rows; evaluator signatures differ and must not be forced into one call shape.
- Add an optional daily-condition mapping to `build_daily_table_range` and `collect_trade_chart_tables`, carrying each code's conditions as a `cond_json` column without breaking existing 5-column callers.
- Expose daily `cond_json` through `_table_to_series` and `build_chart_payload`; `build_advice_by_date` should prefer real daily criteria for each date and fall back to recompute only when missing; preserve changePct and multiplier rows only for 399006/000688, with no multiplier row for dividend or US indices; front-end hover parameterization follows hop4, and `web/chart_canvas.js` changes only if necessary; update `tests/test_backtest_html.py` for real readings, buy-day passes, index-specific metrics, and no dividend/US multiplier.

## Verification and Scope
- Verification kind is unit+generation+e2e+UI screenshot: run `pytest -q tests/test_backtest_html.py`, `node --check web/chart_canvas.js` and `node --check web/advice_engine.js`, and regenerate `output/backtest/trade_inception_present.html` (~2.7MB).
- UI checks hover buy days versus non-buy days for readings that vary by date, buy-day conditions met, and no dividend/US multiplier; the detailed screenshot and user-confirmation gate is tracked in the fund_chart_tooltip handoff card.
- Scope is `backtest_buy_signals.py`, `backtest_trade_signals.py`, `backtest_html.py`, `web/chart_canvas.js` if necessary, `tests/test_backtest_html.py`, and regenerated HTML; do not change evaluator thresholds, changePct, or multiplier semantics, and do not write back to Zentao.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "tech_doc",
  "name": "chart_tooltip_plan",
  "source_extraction_id": "adb511bf35904d6caf20ddaaab9a53b6",
  "version": 2,
  "source_extraction_ids": [
    "2bad360c24cf4e58ab82b7dbffc46037",
    "90e429f55a9b48059dfbcf02caa6e214"
  ],
  "memory_type": "entities"
}
-->