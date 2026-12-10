# zhi2-mobile-shimin-h5-b-unlimited（实体记录）
Huishan product B-end property handheld H5 repository at `D:\repository\物业手持B端`.

## Repository And Environment
- GitLab remote is `gitlab.zhi.com/zhi/wuxi/huishan/product/fe/zhi2-mobile-shimin-h5-b-unlimited.git`; pushing `main-suzhufang` was redirected there; working branch is `main-suzhufang`.
- Homepage route is `#/pages/home/index` at `http://localhost:8182/`; deploy-env project `wuye-handheld` (物业手持B端) had `login_user` 601117997; `shouchi-b` was invalid.
- `D:\repository\skills\deploy-env\query_env.py` reads `registry.sqlite` beside it with `SELECT FIELDS FROM env_registry WHERE project=? AND env=?`, only reads the DB, and never stores or returns plaintext passwords; on 2026-12-09 direct SQLite showed `project=物业手持B端` and `project_key=wuye-handheld`, so querying `wuye-handheld` as `project` fails.
- 2026-12-09 registry: local port/port_base 8180, dist `D:/repository/物业手持B端/dist`, backend `http://127.0.0.1:8080`, frontend `http://localhost:8180`, health up `2026-12-09T16:21:36`; test port 8182/port_base 8180, same dist, backend `http://unlimited.c.h5.query.mobile.v2.suzhufang.shiqu.suzhou.test.zhishusz.com`, frontend `http://localhost:8182`, health up `2026-12-09T16:21:36`; both enabled, `login_user` 601117997, secret_ref `{{ov_privacy:default:viking://~/privacy/credential/deploy_env-wuye-handheld-local-property#/values/password}}`.

## Env And API Configuration
- `src/env/mp.js`: `H5_BASE` = `http://unlimited.c.h5.query.mobile.v2.suzhufang.shiqu.suzhou.test.zhishusz.com`; comment says workbench entries jump to sibling flood-control H5 `/pages/*` and append `from=handheld` for filter/button trimming.
- `src/api/index.js`: H5 `BASE` = `resolveAssetUrl(import.meta.env.VITE_APP_API_BASE_URL)`; MP-WEIXIN imports `BASE_URL` from `@/env/mp.js`, sets `BASE` = `${BASE_URL}/api/v2.0`; develop `BASE_URL`/`IMAGE_BASE` = `http://unlimited.g.h5.admin.web.v2.product.unlimited.unlimited.dev.zhi.com`; trial = `https://www.ylzhwy.com:19002`.
- Observed dev env: `VITE_APP_API_BASE_URL=/api/v2.0`, `NODE_ENV=development`, `VITE_REGIN_CODE=320513`, `VITE_APP_API_PROXY` lines `https://www.ylzhwy.com:8081` and `http://unlimited.g.h5.admin.web.v2.suzhufang.shiqu.suzhou.dev.zhi.com`, `VITE_APP_VCONSOLE=1`, `VITE_APP_LNG=120.737506`, `VITE_APP_LAT=31.329452`, `VITE_APP_LINGXI_APPID=B1573177742346624`, `VITE_THIRD_URL=https://businessmobile.wxbdc.net/wx-search-mobile`, and `VITE_APP_EXPAND_ENCRYPT_PRIVATE_KEY` for response RSA encryption (value redacted).
- Observed test env: `VITE_APP_API_BASE_URL=/api/v2.0`, `NODE_ENV=development`, `VITE_REGIN_CODE=320513`, `VITE_APP_API_PROXY=http://unlimited.c.h5-zhishu.shimin.mobile.v2.suzhufang.shiqu.suzhou.test.zhi.com`, `VITE_APP_VCONSOLE=1`, same LNG/LAT, same Lingxi appid, same third-party URL, and response RSA private key.
- Captcha JSON keys were `msg`, `code`, `data`, `captchaOnOff`, `uuid`; `data` was a base64 JPEG beginning `/9j/4AAQSkZJRgABAgAAAQABAAD/2w`.

