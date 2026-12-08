# Suzhou Housing Flood-Control C-End Mobile
A uni-app Vue3 H5 mobile query application for Suzhou housing flood prevention (苏住房防汛C端), including property-management monthly reports and the shuzhi dashboard.

## Description
- Package: `suzhufang-flood-mobile@0.1.0`; repository path `zhi/suzhou/shiqu/suzhufang/fe/zhi2-mobile-query-h5-c-unlimited`; local directory `D:\repository\苏住房防汛C端`.
- Uses uni-app (`uni build`), Vitest unit tests, Node v22.23.4 / NPM 10.9.9, bun@1.4.4, Node engine >=22.12.0, and frozen `bun.lock`; missing `vue-tsc`/`uni` entries require dependency installation before typecheck/build.
- Default CI branch is dev (commit 828c2619 as detached HEAD); build profile is dev via `/home/gitlab-runner/scripts/nodejs-build.sh`; CI runs on gitlab-runner 16.9.0 (`zhi-runner-pre`).
- Unit tests are `tests/request.test.ts`, `tests/photos.test.ts`, `tests/counter.test.ts`, and `tests/flood.test.ts` (20 cases); H5 uses a custom tabBar with 首页/工作台/住房服务/我的.
- Relation facts: Lead assigns tasks and build coordination; data-builder edits the data page in the same worktree and shared dist and must be notified before build; an earlier split assigned tab-aligner to workbench/build and the agent to shuzhi dashboard implementation; the AI assistant implemented `src/pages/mine/index.vue`.

## Environment and Deployment
- Main path `D:\repository\苏住房防汛C端` was recorded under a no-direct-modification constraint, with the unique writable worktree `D:\repository\苏住房防汛C端-wt-login-align` on branch `fix/login-design-align`; historical worktrees include `-wt-shuzhi`, a 2026-11-16 record notes direct dev-main-worktree changes when only `.task-state/` was untracked, and task logs are under `.task-state/` such as `typecheck-after-fix.log` and `deps-install.log`.
- Local deployments used `http://127.0.0.1:8095/` pointing to worktree dist and, on 2026-11-27, `http://localhost:8150/` reading the rebuilt dist; nginx local config `D:/nginx/conf/env-sites/防汛C端-local.conf` listens on 8150 and `防汛C端-test.conf` also serves `D:/repository/苏住房防汛C端/dist`.
- nginx serves dist directly, so rebuilds are picked up after reload; the local nginx config is auto-generated and should not be edited by hand.
- Deployment panel settings: 防汛C端 test port 8162 and dev port 8161; recorded build commands are `bun run build` and `npm run build:h5`, and E2E command is `npm run test:e2e:shuzhi`.
- Reference site `http://localhost:8443/` is Figma Make React; the shuzhi page path is login, select 物业手持端, then bottom 数智; Chromium path is `C:\Users\Administrator\AppData\Local\ms-playwright\chromium-1243\chrome-win64\chrome.exe`; watchdog script `D:/repository/skills/dsh/scripts/task-watchdog.ps1` takes Name, Command, LogPath, StatePath and must start from the project root.

## Features and Authentication
- H5 persists the auth token in `sessionStorage` under `flood-token-v1`, while mini-program/App use `uni.storage`; `src/utils/authStorage.ts` provides `authStorageGet`, `authStorageSet`, and `authStorageRemove`, `isH5Session()` returns false in test mode, the logged-in user is JSON under `LOGIN_USER_KEY`, and browser `eval` writes hit SecurityError because of `sessionStorage`, so use `storage session set` via CDP.
- Captcha is `GET /api/v2.0/code`, returning a `uuid` plus base64 image data; login is `/api/v2.0/security/auth/login` and requires a captcha; nginx proxies `/api/v2.0/` and `/api/v3.0/` unchanged to gateway `unlimited.c.h5-zhishu.shimin.mobile.v2.suzhufang.shiqu.suzhou.dev.zhi.com` and clears `X-Forwarded-For` because the gateway WAF rejects `XFF=127.0.0.1`.
- `src/utils/request.ts` derives the API base from `VITE_API_BASE_URL` at runtime via `isConfigured()`/`getApiBase()`; test environment domains are `zhufang.shiqu.suzhou.test.zhishusz.com` and `uzhufang.shiqu.suzhou.test.zhishusz.com`.
- H5 login has a 用户登录 tab with username, password, and graphic arithmetic captcha; SMS login uses phone number, last four ID digits, and SMS code; on 2026-11-25 test credentials matched the G-end account referenced by `{{ov_privacy:default:viking://~/privacy/credential/deploy_env-huishan-g-dev#/values/username}}`, and on 2026-11-27 automation needed Enter in the captcha field to trigger `@confirm="submit"`.
- Homepage data is taken from `src/utils/portalData.ts` (~121 lines) and loaded by `src/pages/home/index.vue` (~26 lines); the form page `src/pages/project-check/form/index.vue` supports `local=1` local draft mode, with drafts written to localStorage by the 发起检查 flow before they can be read.

