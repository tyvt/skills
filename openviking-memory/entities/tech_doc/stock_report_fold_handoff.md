# Stock Dashboard Report Fold Handoff
This handoff chain records the 2026-11-30 fold-table data merge and the later 2026 quarterly-report fix on the stock dashboard.

## Requirements And Data
- `chain_id=股票看板财报折叠合并` had hop=1 and maxHops=10, but section 4 had 7 unfinished items; the earlier "completed" note referred only to the chart/localization chain.
- The user required summary and original data merged, annual and quarterly reports foldable, quarterly sums equal to annual reports, clickable PDF links, two-page real-device verification, embedded screenshots, user confirmation, and artifact cleanup.
- Confirmed design choices were single-quarter values, year-based folding with an original-text column, and authorization to re-fetch data.
- `fetch.py:89-90` originally discarded all non-12-31 periods; the THS source contained all quarters, and 2023 single-quarter values 182.89+209.87+205.66+227.07=825.49 hundred million equaled the annual value.
- A layout-only first pass used horizontal Y-axis titles (`nameLocation='end'`, `nameRotate=0`), grid gaps 4-6% to 6-7% (~55px), height 780→920px, merged report card title "📄 财报（摘要 + 原文）", and an independent dividend table; screenshots `stock-layout-003816-20261130-172556.png` and `stock-layout-600900-20261130-172557.png` passed checks but the user overturned it for deeper data needs.

## Rework And Files
- Plan v2 was approved; `fetch_finance` was changed to return a dict with `finance` and `quarters`, `fetch_reports` added `fy`/`q` fields, and compile/dry-run passed.
- Re-fetch produced 600900 (26 years, 93 quarters, 0 total anomalies) and 003816 (13 years, 53 quarters, 0 total anomalies), excluding one known 404; `003816.html` fold rendering was rewritten.
- Handoff document `D:/plan/股票看板/HANDOFF-CHAIN-股票看板财报折叠合并-hop1-20261130-1727.md` had 9 sections, chain meta in section 5, 7 unfinished items in section 4, and next hop `schedule-3ca08789-60e7-471d-8691-829cb638c170` at `2026-11-30T17:35:55+08:00`.
- No package.json existed; the static HTML/Python project had no npm build, so baseline checks used `node --check` plus `fetch.py` compile.
- Token mapping was symmetric with 4 occurrences each; `003816.html` was LF-only and `600900.html` CRLF, and a normalized diff confirmed only intended v2 changes before regenerating `600900.html` with 258 CRLF, 0 bare LF, and no old 003816/中国广核 tokens.

## Browser Verification And 2026 Fix
- Initial browser checks showed 003816 had 13 year rows, 13 fold bodies, 62 quarter rows, 33 PDF links, and 12 passing four-quarter checks; 600900 had 26 year rows, 26 fold bodies, 112 quarter rows, 111 links, and 0 failed checks.
- The browser auto-wrapped the header in tbody as expected, and toggle worked despite `sameParent:false` because `box.querySelector` still found the target, so no flat-row rewrite was needed.
- Screenshots `stock-verify-003816-20261130-173821.png` and `stock-verify-600900-20261130-173821.png` were valid, non-empty, correctly titled, embedded with ▸ year rows, and initially user-confirmed.
- The user then reported that 2026 reports had nowhere to appear; the root cause was that `renderReports` built year rows only from `stockData.finance`, while 2026 had Q1/Q2/Q3 and reports but no annual finance row.
- The fix made year rows use the union of finance, quarters, and reports, guarded the four-quarter check when no annual row exists, preserved the "(年报未披露)" suffix in the toggle label, and applied to both pages with clean `node --check` results.

## Final Verification And Closeout
- After the fix, 003816 showed 14 year rows and 600900 showed 27 year rows; both had 0 four-quarter-sum mismatches, working toggles, and a 2026 row expanding to Q1/Q2/Q3 with dated PDF links.
- Screenshots `stock-verify-003816-2026fix-20261130-174149.png` and `stock-verify-600900-2026fix-20261130-174149.png` passed self-checks, used forward slashes, angle brackets, .png, timestamps, and Temp paths, were embedded in the conversation, and the user confirmed verification.
- No annual row means no total row for 2026, which was expected; `has2026=False` in static grep was a false negative because 2026 is generated at runtime by JS.
- The stale browser-open job was killed, 13 TEMP artifacts with the `stock-` prefix were deleted after a TEMP scan and direct glob check, and final checks confirmed the fix logic in both files.
- The chain terminated with section 4 cleared and no next hop.


<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "stock_report_fold_handoff",
  "source_extraction_id": "505c490d8a00483f895d12c824e69d08",
  "version": 3,
  "memory_type": "entities"
}
-->