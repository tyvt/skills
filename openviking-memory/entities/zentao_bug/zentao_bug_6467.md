# ZenTao Bug 6467
Zentao bug 6467: selecting households in the Huishan property-management voting module froze the page, and the building filter stayed in "loading" with clicks unresponsive.

## Description
- Module path `autonomy/ownerdecision/general` (general voting details → Select Households dialog); the dialog component `DecisionRangeTable.vue` reuses `zs-select-dialog`.
- Symptoms: selecting households froze the page; the building filter stayed "loading" and clicks had no response.

## Root Cause
- Commit `adbd25a2f` (#2035) caused a regression: the Select Households list view changed its data source from only the current building to all houses in all buildings (`flattenAllBuildingsHouses`).
- The flattened result depended on a selection-version number; with many buildings and households in Huishan Phase II, every check or load recomputed O(all buildings × houses), deep-copied objects, and rebuilt the full check cache, blocking the main thread.
- `onListSelectionChange` overwrote other pages' selections with the current page and could clear cross-page selections.

## Fix
- Refactored the shared mixin `decisionRangeBuildingSelectMixins.js`, used by six voting pages including option, multiply, general, and repair.
- Added `treeDataVersion`, incremented only when the tree loaded or the building changed, and cached flattened results by version; selection changes no longer triggered full re-flattening.
- `onListSelectionChange` only incrementally updated current-page household checks by `houseId`; `refreshBuildingCheckCache` only refreshed affected buildings and preserved the #2035 features of multi-building aggregation, cross-building selection memory, and submittability.

## Verification and Resolution
- Audit status was valid, last checked 2026-11-26T07:33:42+08:00: `decisionRangeBuildingSelectMixins.js`, `refreshBuildingCheckCache(169)`, `onListSelectionChange(303)`, and six voting-page `DecisionRangeTable.vue` files were present; `treeDataVersion` had been removed according to the memory's own 2026-11-16 follow-up plan change, and the main changes were confirmed true.
- `npx eslint` passed; the production build succeeded (version 2.6.1, buildTime 2026-11-11 14:04:44, gitHash daf1a2956, branch develop/v2.6.2-huishan).
- Local nginx `http://127.0.0.1:8119` (root `D:/repository/惠山二期G/dist`, proxying the huishan dev gateway) returned 200 for the homepage and all JS/CSS resources; interactive E2E was not run because there was no huishan backend login state.
- Zentao write-back: `zt_bug` 6467 status=resolved, resolution=fixed, resolvedBy=tiany, assignedTo=zhoudongdong (returned to reporter), resolvedBuild=trunk; `zt_action` 91037 (resolved/fixed) was transaction-committed and verified in the database.
- Changes were in `D:/repository/惠山二期G/zhi2-web-admin` (only `decisionRangeBuildingSelectMixins.js` was an actual code change; `public/version.json` was a build artifact and was not committed per spec); Huishan Phase II G is the Huishan property-management deployment branch of zhi2-web-admin, distinct from the portal deployment `D:/repository/门户/zhi2-web-admin`, with proxy address `huishan.wuxi.dev.zhi.com`. On 2026-11-16 the follow-up plan changed to remove the building-table view, keep only the list view, and prioritize performance; see the "禅道Bug6467表决户室卡顿修复" card.

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_6467",
  "source_extraction_id": "1fab334e53d746d896da232fe863285e",
  "version": 3,
  "memory_type": "entities"
}
-->