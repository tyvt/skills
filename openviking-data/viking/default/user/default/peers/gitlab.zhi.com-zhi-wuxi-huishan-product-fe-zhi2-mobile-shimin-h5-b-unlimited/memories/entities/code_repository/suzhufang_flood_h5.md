# Suzhufang Flood H5（记录）
Suzhufang Flood H5 is the Vue/TypeScript consumer-facing C-end H5 frontend for Suzhou housing flood-control services.

## Project And Proxy Configuration
- Local repository path is `D:\repository\苏住房防汛C端`, local URL is `http://localhost:8153/#/`, and the test nginx site on port 8153 serves `D:/repository/苏住房防汛C端/dist`.
- Default `VITE_PROJECT_ID` and `zhi-project-id` header value is `suzhufang`; API requests require `VITE_API_BASE_URL`, with `/api` recommended; `crypto-js` is present at `D:/repository/苏住房防汛C端/node_modules/crypto-js`.
- Captcha is fetched with `GET /v2.0/code`, normally through the `/api` reverse proxy; direct gateway `/v2.0/code` returned SPA HTML while `/api/v2.0/code` through port 8153 returned captcha JSON.
- Login endpoints excluded from unauthorized redirects are `/v2.0/security/auth/userLogin` and `/v2.0/security/auth/companyLogin`; the configured gateway host is `unlimited.c.h5-zhishu.shimin.mobile.v2.suzhufang.shiqu.suzhou.test.zhi.com`.
- `/api/v2.0/` and `/api/v3.0/` are proxied to the gateway with prefixes preserved, `/zhi2/` and `/zhi2-dev/` are also proxied there, and `X-Forwarded-For` is cleared because the gateway WAF rejects `XFF=127.0.0.1`.

## Authentication And Login
- `src/utils/authStorage.ts` provides `authStorageSet`, `authStorageGet`, and `authStorageRemove`; token key `flood-token-v1` (`TOKEN_KEY`) is managed by `setToken`, `getToken`, and `clearToken`; login user key `flood-login-user-v1` (`LOGIN_USER_KEY`) is stored via `authStorageSet(LOGIN_USER_KEY, JSON.stringify(user))`, read via `authStorageGet(LOGIN_USER_KEY)`, and removed by `clearLoginUser`.
- The port 8153 login page shows 用户登录 and 机构登录 options, textboxes, a 刷新验证码 captcha refresh button, and a 登录 button; `src/pages/login/index.vue` is the main login page (reference site 8443 version) with user/organization account/password tabs; captcha login by ID last four digits and subsystem selection moved to the portal H5 repository.
- Default login `tab` is `user`; user login uses username/userPwd, organization login uses unified social credit code orgCode/orgPwd, and the captcha entry appears only on the user tab; graphics captcha always requests the backend through the same-origin `/api` reverse proxy and is refreshable.
- `refreshCaptcha()` calls `fetchLoginCaptcha()` and reads `payload.enabled`; relevant modules import `fetchLoginCaptcha` and `getToken`.
- `src/pages/home/index.vue:51`: roles[].roleKey matching wyqy/wyqygly is B-end, empty roles/not logged in defaults to G-end; `src/pages/login/index.vue` gates captcha loading in `onMounted`/`watch` on `checkingPortalTicket` false and no token so captcha is not requested while portal-ticket login hides login content.

## Handheld Return URLs
- The app interacts with the property handheld B-end through `from=handheld` and returnUrl.
- `src/pages/inspection/index.vue:412-419`: closing the inspection form follows a trusted handheld returnUrl with a full-page redirect to the handheld workbench, otherwise keeps original fallback behavior.
- bug7216: the handheld entry explicitly carries a returnUrl to the handheld workbench tab; after submit `peekUrlReturnUrl()` reads it and uses `window.location.href = returnUrl`.
- `src/utils/request.ts` holds request/auth logic; `src/utils/request.ts:148-164` checks returnUrl against a trusted domain whitelist to prevent open redirects.
- bug7292: `from=handheld` and returnUrl must be in the same query container (search or hash query) to be consumed; a login returnUrl in the portal H5 outer search is not treated as the post-submit returnUrl; `src/utils/request.ts:412` contains `win.location.href = objectUrl` redirect logic.

## Portal Navigation And Pages
- `src/composables/usePortalNav.ts` centralizes portal routes, stores a trusted portal return URL under `PORTAL_RETURN_URL_KEY` when `trusted` is true, defines `PORTAL_TABS` 政策法规/新闻公告/流程指南/在线课堂/常见问题/经典案例 with `TAB_CODES` 1/6/2/3/4/5 (news announcements use `articlePage` default type '6'), provides `PORTAL_ROUTES` list/detail/webview/setting/profile/workbench/home/mine/login, and uses `uni.navigateTo` in `go()` and `uni.reLaunch` in `reLaunch()`.
- `src/utils/portalData.ts` `portalSignOut()` first calls `api.signOut()` when `usePortalApi()` is true (backend failures ignored so logout is not blocked), then clears local tokens; `src/pages/mine/index.vue` uses it in logout flow, loads user/unread/todo via `fetchMine()`, offers 资讯中心 and 任务中心 entries routing to `PORTAL_ROUTES.list('message')` and `list('task')`, had the personal-settings entry removed per 走查 row3, and logout confirms, calls `portalSignOut()` and `store.logout()`, then `reLaunch(PORTAL_ROUTES.login)`.
- `src/pages/mine/index.vue` self-heals avatar failures with `retryAvatar()` remounting `<image>` via `avatarKey` without changing URL (preserving OSS signature params), up to `AVATAR_MAX_RETRY = 2` with `AVATAR_RETRY_DELAY = 400` ms before gray placeholder; retry budget resets on `onShow` or avatar URL change.
- `src/pages/portal/setting/index.vue` is the 个人设置 page; it shows 头像/姓名/登录名/手机号/实名认证状态 from `fetchMine().user`, uses Skeleton placeholders while loading, and routes 个人信息/资讯中心/任务中心/通知公告/修改密码 to `PORTAL_ROUTES.profile`, `list('message')`, `list('task')`, and `list('notice')`; `onChangePassword()` toasts '请在门户端修改密码' because no password-change API is wired, deliberately avoiding a dead placeholder.
- In `src/pages/portal/setting/index.vue`, `onShow()` sets navigation title 个人设置 and calls `load()`, `onUnload()` increments `mineReqId`, and `load()` uses a request id to ignore stale `fetchMine()` responses and update loading only for the current request; avatar load/error flags reset only when the returned avatar URL changes, unavailable account data keeps existing placeholder values, and logout asks '确定要退出登录吗？' in a modal with confirmColor `#004fd0` before `doLogout()` calls `portalSignOut()`, `store.logout()`, and `reLaunch(PORTAL_ROUTES.login)`.

<!-- MEMORY_FIELDS
{
  "category": "code_repository",
  "name": "suzhufang_flood_h5",
  "source_extraction_id": "4684db0fcd77403baa34018314a0de2c",
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "version": 4,
  "memory_type": "entities"
}
-->