# Chart Tooltip Hop4 Attempt
This card records the rejected hop4 implementation of date-based chart tooltips and the verified failure mode.

## Prior Attempts and Code
- hop1/hop2/hop3 old code, plans, and tests were completed but rejected, are archived, and must not be rerun.
- hop4 implementation session started 2026-12-08 07:04 on master at commit `799eba367a5c`, dirty=18, triggered at 166k>150k during the "plan approved + human confirmation" boundary, with zero edits and no half-finished state before planning.
- hop4 code landed in the master working directory but was not committed: `backtest_html.py` added `_advice_extract_ceil` (~L362), `_advice_extract_derivation`, `_advice_fmt_price`, `_advice_recompute_condition`, and `build_advice_by_date` (~L430); `render_backtest_html` added `inline_by_code` and injected `const ADVICE_BY_DATE`; `buildAdviceTipLines(code,date)` used parameterized lookup; `setOption.tipLines` became `function(date)`; `web/chart_canvas.js` L293 hover passed `this.tipLines(labels[idx2])`.
- `save_backtest_html` did not receive `daily_sections`, so hop4 backfilled `ADVICE_BY_DATE` from HTML `__ADVICE_INLINE__` `basis`; the old plan `D:/plan/fund/20261208-1455-chart-tooltip-historical-daily-metrics.md` with sha `de53b2459df94e386589b1680040b06994ba110105200436bd31f231c9148bc4` is archived and invalid.

## Verification and Rejection
- Verification ran `pytest tests/test_backtest_html.py -q` with 21 passed, `node --check web/chart_canvas.js` and `web/advice_engine.js` twice, and regenerated `output/backtest/trade_inception_present.html` at 2,727,961 bytes with `advice_json_len` 1,613,603; generated HTML verification found `ADVICE_BY_DATE` once, `buildAdviceTipLines(code, date)` once, `tipLines: function (date)` once, and `AE.getCurrentCard` zero times.
- Conditions were backfilled (399006=4, 000688=5, dividend/NDX=2), and agent-browser observed 399006 changePct +1.73%→+0.93%, near-30-day low 1656→1592, and multiplier 0.83×→0.91×; dividend had no multiplier.
- Relevant hop4 anchors were `_table_to_series` L304-347, `build_chart_payload` L350-360, `render_backtest_html` L396, `buildAdviceTipLines` L982-999, `setOption.tipLines` L1026, `changeMultiplierFromPct` L1035, `BUY_AMOUNT_*` L1031-1034, and `save_backtest_html` L1232-1266.
- Screenshot `C:/Users/Administrator/AppData/Local/Temp/chart-tooltip-daily-20261208-151324.png` corresponds to the rejected behavior, is archived, and must not be deleted before confirmation.
- The user rejected hop4 because non-recompute conditions (PEG, market PE percentile, drawdown add-on, spread percentile) still used today's snapshot, so historical buy days showed "today not met"; the old "no recompute item echoes today's value" rule is forbidden.
- The observed state was half-finished: change percentage, rolling low/high, and multiplier changed by date correctly, but PEG, percentiles, and drawdown remained today's values; the feature stayed uncommitted and the frontend validation gate failed with the user requesting changes.
- Sampled `ADVICE_BY_DATE` entries also had empty `conditions` arrays, with missing `daily_sections` in the render path suspected.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "project_attempt",
  "name": "chart_tooltip_hop4",
  "source_extraction_ids": [
    "2bad360c24cf4e58ab82b7dbffc46037",
    "90e429f55a9b48059dfbcf02caa6e214"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->