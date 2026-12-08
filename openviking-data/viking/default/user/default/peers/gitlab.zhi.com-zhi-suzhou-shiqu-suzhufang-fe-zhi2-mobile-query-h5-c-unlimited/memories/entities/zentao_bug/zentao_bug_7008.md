# Zentao Bug 7008
Su Housing Flood C-end mobile query H5 post-flood rectification/review submit validation bug; fixed and closed on 2026-11-26.

## Ticket And Root Cause
- Link: http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7008; openedBy=lichandan; product=79, project=141, execution=142; original status active; session loaded zentao-analyzer to fetch details and deployment environment.
- Defect: post-flood "rectification and review" submission lacked required-field validation.
- Root cause: a bug6754 comment said post-flood header fields were "not required", while bug7008 required submit-time validation.
- Located `src/pages/inspection/index.vue` submit/validation; the rectification block existed; searches of `防汛C端`, `suzhufang-c`, deployment configs, and `views` did not hit Chinese keywords.

## Code And Tests
- Required scope was five fields plus site photos, all marked with red `*`, not only property management area.
- Added `validatePostExtraForm` in `src/utils/postInspectionValidate.ts:1`; called it before submit in `src/pages/inspection/index.vue:217` and added `*` labels; red-star style in `src/styles/theme.css:140`.
- Added a bug7008 case to `tests/flood.test.ts`; 127 tests passed; `npm run build` exited 0.
- Screenshot `bug7008-post-section-20261126-110119.png` proved the rectification block and stars; PC side is in the Su Housing G repo and was not changed here.

## Live Verification
- With non-empty `complexId` and `eventId`, the URL entered the `fromStageDialog` branch, locked the area, set `complexId`, and `buildRemoteValues` bypassed the area prompt to reach `validatePostExtra` ("input rectification measures").
- On dev 8161, sharing local dist, the five fields were left empty and submit produced centered dark toast `请输入整改措施`, hitting the core acceptance point.
- Evidence image `C:/Users/Administrator/AppData/Local/Temp/bug7008-post-toast-20261126-111900.png` was added to the session, passed five checks, and was user-confirmed.
- Windows cmd truncated `&`; workaround was `eval` plus `String.fromCharCode(38)`. Edge newtab stole focus and sessions did not persist across commands, so `agent-browser batch` handled navigation, submit, and screenshot in one process; 8150 had no listener, so 8161/8162 were used.

## Commit And Closure
- Only three 7008 files were committed: `theme.css`, `postInspectionValidate.ts`, and `postInspectionValidate.test.ts`; `index.vue` and `flood.test.ts` were already in HEAD, and another person's notice-preview change was not mixed in.
- Commit `3abf23b` was pushed to dev with matching remote/local SHA.
- Zentao writeback set resolved/fixed, `resolvedBy=tiany`, reassigned to lichandan; verification image fileID 24561 was embedded in the comment and mounted via `zt_action files`; transaction review passed and committed.
- Cleanup removed TEMP artifacts, stopped background tasks, and marked handoff `D:/plan/苏住房防汛C端/HANDOFF-CHAIN-bug7008-hop1-20261126-1105.md` section 4 cleared and chain terminated; PC-side work in the Su Housing G repo remains outside the chain.


<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7008",
  "source_extraction_id": "88f5fe14d48d4261aedbdc26cbddfb4f",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "version": 4,
  "memory_type": "entities"
}
-->