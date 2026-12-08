# zhi2-web-admin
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


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "project",
  "name": "zhi2_web_admin",
  "source_extraction_id": "fca4bc671dd44f3eb55bdd25ea233a98",
  "version": 1,
  "memory_type": "entities"
}
-->