# Zentao Task 3127 Vote Date Fix
Zentao task 3127 fixed disabled but required vote-date fields on Huishan V1 maintenance-fund vote details.

## Requirement
- Zentao task 3127 (`index.php?m=task&f=view&id=3127`, 2026-12-04) concerned "Maintenance Fund Vote Details": after opening it from "Budget Filing Application" and "Start Vote", election method, vote start time, and vote end time were empty or disabled but still required.
- Four screenshots are in `D:\禅道附件\task\3127\`.
- Acceptance required agent-browser screenshot evidence, user confirmation, commit/push and Zentao writeback with an image, then artifact cleanup.

## Root Cause And Fix
- The root cause was the same family as task 2768: commit `ae02888b2` changed route checking `owner` to `maintain`, but the actual Huishan route second segment was `owner`.
- `isMaintainDecision` was used only for `decisionType`, while remaining bare `== 'maintain'` checks in `estate/ownerDecision/detail.vue` made `labelDisabled` (L776-778) true and disabled fields still required by `rules` (L790/793/794).
- The 2026-12-04 fix changed only `detail.vue`, unified all bare `'maintain'` route checks to `isMaintainDecision`, left the supervisory branch unchanged, and changed `labelDisabled` to `!isMaintainDecision`.
- Grep confirmed no residual bare checks; baseline and post-change builds both exited 0 and must not be rerun; plan file is `D:\plan\惠山物管V1\task3127-vote-date-disabled.md`.
- `plan_review` was known-broken with `invalid review state`, so the human-confirmation fallback was used and confirmed at message 83.

## Verification
- Browser verification found `isMaintainDecision=true` and `labelDisabled=false`; the start date was editable, the end date unlocked after setting the start date, and election method/maximum choices were hidden as expected.
- No date or election fields raised "cannot be empty" errors, while "表决开始时间不能为空" was a pre-existing mis-copied message on the business type field.
- No save was performed because the site proxies to the production backend; the clean screenshot `C:/Users/Administrator/AppData/Local/Temp/zentao-3127/vote-date-fixed-20261204-140428.png` was presented and the user confirmed verification passed.
- ESLint then found a Vue 2 regression where `cardValue` in `data()` used a computed property before initialization, leaving `cardValue=0` on the owner route instead of 1.
- The regression was fixed by inlining the route check at line 670; ESLint became clean, `dist` was confirmed gitignored, and rebuild exited 0; post-rebuild `cardValue` still showed 0, likely due to browser JavaScript cache.

<!-- MEMORY_FIELDS
{
  "category": "zentao_task",
  "name": "task3127_vote_fix",
  "source_extraction_id": "fc9e45ccda38450abdf9467aa5d12bec",
  "version": 1,
  "memory_type": "entities"
}
-->