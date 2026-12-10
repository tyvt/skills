# zhi2-web-admin（实体记录）
zhi2-web-admin is a frontend project for Suzhufang web administration.
## Verification Environment
- The repository root used in this session was D:\repository\苏住房G.
- The inspected worktree was D:\repository\苏住房G\worktrees\bug7346-readcount.
- The local app was opened at http://localhost:8299/#/login.
- The temporary nginx config path was D:\nginx\conf\env-sites\zz-bug7346-verify.conf.
- The router source inspected was src/router/index.js, especially the guard logic on lines 180-254.
## Login API
- The login page obtains a captcha through $get('/code') and expects res.data as a base64 image and res.uuid as the matching uuid.
- /api/v2.0/code returned code 200 with a JPEG base64 captcha through the proxy.
- /v3/code returned 404 NOT_FOUND.
- The login POST body uses username, AES-encrypted password, code, and uuid.
- After login success, the app stores data.accessToken with setToken and resets roles and terminal type.
## Observed Barriers
- The test-mode build used an undefined base API prefix, so the app called /undefined/code.
- An app-init-loading overlay covered the captcha element and blocked clicking it.
- Token injection was followed by Admin-Token: null and no captured API requests.
- The router guard calls initUserAndRoutes() when roles are empty and logs out on failure.
## Response Decryption
- The response decryption utility is src/utils/responseDecrypt.js.
- crypto-js.min.js is bundled at public/assets/js/crypto-js.min.js (60,819 bytes) and loaded as an index.html global.
- The C-end 苏住房防汛C端 utility src/utils/responseDecrypt.ts was ported from this G-end file.

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "zhi2_web_admin",
  "source_extraction_id": "23d4304c3a984b68b991bdc4753a44a8",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "version": 2,
  "memory_type": "entities"
}
-->