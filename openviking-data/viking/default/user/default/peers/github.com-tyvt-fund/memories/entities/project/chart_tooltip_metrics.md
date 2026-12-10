# Chart Tooltip Daily Metrics（记录）
The fund repository's 2026-12-08 hover-historical-trading-day tooltip work item aims to show that day's advice metrics; hop1's "today's realtime card" approach was rejected, hop3 locked a new specification, and no code or plan has been written yet.

## Goal And Locked Specification
- Goal: hovering historical day D shows D-day advice metrics (one line each) + D-day dual-creation multiplier (only 399006/000688, computed from D-day change %) + D-day change %, varying with the date; no multiplier row for dividend or US indices; metrics differ per index (dividend = dividend-yield/PE percentile; STAR 50 = triangular-debt/120-day-low/252-day-high/price-position/PE percentile; ChiNext = PEG/30-day-low/PE percentile/drawdown add-on; US = trend percentile/trend auxiliary).
- Three decisions confirmed via ask_user_question this hop and locked, not to be changed or re-asked (ask-guard blocks a second ask): (1) rolling-window recomputation up to day D (use D close and N-day windows ending at D to recompute high/low/percentile/PEG); (2) cover all historical trading days (accept larger HTML); (3) show multiplier only for dual-creation indices.
- User corrections: "each index has different metrics, not one standard... US and dividend have no multiplier logic, only dual-creation has it"; "historical dates must show that day's values"; "all the dates you show now are today's values, meaningless".
- Done criteria: hovering different historical dates changes tooltip content (that day's metrics/multiplier/change %); pytest all green; agent-browser multi-date hover screenshots saved into the session and user-confirmed; code committed or user explicitly says not to commit.

## Chain And Plan State
- chain_id=fund-chart-tooltip-daily-metrics, hop=3/maxHops=10, continued because section 4 still had unfinished items; this hop's effective cost 153k>150k forced handoff; document D:/plan/fund/HANDOFF-CHAIN-fund-chart-tooltip-daily-metrics-hop3-20261208-1454.md (9 sections; new sessions read section 9 first for goals and TODOs; on conflict the document wins).
- First plan D:/plan/fund/20261208-1417-chart-tooltip-all-metrics.md: initial goal was to show daily buy amounts and suggested multipliers in the chart, adding only a changes field, based on buy_amount_change.change_multiplier, tests/test_backtest_html.py, and Canvas SelfChart HTML-embedding probes; 2026-12-08 review REJECT 62/100 (auto/hy4flash-free, sha c92647c7…, version=1; P0 = buy_amounts not passed to chart_canvas.js and opt/setOption lacked the field, multiplier source and calculation undefined; P1 = verify.kind needed unit+e2e+ui_screenshot with hover-value assertions, and lacked first-day/empty-table/non-buy-day missing-value/abnormal-change/right-overflow edge validations; at that point fixing P0 alone would pass, P1/P2 left to implementation; fix direction = pass buyAmounts and the suggested multiplier into chart_canvas.js's day branch/setOption and define the multiplier from change_multiplier); later approved (status:approved, human_confirmed:true, approved_sha256=0f17943edd…); hop1 implementation was rejected by the user for the wrong specification; old shas 0f17943edd… and earlier 153128ccd0… are void.
- Plan-approval hard constraint: before any edit/write there must be an approved+human_confirmed new plan; new plans go under D:/plan/fund/ (never workspace .plan); plan_review uses plan_path, not hand-typed body text; backfill the new approved_sha256 into status:approved, then ask_user_question sets human_confirmed:true; never backfill an old sha.
- TODO: write a new-specification plan → implement backtest_html.py/chart_canvas.js/advice_engine.js/tests → pytest + node --check → regenerate via python backtest.py -m trade + agent-browser multi-date hover screenshot verification gate → user confirmation → commit/push (with a ZenTao link, confirmation means commit+push+write-back; explicit "don't commit" skips it) → clean up TEMP evidence and process artifacts.
- This is the fund quant backtest repo; hop1 code/plans/tests/screenshots, hop2 evidence-gathering, hop3 specification confirmation + key-fact gathering are done, do not redo; in hop3 this hop no code was changed, no plan written, no tests run.

## Technical Route And File Anchors
- The frontend cannot recompute historical-day metrics: recomputeCondition depends on entry.recompute (high/low/threshold/lookback fixed at baseline-export time by export_advice_sqlite.py::_recompute_meta (L108-140), attached to condition entries by _build_payload (L143-172)), so Python must pre-generate adviceByDate[code][date] (with high/low/percentile/PEG/change %/multiplier).
- backtest_html.py: L350 build_chart_payload (payload[code] holds name/code + _table_to_series per-day dates/closes); L396 render_backtest_html; L130 build_advice_by_code; L89 _parse_conditions; L190-210 render_daily_advice_block/__ADVICE_INLINE__; L432-433 inlines the two JS files; L982 old buildAdviceTipLines (hop1 specification, needs change); L999-1007 setOption tipLines.
- web/advice_engine.js: L48-78 recomputeCondition; L123-173 computeCard; L175-202 renderCard (hop1 added state.lastCard); L258-267 window.AdviceEngine (hop1 added getCurrentCard).
- web/chart_canvas.js: L20-29 tip init (pre-line); L33-51 setOption (incl. tipLines); L280-317 hover block (idx2 data index, labels[idx2] date, closes[idx2] close); L293 this.tipLines() currently takes no args and must be changed to accept labels[idx2].
- tests/test_backtest_html.py: ends with test_render_html_advice_tooltip_hooks (hop1 specification, needs change); single test: python -m pytest tests/test_backtest_html.py -q.
- This hop re-verified anchors: buildAdviceTipLines (L982-999) reads window.AdviceEngine.getCurrentCard(), requires card.code === code, emits a change-% line then ✓/✗ condition lines, and a suggested-multiplier line only for codes 399006/000688; render() JS (L1002-1029) sets tipLines via a function returning buildAdviceTipLines(code); chart_canvas.js hover (L293-299) uses newline-joined tipLines when a non-empty array is present, else date/close/MA200; advice_engine.js recomputeCondition (L48-79) skips trend_aux, uses extractCeil(detail) for low/high with fallbacks, defaults threshold to US_TREND_STOP_NEAR_HIGH_PCT then 0.05, defaults lookback to 252, and explicitly guards null/empty thresholds; export_advice_sqlite.py _recompute_meta (L108-140) sets kind to low/high/range/trend/trend_aux and treats the "近N日低点" condition name as authoritative (no 90-day fallback).
- Data source for "recompute up to D": daily_tables pass through _table_to_series (L304-348: per-day date/close/buy/sell/buy_amount/ma200, ma200 = rolling(200, min_periods=200) with first 199 days None) into build_chart_payload; daily_sections pass into render_daily_advice_block (L190); save_backtest_html (L1235) accepts both and reuses an existing daily advice block when daily_sections is None; a scan found no per-day advice snapshots in daily_sections/sidecar, supporting the need for Python pre-generated adviceByDate.

## Known Pitfalls
- Do not reuse "today's realtime card" getCurrentCard() (no date argument) as historical-day metrics; DAILY_ADVICE_BY_CODE being undefined is a fact, do not keep investigating; do not call data sources other than AdviceEngine.
- Do not full-repo grep or read large files whole (output/backtest/trade_inception_present.html is 1.1MB; only narrow grep or read with offset/limit).
- agent-browser screenshot --full loses the hover tooltip (scroll/redraw); use viewport screenshots (no --full); screenshots go to an absolute $env:TEMP path with forward slashes like <C:/Users/.../Temp/image.png> plus a timestamp.
- Old evidence images chart-tooltip-hover-20261208-144616.png and chart-tooltip-verify-20261208-142824.png correspond to the rejected specification, archived only; hop1's 6-line tooltip screenshot is also archived only.
- No task-watchdog.ps1; for long tasks use ops_bash run_in_background + job_output; .md handoff docs use a text-line reader; read_image only supports PNG/JPEG/WebP/GIF (reading .md gives INVALID_ARGUMENT); do not use viking:// read for local files.

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "chart_tooltip_metrics",
  "source_extraction_id": "214e6387888c43049c26e99d513b1dcf",
  "peer_id": "github.com-tyvt-fund",
  "source_extraction_ids": [
    "28ceb5f2f9814ffd9b65f9d5dc14b6b5",
    "90ffe048f64b46a4bbbc85987c2f543f"
  ],
  "version": 3,
  "memory_type": "entities"
}
-->