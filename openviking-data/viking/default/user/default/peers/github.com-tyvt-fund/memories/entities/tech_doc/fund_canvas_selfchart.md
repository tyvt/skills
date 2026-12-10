# Fund Canvas SelfChart（记录）
The fund repository's ECharts-to-Canvas migration handoff records the goals, implementation, browser verification, and remaining work.

## Chain And Goals
- `chain_id=fund-canvas-selfchart`, hop=1/maxHops=10; uncleared completion items and equivalent cost 1.01M crossing the 1.00M tier (mid, 10-hop limit) forced a P0 handoff.
- Handoff doc `D:/plan/fund/HANDOFF-CHAIN-fund-canvas-selfchart-hop1-20261207-1205.md` has 9 sections covering chain metadata, file anchors, verification status, known pitfalls, and next-session steps.
- Original goal: self-draw the chart, remove the slider, allow date filtering on the chart, and preserve crosshair tips, wheel zoom, drag pan, buy/sell points, window-resize adaptation, index switching, and date filtering.
- Plan `D:/plan/fund/20261207-1158-canvas-selfchart.md` passed review with 88 points, was approved with sha256 `859ea97d5f8712c31ee6066cd78105eea26c36e6891f8e211d487d5bd3f08a29`, and was confirmed by the user; do not rerun plan_review.
- Prior commit `7688e99` inlined `advice_engine.js`; keep its inline logic unchanged.

## Implementation
- C1 created `web/chart_canvas.js` (~250 lines): `window.SelfChart.init(el)` returns `{setOption, resize}`; Canvas+DPR, title/grid/y-axis k format/rotated x labels, blue line+area, green buy points, red sell triangles, crosshair tips, wheel zoom, and drag pan; guards cover empty/NaN/length mismatch/single point/zoom extremes; `node --check` = JS_OK.
- C2 changed `backtest_html.py`: removed the ECharts CDN, inlined `<script>{chart_canvas_js}</script>`, replaced `echarts.init` with `SelfChart.init`, simplified setOption to `title/labels/closes/buyPoints/sellPoints`, and replaced the slider with wheel zoom/drag pan; `py_compile` and `check_generator_render.py` passed (50,558 bytes, inline JS once, no echarts/bootcdn/dataZoom).
- C3 synced `output/backtest/trade_inception_present.html`; `verify_canvas_html.js` reported VERIFY_OK (no echarts/jsdelivr/bootcdn/dataZoom/slider, inline JS bytes identical, includes `SelfChart.init(chartEl)`).
- C4 changed `DATA_SOURCES.md:175-179` section 9 to "Canvas self-drawn, no external dependencies".
- C5 browser session `canvaschart-e818a43c00ed` showed canvas 1216x520, `SelfChart` as object, `echarts` undefined, and tooltip "2020-09-16 close 11,247.6".

## Verification
- Session `canvas-e818a43c00ed` opened the artifact (Chinese title "自基日分指数买卖回测"); `open` moved to background job `bash-345619da2e8448ea` with a browser process attached.
- Controls observed: `indexSelect` (NDX/SPX/H30269/000922/930955/000688/399006), `periodSelect` (all/ytd/1y/3y/5y/10y/custom), `applyBtn`, `resetBtn`, `startDate` 2015-01-02, `endDate` 2026-12-04, and `chart`.
- Canvas pixel signatures proved wheel zoom, drag pan, NDX→SPX switch, all→1y period change, custom dates 2020~2023, and resize 1216→800→1216 all redrew; tooltip "2022-11-11 close 11,817.009"; no echarts/CDN/slider.
- Screenshot `C:/Users/Administrator/AppData/Local/Temp/canvas-verify-20261207-120941.png` (1256x952, 99,311 bytes) was self-checked and shown as evidence.
- No build was run because there was no `package.json`, the stack was pure HTML/JS/Python, and no source was changed in that session.

## Todos And Pitfalls
- Remaining todos: user confirmation; `git commit --only backtest_html.py DATA_SOURCES.md web/chart_canvas.js` (3 files, HTML artifact untracked); clean temporary scripts/screenshots/job; avoid a naked commit because many deletions were staged; the user had not requested pushing.
- Canvas hover needed eval dispatch of `MouseEvent('mousemove')` (not "mouse move"); wheel/drag needed eval `WheelEvent` and `mousedown`+`mousemove`+`mouseup`; `viewport` was not a valid agent-browser command, so resizing used eval.
- The artifact's `ALL_DATA` is one line around line 374; do not read the whole file; use grep or Python.
- The earlier validation stall was caused only by hitting the handoff limit, not by a feature failure; todos were 4 pending, 1 in progress, and 1 completed.
- Keep the Canvas implementation consistent with existing `advice_engine.js` inline logic; do not rerun the passed plan_review, render checks, or browser structure verification.

<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "fund_canvas_selfchart",
  "source_extraction_id": "bb1cee7d73e041868c5ff5b830715452",
  "peer_id": "github.com-tyvt-fund",
  "source_extraction_ids": [
    "114156882151439ba86d9eb3b9334182",
    "4d244842f81f4954b2b0c472d87713e5"
  ],
  "version": 7,
  "memory_type": "entities"
}
-->