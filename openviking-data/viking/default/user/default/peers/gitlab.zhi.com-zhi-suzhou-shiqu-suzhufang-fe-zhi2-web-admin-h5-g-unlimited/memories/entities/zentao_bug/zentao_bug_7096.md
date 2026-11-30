# ZenTao 7096 Approval Flow Drawer Covering Navbar
ZenTao 7096 is a zhi2-web-admin (Su Housing G) defect on the "专业化物业管理住宅小区详情" page where the approval-flow drawer covered the top navbar and overflowed the viewport; the CSS fix was fully delivered and the handoff chain terminated on 2026-11-30.

## Defect And Reproduction
- Link http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7096; Page type, handler tiany, environment 客测 (UAT).
- Clicking 「流程查看」 opened the 「审核流程」 drawer covering the navbar bottom by ~54px; baseline eval: drawer top=56px, height=581px, bottom=637px past viewport 581px, navbar 0–110px.
- Deploy panel project key `suzhufang-g`, no uat env, local=8165, test=8167; ZenTao screenshot was used to locate the target page.

## Root Cause And Fix
- Navbar grew 56px→110px (commit d12416cff, 2026-11-16) while shared `attachmentDraw.vue` kept `top: 56px` (2025-10-10); `main.js:6` imports `@/styles/index.scss` whose `@use './variables.css'` loads variables globally, so a CSS variable became the single source.
- User-approved 3-file CSS fix: `variables.css` added `--navbar-height` (110px, 56px below 640px); `Navbar.vue` height/min-height and `attachmentDraw.vue` drawer top/height now use the variable.
- Plan reviewed twice (92/PASS/no P0), approved_sha256=e58d0976…; ESLint passed, npm test exit 0, dist refreshed; 2 pre-existing unrelated dirty files (flood/screen) excluded from commit.

## Verification
- 8167 real-device eval passed: desktop 1440×900 drawer top=110, bottom=900=viewport, navbar 0–110; narrow 500×800 top=56, bottom=800=viewport, navbar 0–56; no overlap or overflow.
- Timestamped screenshots `drawer-desktop-20261130-114511.png` and `drawer-narrow-20261130-114506.png` (saved in `TEMP/zentao-7096/`) were self-checked, embedded and presented in session, and the user confirmed verification passed.

## Delivery And Cleanup
- This was hop2 of the 10-hop chain (hop1 handoff doc `D:/plan/苏住房G/HANDOFF-CHAIN-bug7096-审批流程抽屉盖住导航栏-hop1-20261130-1142.md`, 9 sections); after stashing others' dirty files and rebasing, only the 3 files were committed: submodule `318a91067`, parent `36e7e8a`, both pushed to `develop/v2.6.2-suzhufang`.
- ZenTao updated to resolved/fixed, resolvedBy=tiany, assignedTo returned to openedBy zhunan; comment embedded both images (fileID 25008/25009); in-transaction and post-commit checks passed.
- Cleaned only bug7096 artifacts (`TEMP/zentao-7096/`, `.task-state/build-bug7096.*`); preserved other task's `build-bug7097.log` and others' dirty files; all pending items cleared and chain terminated with no next hop.

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7096",
  "source_extraction_id": "64ee97109a0f4a908d421e8938a245ea",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "version": 2,
  "memory_type": "entities"
}
-->