## Login Logout And Signing
- `src/pages/profile/index.vue`: `isLoggedOut`; `handleLogout()` confirms, calls `userStore.logout({ redirect: false })`, falls back to `userStore.clear()` on error, and sets `isLoggedOut = true`; `handleRelogin()` calls `redirectAfterLogout()`.
- 2026-12-09 bug7390 fix in `src/pages/profile/index.vue`: `displayName` returns '未登录' when `isLoggedOut`, otherwise `profile.nickName || profile.userName || '当前用户'`; `ZsImage` avatar renders only when `profile.avatar && !isLoggedOut`; `departmentName` and `sexIcon` are blank when logged out; `handleLogout()` clears `profile.avatar/userName/nickName/sex/deptName` before setting `isLoggedOut = true` to avoid stale account data on re-render.
- `src/pages/profile/index.vue` initializes profile from `userStore.avatar`, `username`, `nickname`, `organizationName`, and `sex`; `onShow` with token calls `getSystemProfile({ silent: true })` and applies `userStore.setSystemProfile(response)`.
- `src/api/security.js`: logout is GET `/security/ctAuth/logout`; `src/utils/ticketAuth.js`: `redirectAfterLogout()` is used after logout/relogin; `takePortalReturnUrl()` reads/clears `PORTAL_RETURN_URL_KEY` once (http/https only); `redirectAfterLogout()` clears sessionStorage `app`/`history`/`owner`/`vote`, redirects to portal return URL hash `#/pages/login-design/index` for ticket logins or `${window.location.origin}/#/pages/login/index` otherwise, returning true/false.
- `src/utils/ticketAuth.js`: `redirectToLogin()` (bug7390) calls `takePortalReturnUrl()` for no-login-state pages; trusted portal URL + `window.location` leads to `window.location.href = buildPortalLoginUrl(portalUrl)` and true, otherwise `uni.reLaunch({url:'/pages/login/index'})` and false; `buildPortalLoginUrl()` only replaces hash with `#/pages/login-design/index`, keeping origin/pathname.

## User Store And Ticket Auth Call Sites
- `src/store/user.js`: Pinia key `user`; `clear()` = `$reset()` + `setToken('')`; `logout()` = `signOut()`, clear state, optional redirect; state fields avatar, token, userId, username, nickname, identityLastFour, hasPassword, phone, email, sex, securePhone, roles, permissions, roleGroup, postGroup, organizationId, organizationName, terminalType, projectId, projectName, selectedComplex; `getUserInfo()` calls `queryUser({ 'Desensitize-Flag': 0 })`; `redirectAfterLogout()` is called only when `redirect` is true around line 235.
- Password encryption uses CryptoJS AES/CBC/PKCS7 with `PASSWORD_KEY='A-16-Byte-keyValA-16-Byte-keyVal'`, `PASSWORD_IV='A-16-Byte-String'`, and empty input returns ''; `src/api/index.js` sets Authorization, zhi-project-id, and sign/nonce/timestamp headers from `src/utils/sign.js`.
- `src/utils/sign.js`: `getHeader()` uses the first 10 digits of `Date.now()` for timestamp and nonce, `getSign()` HMAC-SHA256/Base64 signs decoded sorted Java-style parameter strings, and `parseQueryString()` converts duplicate keys to arrays.
- `src/hooks/useAuthPage.js`: imports/calls `redirectToLogin` for no-login-state; bug7390 comment says portal-source goes to portal login and direct source goes to local login; `src/pages/workbench/index.vue` validates login state at operation entries, calls `redirectToLogin()` when unauthenticated, and redirects portal-source users to portal login.
- `src/pages/login/index.vue` imports `peekUrlTicket`, `stripUrlTicket`, `savePortalReturnUrl` and calls `savePortalReturnUrl()` around line 262; 2026-12-09 scan of `src/utils/ticketAuth.js` showed exports `savePortalReturnUrl()`, `takePortalReturnUrl()`, `buildPortalLoginUrl()`, `redirectToLogin()`, and `redirectAfterLogout()`, with comments saying login state is cleaned via `userStore.clear()` and `takePortalReturnUrl()` before redirect.

<!-- MEMORY_FIELDS
{
  "category": "code_repository",
  "name": "zhi2_mobile_shimin_h5_b_unlimited",
  "source_extraction_id": "4684db0fcd77403baa34018314a0de2c",
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "version": 17,
  "memory_type": "entities"
}
-->