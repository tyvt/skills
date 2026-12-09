# Budget Filing Vote Route Fix
The 2026-11-24 Huishan V1 work fixed a 404 and wrong decision branch after starting a maintenance-fund vote.

## Handoff And Validation
- The handoff goal was to fix the `hasOnlineDecisionPush` 404 after clicking "Start Vote" on the Budget Filing Application detail page; code was changed and baseline and post-change builds both passed with exit 0, so do not rerun them.
- Real-browser validation entered "Budget Filing Application - Tianqi City Building A"; after "Start Vote" no `hasOnlineDecisionPush` request and no 404 appeared, so the core assertion passed.
- Earlier remaining steps were selecting maintenance object rows, confirming, checking the radio and no 404 dialog, capturing a full-page screenshot, then commit/push, Zentao writeback, and artifact cleanup.

## Root Cause
- The Huishan route name is `OwnerDecision/owner`, so `$route.name.split('/')[1]=='owner'` was not `maintain` and 13 checks in both `estate/ownerDecision/index.vue` and `detail.vue` took the OWNERS branch.
- The same component is reused by route `vote` (owners committee election) and `supervisory` (supervisory committee); commit `ae02888b2` changed owner occurrences in comments to maintain, but the Huishan menu still emitted `OwnerDecision/owner`.

## Fix And Outcome
- The fix accepts both `owner` and `maintain` through computed `isMaintainDecision` (`index.vue:304` and `detail.vue`).
- 2026-11-24 validation on localhost:8100 showed 542 records, headers "Associated Business Name" and "Business Type", `decisionType=MAINTAIN`, and passing vote/supervisory regression.
- Remote SHA `9c7dea66e` was pushed and the parent gitlink updated; the uncommitted deletion of `src/api/estate/ownerDecision.js` was left out as pre-existing work.

<!-- MEMORY_FIELDS
{
  "category": "project_fix",
  "name": "budget_vote_fix",
  "source_extraction_id": "fc9e45ccda38450abdf9467aa5d12bec",
  "version": 1,
  "memory_type": "entities"
}
-->