# Property Handheld B-End Login HTTP 400 Troubleshooting（记录）
This troubleshooting record covers Property Handheld B-End (物业手持B端) login-panel HTTP 400 "username or password error" and finally traced it to the effective 8180 nginx configuration disagreeing with the deployment-panel registry.

## Login Page And Form
- The real login page is `src/pages/login/index.vue`, with submit logic around lines 200-240; around lines 237-238, login errors cleared the code and refreshed the captcha.
- `validate()` required `form.code` and `form.uuid`; uuid came from `ImgCode` via `@get-code`; the only `uni-button` labeled "立即登录" was the login button.
- Native `fill` put values into three DOM inputs but did not trigger uni-app v-model `input` events, so Vue data stayed empty, login stayed at `#/`, and the page prompted for username; this stage was judged a v-model event issue rather than captcha recognition, then cost topped out and the work was handed off at hop6.
- 2026-12-09 code scan: `src/api/security.js` defines `userLogin(data)` POST `/security/auth/userLogin`, `portalTokenByTicket(ticket)` GET `/security/auth/portal/token` with `params {ticket}, silent: true, noAuth: true`, and `getPicture()` GET `/code`.
- 2026-12-09 code scan: `src/components/ImgCode/index.vue` `refresh()` calls `getPicture()`, disables captcha when `captchaOnOff === false` or `'false'`, uses `response.data` as the image and emits `getCode` with `response.uuid`; `resolveImageSource()` wraps base64 as data URIs, using `image/jpeg` for `/9j/` prefixes and `image/png` otherwise.
- 2026-12-09 code scan: `src/pages/login/index.vue` imports `encryptPassword` from `@/utils/passwordEncrypt`; `handleLogin()` calls `userLogin()` with `code`/`uuid`, accepts `accessToken || token`, calls `userStore.setLoginSession()`, then on success `uni.reLaunch` to `/pages/complex-select/index?from=login`.

## 2026-11-26 Request Evidence
- Both panel accounts returned HTTP 400 "username or password error"; netlog had only hop9's old captcha `6*6=36` `userLogin` with code=36 and HTTP 400, inconsistent with entered captcha 1; clicking produced no new request and the password field contained ciphertext `NE3Cqwy3nFw3Nna6VXxScQ==`, but later investigation overturned this stage's conclusion.
- After hop11 cleanly patched XHR and cleared netlog, clicking "立即登录" triggered a new `userLogin` with new uuid `041e…`, captcha `4+9=?` answer 13, and the same password ciphertext `NE3Cqwy3nFw3Nna6VXxScQ==`; the backend still returned HTTP 400, proving the request was sent with correct values and the issue was not captcha binding or clicking.

## Root Cause And Handoff
- Root cause: effective 8180 nginx config `物业手持B端-local.conf` reverse-proxied `/api/v2.0` to `https://www.ylzhwy.com:8081`, while the deployment-panel registry had `backend_gateway=http://unlimited.c.h5.query.mobile.v2.suzhufang.shiqu.suzhou.test.zhishusz.com` and `login_user=601117997`; the wrong gateway rejected valid credentials, so this was a conf/registry mismatch, not a code issue.
- Cost then reached 184k above the 150k limit and section 4 was non-empty, so the work was handed off to hop12; the handoff document and schedule `schedule-0faf1e43…` set new session `session-71da…` to trigger at 17:01:03.

<!-- MEMORY_FIELDS
{
  "category": "troubleshooting",
  "name": "suzhufang_login_400",
  "source_extraction_id": "90468cc9973e4cbc9147a82a81f00d6d",
  "source_extraction_ids": [
    "c8bbf425d48247e496d0f81cbbf93354",
    "d8e6401ac0de4bcda940b88f5e81ecbf"
  ],
  "version": 3,
  "memory_type": "entities"
}
-->