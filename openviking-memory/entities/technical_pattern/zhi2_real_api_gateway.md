# Suzhou Housing flood-control C-end real API gateway and proxy configuration（记录）
The flood-control C-end H5 (`zhi2-mobile-query-h5-c-unlimited`, source session 2026-11-11) real-API testing details cover gateway addresses, proxy traps, and auth status.

## Gateway And Local Configuration
- The real API gateway is `c.h5-zhishu.shimin.mobile.v2.suzhufang.shiqu.suzhou.test.zhi.com` (remove the `unlimited.` prefix).
- `vite.config.ts` default `VITE_API_PROXY_TARGET` points to `unlimited.c.h5-zhishu...`, which is the front-end SPA itself, so `/api` returns 404 and dev cannot reach the backend.
- Fix: local `src/.env` sets `VITE_API_PROXY_TARGET` to the real gateway and keeps `VITE_API_BASE_URL=/api`, `VITE_PROJECT_ID=suzhufang`, and `VITE_DATA_MODE=remote`.
- `src/.env` is ignored by `.gitignore` (line 11), so switching local real API mode is safe and not committed.

## Endpoint Liveness And Authentication
- `GET/POST /api/v3.0/portal/appLogin/apps` returns 500 at the gateway (route exists and reaches backend), indicating the endpoint is alive.
- No token and fake Bearer tokens both return 500; a valid login-state Bearer token is required for data.
- `portal/appLogin/captcha` also returns 500 without a token, suspected gateway edge rejection of plain http; retest with https.
- 2026-11-25: test login `/v2.0/security/auth/login` worked (`captchaOnOff=True`) and returned accessToken plus roles=[admin], roleKeys=[admin], deptId=1; Bearer-token getInfo/treeInPermission/getKeyData/getBenefitData all returned 500 "internal server error", while token-free `region/list` returned 200 real data.
- 2026-11-25: the front end stores token as `flood-token-v1` and login user as `flood-login-user-v1`; injected requests carry `Bearer <token>` plus projectId from `getProjectId` as `suzhufang`.

## Dev Gateway And Request Wrapping
- G-end dev gateway domain is `unlimited.g.h5.admin.web.v2.suzhufang.shiqu.suzhou.dev.zhi.com`; the flood-control C-end registry has no dev record, only test.
- Company dev gateway `/v2.0/...` returns front-end HTML (SPA fallback); `/api/v2.0/...` is the backend API; `GET /api/v2.0/article/visitLog/count` returned 200 with uv=1/pv=2.
- 2026-12-05: `src/utils/index.ts:43-46` automatically prefixes requests with `api/v2.0/`, and `src/utils/index.ts:55-70` returns `res.data`; curl bypassing this layer must write `/api/v2.0/...` explicitly, and page code should not unwrap a second `res.data`.
- 2026-12-05: dist bakes `VITE_API_BASE_URL` as `./api`, resolving to `/api` under hash routing; GET `/api/v2.0/code` works, and POST `/api/v2.0/property/monthlyReport/page` returned total=40.

## Flood Business Gateway Reachability (2026-12-08)
- Dev gateway 127.0.0.1:8150: login works but all flood business APIs return 404 "服务未找到" — `/api/v2.0/safety/flood/rescue/page`, `/v2.0/safety/flood/rescue/{id}`, `/api/v2.0/safety/flood/inspection/page`, and `/api/v2.0/safety/flood/plan/complexPage` all failed; the business backend is not deployed on dev, consistent with the handoff document.
- Test gateway 127.0.0.1:8162 is the reachable path: nginx `防汛C端-test.conf` listens on 8162, root `D:/repository/苏住房防汛C端/dist`, and proxies `/api/` to `http://unlimited.c.h5.query.mobile.v2.suzhufang.shiqu.suzhou.test.zhi.com`; flood business APIs respond there (no token returns 401 "令牌不能为空" rather than 404).
- On 8162 login works via `GET /v2.0/code` captcha and `POST /security/auth/login`, which returns an accessToken; requests carry `Bearer <token>` plus `zhi-project-id` (`suzhufang`).
- `src/utils/request.ts` injects `zhi-project-id` and `Authorization: Bearer <token>`, stores the token under `flood-token-v1`, and provides URL token helpers `peekUrlToken`/`stripUrlToken`; loading `#/?token=<token>` in the browser bypasses the login page and reaches the home page ("首页").
- 2026-12-08: nginx on 127.0.0.1:8150 served the built dist with VITE_API_BASE_URL=./api, so getInfo resolved to `http://localhost:8150/api/v2.0/system/user/getInfo`; without a valid token it returns 401 and redirects to login.
- 2026-12-08: `src/utils/request.ts` legacy form takes a string baseUrl with default projectId `suzhufang`; missing baseUrl throws '真实接口未配置：请设置 VITE_API_BASE_URL（推荐 /api）'; unauthorized is statusCode 401 or envelope code 401 via handleUnauthorized; code !== 200 throws '业务异常（code ...）'; timeout is 20000.

<!-- MEMORY_FIELDS
{
  "category": "technical_pattern",
  "name": "zhi2_real_api_gateway",
  "source_extraction_id": "fa19808e06a74294bd5c4afc044ca4c5",
  "version": 12,
  "source_extraction_ids": [
    "d098c05c76ce4cbd8e3e4b9d4c4a2287",
    "d32d5f3efade48eb9b3c9677db77754c"
  ],
  "memory_type": "entities"
}
-->