# ZenTao Bug 6418
ZenTao bug 6418 tracked the Ref8443 demo-data issue, a reopened pending/submitted filter defect, a backend-fix reassignment, and the final frontend fix with write-back.

## Description
- Original issue: test build with `VITE_UI_REF8443=true` replaced history, pre-flood fill, detail, and rescue pages with static demo data.
- lichandan reopened on 2026-11-11 (screenshot fileID 22344), showing mobile flood pre-check history listed "pending submission" under "submitted".
- Original Ref8443 fix: `.env.test` set `VITE_UI_REF8443=false`; `isRef8443()` returns false when `VITE_DATA_MODE=remote`; `npm run test` passed 34 unit tests.
- `uni build -m test` completed; artifact had `VITE_UI_REF8443="false"` and no "全部工单 (14)".

## Root Cause
- `src/stores/flood.ts` `inspectionRowToRecord` always set `status: 'submitted'`, ignoring backend `bizState` (0=pending submission, 1=submitted, 2=record complete).
- `fetchHistoryRemote`/`countHistory` never sent status filters, so remote pending/submitted records could not be separated.
- Contract `/inspection/page` returned only each row's `bizState`; no `bizState`/`status` filter parameter was documented.

## Timeline
- Commit d38f648 (flood.ts + tests) was pushed to origin/dev; via DBX ZenTao 6418 was set resolved/fixed, assignedTo=lichandan, zt_action 90837; the user then required a backend fix instead of a frontend fallback, so assistant reverted to a20d87f and pushed d38f648..a20d87f.
- ZenTao 6418 reopened active, assignedTo changed to liqiang; zt_action 90855 recorded reopening and the backend-fix suggestion.
- Per reopen decision, assistant redid the frontend fix in 26c2892 on dev (single worktree), pushed to origin/dev; `inspectionRowToRecord` mapped `bizState` (0→pending submission, 1/2→submitted, missing→submitted fallback; shared with `getRecordAsync`).
- `fetchHistoryRemote`/`countHistory` gained `bizStatesParam`, passing `bizStates=0`, `1,2`, or no filter for all.
- Added `tests/flood-remote.test.ts` with 3 cases; vitest passed 21/21 (18+3); lint skipped due to no ESLint flat config; build not executed; the user requested commit, push, and assignment of resolution to a tester.

## Status
- Frontend fix is pushed as 26c2892; full closure still needs liqiang to deploy the `bizStates` multi-select parameter on `v2.0/safety/flood/inspection/page`.
- ZenTao write-back plan: resolution=fixed, resolvedBy=tiany, assignedTo=openedBy=lichandan; metadata product=79, project=141, execution=142, openedBy=lichandan.
- Project 141 testers: zhunan, zszhangguojian, lichandan; lichandan was also reporter, so assigning back to her fit tester assignment and ZenTao verify flow.
- At the 2026-11-11 session end, a new ZenTao DBX transaction session was opened for UPDATE/INSERT write-back; no COMMIT confirmation was shown.
- Audit valid, checked 2026-11-27T17:54:13+08:00; `flood.ts` contains `bizStatesParam`, `bizState` mapping, and bug 6418 comments matching the fix description.

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_6418",
  "source_extraction_id": "2daa0397057047f9ba81aa02db9eb27d",
  "version": 6,
  "memory_type": "entities"
}
-->