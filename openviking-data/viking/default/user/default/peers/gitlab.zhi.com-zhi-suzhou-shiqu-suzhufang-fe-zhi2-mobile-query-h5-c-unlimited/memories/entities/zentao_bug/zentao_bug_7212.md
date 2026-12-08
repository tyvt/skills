# Zentao Bug 7212
Su Housing Flood C-end mobile query H5 pre-flood/mid-flood site-photo required-validation bug; fixed and closed on 2026-12-03.

## Ticket And Evidence
- Link: http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7212; type codeerror; DBX connection name "新禅道"; openedBy=lichandan.
- Defect: pre-flood/mid-flood inspection submission allowed missing site photos.
- Attachment fileID 25515 showed `#/pages/inspection/index?kind=pre` with "site photos" required at 0/6.

## Root Cause And Fix
- `src/pages/inspection/index.vue` `buildRemoteValues()` checked items and post-extra fields but did not check photos.
- `postInspectionValidate.ts` only enforced photo requirement for `kind==='post'`; store `validatePhotos` allowed an empty array.
- Screenshot fields such as `已落实整改隐患数量` came from `Ref8443Inspection.vue` through `isRef8443()`, but the test environment used `index.vue` because `.env` lacked `VITE_UI_REF8443`.
- Fix added photo-required validation in `buildRemoteValues()` at `index.vue:294-296`; `showError` used `toastError` to show `请上传现场照片`; draft-save path was unaffected.

## Verification And Commit
- dev branch was clean; AGENTS.md required a strict four-part skeleton; plan review scored 88/100, passed, and user confirmed implementation.
- Baseline build exited 1 because of a tee path issue but printed `DONE Build complete.`; fixed build exited 0 and chunk `pages-inspection-index` contained the new check; nginx served dist in place.
- Live verification on 2026-12-03 used local 8150 pre-flood page; local API proxy was absent, localStorage seeding failed, and `getCurrentPages` was not on window, so agent-browser `network route` mocked `/plan/complexPage` to return `测试小区` and real UI click injected complexId. With items empty and photos 0/6, submit showed toast `请上传现场照片` and URL stayed at `#/pages/inspection/index?kind=pre`; test 8152 required login, so UI area selection was unavailable.
- Evidence image `C:/Users/Administrator/AppData/Local/Temp/zentao-7212/zentao-7212-toast-20261203-114142.png` passed self-check and was user-confirmed; dev commit was `d44fb19` with remote SHA matching; lint was not run because the project had no eslint bin.

## Writeback And Closure
- Zentao writeback set status=resolved, resolution=fixed, assignedTo=lichandan reporter, resolvedBy=tiany executor; comment attached image fileID 25542 with action=resolved and files=25542; transaction committed after review.
- Original writeback values: product=36, project=141, execution=142, openedBy=lichandan.
- P0 handoff occurred at 1.02M cost; document `D:\plan\苏住房防汛C端\HANDOFF-CHAIN-bug7212-现场照片必填-hop1-20261203-1137.md`; chain_id=bug7212-现场照片必填校验, hop=1/10; reminder's "section 9" did not exist, and the continuation instruction was "## 新会话第一步".
- Next hop `schedule-292b0511-f913-4d28-ad64-dfd4cb8d977a` was scheduled for DTSTART 2026-12-03 11:38:19 as new_once, but was not continued because the current hop completed all pending work.
- Cleanup closed the browser, deleted TEMP screenshots, comment file, and `.task-state`, and left `git status` clean; section 4's five pending items were cleared, completion criteria were satisfied, and the chain terminated without another hop.


<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7212",
  "source_extraction_id": "88f5fe14d48d4261aedbdc26cbddfb4f",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "version": 3,
  "memory_type": "entities"
}
-->