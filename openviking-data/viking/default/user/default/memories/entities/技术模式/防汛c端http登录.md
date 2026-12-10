# Flood Control C-end HTTP Login（记录）
Flood Control C-end H5 HTTP login chain, credential behavior, and agent-browser input techniques for bypassing form-login bottlenecks.

## Browser Login Behavior
- In early new browser sessions with no localStorage token, an empty rescue list ("暂无求援记录") means not logged in; a full re-login per handoff document section 7 is required; after login the first rescue work order is QYGD20261123000006.
- The captcha field must be entered with `type`, not `fill`, because uni-app v-model does not respond to `fill`; if the password field reports "位数不能多于16位", verify the actual length, clear it, then type to avoid repeated appending.
- Failed login stays on the login page with no token written, a refreshed captcha, and cleared inputs; success jumps to the home page (`TOKEN_OK`).
- After a successful login, the token is about 270 characters; inject it into the browser, reload, and write the `loginUser` cache to avoid missing avatar or user information.
- The privacy tree entry `deploy_env-flood-c-test` had a configured `password` only and no `username`, so prior sessions were searched for the account that had worked with HTTP login.

## HTTP Login Timeline
- On 2026-11-25, the uni-app login form repeatedly timed out in agent-browser; HTTP-level login (fetch captcha, recognize it, AES-encrypt the password, POST to the login API) was more reliable and produced a token, role `admin`, and `terminalType G`; pending work order 2125426551918952449 (QYGD20261125000005) was used for validation.
- On 2026-11-25, C-end HTTP login troubleshooting found that an unpaired captcha and uuid caused failures; check `captchaOnOff` configuration and captcha-script invocation, fill the captcha on the same agent-browser page to avoid uuid mismatch, and use 8162 browser token injection for historical-page validation.
- On 2026-11-26, 8162 login was still blocked by graphical captcha and session binding; the workflow switched to direct `userLogin` API credential validation and then injected the successful token into the browser for business validation.
- On 2026-11-26, flood-control large-screen E2E login adopted the convention of taking plaintext captcha from `/v2.0/code` to complete login, then entering the large screen to verify that hovering no longer shows a detail card.
- Since 2026-12-05, login has used `/v2.0/security/auth/userLogin`, with AES-encrypted password and plaintext captcha available from `/v2.0/code`; correct credentials come from `deploy_env.fangxun-c.dev.admin`, while a G-end account gets a wrong-password error on this gateway.

## Login Code And Payload
- In `D:\repository\苏住房防汛C端\src\stores\flood.ts`, `login(username, password, captcha?, mode: 'user' | 'org' = 'user')` sends account login to `/v2.0/security/auth/userLogin` and organization login, for unified social credit codes, to `/v2.0/security/auth/companyLogin`.
- The payload is `{ username, password: aesEncrypt(password) }`; `code` and `uuid` are added only when both captcha code and uuid are present, and `authRequest` is called with `method: 'POST'`, `data: payload`, `token: false`, and `raw: true`.
- The login response must have `code === 200`; otherwise the app throws `body.msg` or "登录失败"; the token is taken from `data.accessToken` or `data.token`, and missing token throws "登录失败：未获取到令牌" before `setToken(token)`.
- `userLogin` and `companyLogin` directly return user information such as `nickName`, `userName`, `userId`, `phone`, and `roles`; the app merges nested `data.user` with flat `data`, removes `token`, `accessToken`, and `user`, and stores the result in the `loginUser` cache.
- For bug6768, login responses lack `avatar` while the "我的" page reads `loginUser.avatar`; `onLaunch` validation only runs on cold start, so after reLaunch a new login shows a grey placeholder until restart. The code therefore calls `/v2.0/system/user/getInfo` immediately after login, handles raw or expand-encrypted responses through `extractLoginUser`, and merges only non-empty `avatar` and `phone` so undefined fields do not overwrite `nickName` or `permissions`; timeout, 500, or no avatar does not block login.

## Encryption And Captcha
- `src/utils/aes.ts` uses AES-256-CBC with PKCS7 padding and Base64 ciphertext output; it is aligned with backend `com.zhishu.common.core.utils.AESUtil` AES/CBC/PKCS5Padding, which is equivalent to PKCS7 for 16-byte blocks.
- The AES constants are `key = 'A-16-Byte-keyValA-16-Byte-keyVal'` (32 bytes, AES-256) and `iv = 'A-16-Byte-String'` (16 bytes); `aesEncrypt` and `aesDecrypt` use crypto-js and UTF-8 parsing.
- The crypto-js implementation replaced a handwritten AES implementation because its `initTables` loop started at 2, leaving `SBOX[1]` missing and producing ciphertext mismatches with the backend; the issue is documented in `plan/bug-login-aes-mismatch-20261117.md`.
- `src/utils/request.ts` skips authorization for `/v2.0/security/auth/userLogin` and `/v2.0/security/auth/companyLogin`; gateway captcha is fetched with `GET /v2.0/code`, and captcha is considered enabled when `body.captchaOnOff !== false` and both `body.uuid` and `body.data` are truthy.
- `src/utils/responseDecrypt.ts` decrypts response wrapping by using RSA/ECB/PKCS1Padding to decrypt the AES key, then AES/CBC/PKCS5Padding (PKCS7) with an all-zero IV to decrypt the body.


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "防汛C端HTTP登录",
  "source_extraction_id": "23c6fd9794ac427b94cdb980060904fc",
  "version": 2,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "防汛C端HTTP登录",
  "source_extraction_id": "23c6fd9794ac427b94cdb980060904fc",
  "version": 2,
  "memory_type": "entities"
}
-->