## Verification and History
- Authoritative design is `artifacts\design-mine-mine.webp` (820×1800, i.e. 410×900@2x), requiring 100% fidelity for colors, radius, spacing, and font sizes; on 2026-11-27 the project raised only <14px fonts to 14px across 25 files and 223 places (206 CSS px, 9 ECharts `fontSize: 12`, 2 rpx, 6 SVG `setAttribute`), leaving >=14px unchanged; 390×844 homepage checks showed `.notice-text`, `.key-title`, `.key-row-label`, `.stat-label`, and `.todo-sub` at 14px, while `.key-row-value` (18px) and `.card-title` (15px) stayed unchanged; screenshot `C:\Users\Administrator\AppData\Local\Temp\font14-home-20261127-172859.png` must not be deleted before user confirmation.
- On 2026-11-14 homepage five APIs were changed to independent empty-state fallbacks and load/study-tab exception handling without changing paths or parameters; the H5 build passed with only Sass deprecation warnings, typecheck had 26 pre-existing errors but no homepage-related errors, and on 2026-11-27 baseline and post-change builds passed with EXIT=0 and zero residual <14px font sizes.
- On 2026-12-07 style audit: `src/styles/theme.css` form classes were used by `sec-item-label` in 1 file, `seg-choice` in 1 file, `choice` in 5 files, and `stepper-button` in 3 files across flood-control pages; `.bottom-nav-image` was used only by `src/components/BottomNav.vue`, with global rules in `src/styles/theme.css:69` (21px) and `:72` (selected `saturate(1.9)`) and a scoped override in `BottomNav.vue:32` (24px) after use at `:22`, so changing the scoped rule does not affect other components.
- Upload prompt was standardized as 请上传大小不超过 5MB 格式为 png/jpg/jpeg 的文件, used at `rectify/index.vue:238` and `Ref8443Inspection.vue:234`; on 2026-11-25 ZenTao defect 6957 fixed line 456 of that prompt text (one line), with before/after builds passing exit 0. On 2026-11-27 P0 handoff `D:\plan\苏住房防汛C端\HANDOFF-CHAIN-防汛C端全项目字号下限14px-hop1-20261127-1730.md`, chain_id=防汛C端全项目字号下限14px, hop=1/10, recorded confirmed verification plus commit/push authorization but left `git commit`, `push origin dev`, process-artifact cleanup, and background-task finalization for the next session.
- On 2026-12-08 `src/pages/monthly-report/form.vue` and `src/styles/monthly-report.scss` were updated to compute ancestor headings from leaf path diffs and render `.mr-group-title` views, `tests/e2e/monthly-report-3098.spec.ts` was updated with monthly-report flows, typecheck failed with exit code 2, the post-fix uni-app build passed with exit code 0, and a targeted run at `http://127.0.0.1:8150/#/pages/monthly-report/form?id=2127432475395325954` showed title 物业管理信息月报填报, progress 0/1, and 暂无填报项.

<!-- MEMORY_FIELDS
{
  "category": "software_project",
  "name": "suzhufang_flood_mobile",
  "source_extraction_id": "427a3e60bdb446b4941fb921f6924f49",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "version": 4,
  "memory_type": "entities"
}
-->