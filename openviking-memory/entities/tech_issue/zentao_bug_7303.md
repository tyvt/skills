# ZenTao Bug 7303 Home Chart Axis and Legend
Zentao bug 7303 concerns the home page chart axis and legend in the Suzhou Housing flood-control C-end mobile H5, tracked through chain `bug7303-home-chart-axis-legend` hop 1 on 2026-12-07.

## Chain and Goal
- chain_id `bug7303-home-chart-axis-legend`, hop 1; section 4 had five unfinished items, so the chain continued instead of terminating.
- Goal: rebuild bug7303, verify chart output in the browser, obtain user confirmation, commit/push with ZenTao writeback and attached screenshots, then clean up artifacts.
- Constraints: use port 8150 with a sessionStorage token; do not change the plan or re-query ZenTao; no commit or writeback before chart output and confirmation; confirmation authorizes commit/push plus writeback without asking again.

## Code and Build Status
- `src/pages/home/index.vue` line 255 normalizes month labels to `X月` in the `repairTrend` computed value, which reads `stats.repair.trendList` with three series (add bar, done line, undone line), treats null values as 0, and uses an empty state for an empty array.
- Rebuild completed on 2026-12-07 with EXIT=0 and "Build complete" (log `bug7303-build2.log`).

## Browser Verification
- Verification used agent-browser session `bug7303-4382d7d38d88`, a token cached in `C:/Users/Administrator/AppData/Local/Temp/bug7303-token2.txt`, and URL `http://localhost:8150/?v=7303c#/pages/home/index`; the home page loaded with news, todo items, and bottom navigation.
- Verification was still in progress, searching the rendered page for the chart tabs.

<!-- MEMORY_FIELDS
{
  "category": "tech_issue",
  "name": "zentao_bug_7303",
  "source_extraction_id": "cb4a558b4ceb4122bb3b1cd78267d786",
  "version": 1,
  "memory_type": "entities"
}
-->