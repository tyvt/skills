# zhi2-mobile-shimin-h5-b-unlimited
The zhi2-mobile-shimin-h5-b-unlimited project is a uni-app Vue3 H5 submodule for the Suzhou housing handheld B-end redirect domain, GitLab path zhi-wuxi-huishan-product-fe/zhi2-mobile-shimin-h5-b-unlimited, branch main-suzhufang.

## Configuration And Deployment
- `src/env/mp.js:6` defines `H5_BASE`; `src/pages/workbench/index.vue:221` composes `${H5_BASE}/#${route}`; stored values must not have a trailing slash. On 2026-11-30 the current value was `http://unlimited.c.h5.query.mobile.v2.suzhufang.shiqu.suzhou.test.zhishusz.com`, replacing the old `...test.zhi.com` domain the same day.
- The deployment panel key is 物业手持B端 (`wuye-handheld`) with only `local:8180` and `test:8182`; on 2026-12-03 `test:8182` served the latest dist and proxied the test backend, with handheld test build-commit `3edd58c`.
- On 2026-12-03 the user supplied the non-SSL-VPN handheld test domain `http://unlimited.b.h5.shimin.mobile.v2.suzhufang.shiqu.suzhou.test.zhi.com`, equivalent to `.zhishusz.com`; `curl` worked but agent-browser showed `ERR_BLOCKED_BY_CLIENT`, including in a new session.
- On 2026-12-03 handheld SSO return parameters were received by `peekUrlParam('returnUrl')`; the receiving end required no changes.

## Workflow And Commits
- Before changes, use plan/todo and a baseline `npm run build` exit 0; after changes, `npm run build` must also exit 0, and H5 changes additionally use `npm run build:h5` (bug7240 exit 0 on 2026-12-03).
- The global Git credential helper `manager` fails in this shell; use `wincred` with `git-credential-wincred.exe`.
- The `H5_BASE` commit `0bc7609` was rebased onto a newer `origin/main-suzhufang` containing 5 remote commits and pushed as `5ad195d..0bc7609`; pre-existing untracked `bun.lock` was not included.
- Bug7216 returnUrl workbench redirect: commit `65539f4` was pushed to `main-suzhufang` (local/remote SHA equal, fast-forward), changing `home/index.vue` and `workbench/index.vue` to carry the workbench tab return URL; the 3 lint errors at `home/index.vue:359` were pre-existing, and this change touched 443-460/234-250.
- On 2026-12-04 the personal-center fix was committed and pushed as `c9eb164` (after logout it stays on the My page and shows a login entry; clicking starts re-login), changing `src/pages/profile/index.vue` and `src/store/user.js` (+23/-5), lint exit 0, `main-suzhufang` local=remote; the user explicitly handles deployment testing and ZenTao 7120 was not written back.

## Relative Path Refactor
- On 2026-12-04 the user required static assets, API access, and jump/attachment URLs all to be relative for subpath deployment; plan_review PASS was 76/100, the user confirmed implementation, and commit `dbee504` was pushed to `main-suzhufang`.
- Added `src/utils/resolveAssetUrl.js:1`: H5 resolves stripped-leading-slash values with `new URL(rel, location.href)` against the current page and passes full URLs/empty values through; the MP branch returns the original value to preserve miniprogram absolute-domain semantics; Vite `base: ''` was already relative.
- API `src/api/index.js:11` H5 baseURL goes through the utility; `.env` base `VITE_APP_API_BASE_URL=/api/v2.0` and dev `/api` proxy are unchanged; `src/env/mp.js:1` `BASE_URL` is independently hardcoded, MP uses `${BASE_URL}/api/v2.0` not `.env`, so changing `.env` does not affect MP.
- Static resources in `ZsImage`, `ZsEye`, `CustomTabbar`, `GlobalAuthDialog`, and login/message/org/cashier/inspection/repair and other 16 files changed `/static` and `/images` to the utility while `import @/static` stayed unchanged; URL concatenation at `announcement/detail.vue:127`, `home/index.vue:450`, `workbench/index.vue:242`, and `utils/index.js:346` used the utility, for 17 modified files plus 1 added.
- `manifest.json` has no explicit `router.mode`, H5 defaults to hash routing, so `new URL(rel, href)` is safe for deep-path parsing.

## Validation And Follow-Up
- Relative-path validation: before/after `build:h5` both reported Build complete; grep found zero `/static`, `/images`, and `location.pathname` residue; the remaining 3 `window.location.origin` uses are only environment checks/logging, not URL concatenation; agent-browser root local assets were all 200 with no new 404s; interface 502s were due to the local backend gateway not running (environmental) and favicon 404 was pre-existing.
- Four unrelated untracked files (`({src`, `i.src.slice(0`, `_review.json`, `bun.lock`) were not included in `dbee504` and can be cleaned.
- On 2026-12-04 the user reported the online subpath `https://szf.szzfcjj.cn/shimin/` still "not working"; root cause not located; local root path passed but online failed; follow handoff document section 9 to run the diag script for real capture, and the script is ready.
- agent-browser must run open→capture→screenshot→close serially in one script or capture is empty; because the cost ceiling was hit, a hard P0 handoff continued online investigation (chain_id=物业手持B端相对路径线上排查, hop=1/10).


<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "zhi2_shimin_suzhufang",
  "source_extraction_id": "643f3523049647d7be74365318694d68",
  "version": 22,
  "memory_type": "entities"
}
-->