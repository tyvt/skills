# Summary
In the 2026-12-09 bug7390 session, 苏住房防汛C端 completed five file changes for the portal logout/login fix: src/composables/usePortalNav.ts (new trusted-URL helpers and redirectToLogin), src/App.vue (call savePortalReturnUrl in onLaunch), src/utils/request.ts (401 branch uses redirectToLogin), src/pages/mine/index.vue and src/pages/portal/setting/index.vue (isLoggedOut guard, local user clear, toggle to logged-out UI and click-to-login). `npm run build` then passed with EXIT=0.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: ...task-state/build-after.log`。
17 | - **防汛C端 5 文件改动全部完成**（本 hop 新做，`git diff` 待新会话复核行数）：
18 |   - `src/composables/usePortalNav.ts`：新增 import `authStorageGet/Set/Remove`；`PORTAL_RETURN_URL_KEY='portal-return-url'`；`isTrustedPortalUrl()`（白名单后缀 zhishusz.com/zhi.com + 仅 http(s)，host===suffix 或 endsWith('.'+suffix)）；`savePortalReturnUrl()`（search/hash query 取 returnUrl，跳过 `from=handheld`，回退跨源可信 referrer）；`takePortalReturnUrl()`（一次性消费）；`buildPortalLoginUrl()`（hash 设为 `#/pages/login-design/index`）；`redirectToLogin(onLocalReLaunch?)`（门户来源整页跳门户登录页，否则 reLaunch 本地 login，带 complete 回调）。
19 |   - `src/App.vue:7,18`：import `savePortalReturnUrl`，在 `onLaunch` 首行调用（剥离 token/ticket 前）。
20 |   - `src/utils/request.ts:2,49`：import `redirectToLogin`，`handleUnauthorized()` 401 分支改为 `redirectToLogin(() => { handlingUnauthorized = false })`。
21 |   - `src/pages/mine/index.vue`：import 改 `redirectToLogin`（去 reLaunch）；加 `isLoggedOut` ref；`loadMine()` 加 `if(isLoggedOut.value) return`；`onLogout` 改为 portalSignOut(try/catch)+store.logout+清本地 mine.user+`isLoggedOut=true`（停留本页，不 reLaunch）；新增 `onRelogin()`；模板姓名→未登录、隐藏登录名/头像、按钮→点击登录并切 onRelogin。
22 |   - `src/pages/portal/setting/index.vue`：同 mine 模式（isLoggedOut / load guard / doLogout 清 user+isLoggedOut / onRelogin / 模板姓名登录名实名认证→未登录或—、按钮切换）。
23 | - **防汛C端 build：通过**。`npm run build`（默认 mode，前台直跑）EXIT=0，`DONE Build complete`。注：计划写 `uni build -m test`，但 `npx uni build -m test` 拉到错误全局 uni 包（TypeError: Cannot assign to read only property 'name'），`./node_modules/.bin/uni` bun bin 损坏（could not open bin metadata file）→ 改用 npm run build 通过，非代码问题。
24 | - 部署面板查询：手持B端 `projec...

<!-- MEMORY_FIELDS
{
  "event_name": "flood_logout_fix",
  "goal": "fix flood logout flows",
  "summary": "In the 2026-12-09 bug7390 session, 苏住房防汛C端 completed five file changes for the portal logout/login fix: src/composables/usePortalNav.ts (new trusted-URL helpers and redirectToLogin), src/App.vue (call savePortalReturnUrl in onLaunch), src/utils/request.ts (401 branch uses redirectToLogin), src/pages/mine/index.vue and src/pages/portal/setting/index.vue (isLoggedOut guard, local user clear, toggle to logged-out UI and click-to-login). `npm run build` then passed with EXIT=0.",
  "ranges": "13-23",
  "source_extraction_id": "ea15962aaf934d3a9645132f7e4883ec",
  "version": 1,
  "memory_type": "events"
}
-->