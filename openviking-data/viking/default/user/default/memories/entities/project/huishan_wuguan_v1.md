# Huishan Property Management V1 Frontend (zhi1-web-admin H5)
The Wuxi Huishan property management admin H5 frontend project is validated locally on nginx at localhost:8100.

## Project Information
- GitLab project `gitlab.zhi.com-zhi-wuxi-huishan-wuguan-fe-zhi1-web-admin-h5-g-unlimited`.
- Local deployment uses self-built nginx pointing to local `dist` at `http://localhost:8100/`; login uses an admin account plus a graphic arithmetic captcha (2026-11-24 example: `8-5=?`, answer 3).
- On 2026-11-26T17:49:44+08:00 the audit verdict was VALID because `hasOnlineDecisionPush`, `isMaintainDecision`, `OwnerDecision`, and `owner` were found in Huishan V1 code.
- The decision detail route is `/jcgl/yzjc/ownerDecision/owner` (name `OwnerDecision/owner`, second segment `owner`); the add form is `/jcgl/yzjc/ownerDecision/owner/add?formMode=add`.
- Backend routes used by login are `/prod-api/code` (base64 image captcha) and `/prod-api/auth/login`; AES uses default configuration.

## Vote Route and Budget Filing Tasks
- The 2026-11-24 handoff goal for the Budget Filing Vote task was to fix the 404 related to `hasOnlineDecisionPush` after clicking "Start Vote" on the Budget Filing Application detail page; code was changed and the baseline and post-change builds both passed with exit 0, so do not rerun them.
- Real-browser validation entered "Budget Filing Application - Tianqi City Building A"; after "Start Vote" no `hasOnlineDecisionPush` request and no 404 appeared, so the core assertion passed; earlier remaining steps were selecting maintenance object rows, confirming, checking the radio and no 404 dialog, capturing a full-page screenshot, then commit/push, Zentao writeback, and artifact cleanup.
- Root cause of the maintenance-fund vote route-name defect: the Huishan route name is `OwnerDecision/owner`, so `$route.name.split('/')[1]=='owner'` was not `maintain` and 13 checks in both `estate/ownerDecision/index.vue` and `detail.vue` took the OWNERS branch.
- The same component is reused by route `vote` (owners committee election) and `supervisory` (supervisory committee); commit `ae02888b2` changed owner occurrences in comments to maintain, but the Huishan menu still emitted `OwnerDecision/owner`.
- The fix accepts both `owner` and `maintain` through computed `isMaintainDecision` (`index.vue:304` and `detail.vue`); 2026-11-24 validation on localhost:8100 showed 542 records, headers "Associated Business Name" and "Business Type", `decisionType=MAINTAIN`, and passing vote/supervisory regression; remote SHA `9c7dea66e` was pushed and the parent gitlink updated, while the uncommitted deletion of `src/api/estate/ownerDecision.js` was left out as pre-existing work.

## Zentao Task 3127 Fix and Verification
- Zentao task 3127 (`index.php?m=task&f=view&id=3127`, 2026-12-04) concerned "Maintenance Fund Vote Details": after opening it from "Budget Filing Application" and "Start Vote", election method, vote start time, and vote end time were empty/disabled but required; four screenshots are in `D:\禅道附件\task\3127\`; acceptance required agent-browser screenshot evidence, user confirmation, commit/push and Zentao writeback with an image, then artifact cleanup.
- Root cause was the same family as task 2768: commit `ae02888b2` changed route checking `owner` to `maintain`, but the actual Huishan route second segment was `owner`; `isMaintainDecision` was used only for `decisionType`, while remaining bare `== 'maintain'` checks in `estate/ownerDecision/detail.vue` made `labelDisabled` (L776-778) true and disabled fields still required by `rules` (L790/793/794).
- The 2026-12-04 fix changed only `detail.vue`, unified all bare `'maintain'` route checks to `isMaintainDecision`, left the supervisory branch unchanged, changed `labelDisabled` to `!isMaintainDecision`, and grep confirmed no residual bare checks; baseline and post-change builds both exited 0 and must not be rerun; plan file is `D:\plan\惠山物管V1\task3127-vote-date-disabled.md`; `plan_review` was known-broken with `invalid review state`, so the human-confirmation fallback was used and confirmed at message 83.
- Browser verification found `isMaintainDecision=true` and `labelDisabled=false`; the start date was editable, the end date unlocked after setting the start date, and election method/maximum choices were hidden as expected; no date or election fields raised "cannot be empty" errors, while "表决开始时间不能为空" was a pre-existing mis-copied message on the business type field; no save was performed because the site proxies to the production backend; the clean screenshot `C:/Users/Administrator/AppData/Local/Temp/zentao-3127/vote-date-fixed-20261204-140428.png` was presented and the user confirmed verification passed.
- ESLint then found a real Vue 2 regression where `cardValue` in `data()` used a computed property before initialization, leaving `cardValue=0` on the owner route instead of 1; it was fixed by inlining the route check at line 670, ESLint became clean, `dist` was confirmed gitignored, and rebuild exited 0; post-rebuild `cardValue` still showed 0, likely due to browser JavaScript cache.

## Task 3127 Handoff and Current Pending State
- The deployment panel had no Huishan Property Management V1 entry; nginx site `惠山物管V1.conf` served `D:\repository\惠山物管V1\dist` at `http://localhost:8100` with `prod-api` proxied; HTTP login succeeded and the token was injected into the agent-browser session.
- P0 cost handoff at 1.00M was triggered; prior hop1 document was `D:\plan\惠山物管V1\HANDOFF-CHAIN-task3127-vote-date-hop1-20261204-1352.md` with schedule `schedule-5d05b31b-8e11-449a-849c-5fbbc1789e37` at 13:52:50 target=new, now superseded by hop2 document `D:/plan/惠山物管V1/HANDOFF-CHAIN-task3127-vote-date-hop2-20261204-1408.md` (9 sections).
- Current chain is `chain_id=task3127-vote-date`, `hop=2`, document `maxHops=10`; the document's maxHops rule takes precedence over the newer AGENTS.md no-max rule; hop2 schedule is `schedule-59839b8a-70ce-43aa-9a1f-a0543c25c6f9`, `target=new_once`, delivered at 2026-12-04 14:09:39 (+08).
- Pending items: recheck `cardValue=1` in a new tab or with a cache-buster, capture a new screenshot and obtain fresh user confirmation because the source changed after the prior confirmation, then commit/push parent plus submodule using submodule-commit, write back to Zentao 3127 with the screenshot, and clear artifacts.
- Git state before handoff: submodule had exactly the one intended `detail.vue` change; parent had two pre-existing dirty files plus the submodule gitlink and four untracked junk files at repo root, all to be cleaned at the end while preserving pre-existing work.


<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "huishan_wuguan_v1",
  "source_extraction_id": "dc5d88a2ebaf46af9a178aaadf6bdbae",
  "version": 5,
  "memory_type": "entities"
}
-->