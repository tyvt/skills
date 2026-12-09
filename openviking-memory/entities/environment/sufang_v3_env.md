# Suzhou V3 Integration Environment
Local development gateway, nginx proxy, and authentication setup for Suzhou Real Estate Monitoring V3, with integration verification on 2026-11-02 and API-route localization on 2026-12-09.

## Gateway and proxy
- API sources are chosen by VITE_APP_PROXY_ADDRESS; real interfaces are under /api/v3.0/..., and the gateway uses a fat jar of 68.6 MB.
- Repackaging requires stopping the gateway; historical PIDs were 8136 then 17316, and on 2026-12-09 gateway PID 25652 listened on 0.0.0.0:8080.
- nginx port 8098 proxies the development gateway; keeping /api with an explicit gateway Host returned 401 and authentication then passed.
- On 2026-11-02, location /api/v3.0/ had misrouted to remote dev and caused alternating 200/400 responses; backup nginx.conf.bak-flood-20261102-191756 was made and the route was corrected to the local gateway.
- On 2026-12-09, location /api/v3.0/ in D:/nginx/conf/sites-available/苏州市房地产监测V3 was again found pointing to unlimited.g.h5.admin.web.v3.fangdichan.shiqu.suzhou.dev.zhi.com; it was backed up and changed to proxy_pass http://127.0.0.1:8080/v3.0/ (strip /api, keep /v3.0), nginx -t passed, and reload exited 0.

## Runtime state and constraints
- Earlier on 2026-12-09, local backend PID 8644 listened on 0.0.0.0:9214 and [::]:9214; gateway job bash-e1c65e97b37c4a90 / PID 25652 was a hop23 artifact that was treated as already started and not to be restarted or killed.
- Later during story1546 integration on 2026-12-09, the handoff reported backend 8080 HTTP=000 and presale 9213 without a listener, so a new gateway 8080 background job was started; the older gateway note should not be read as proof that port 8080 was still healthy.
- The new backend jar with the bug7312 fix is zhi3-prefund-3.0.0-SNAPSHOT.jar; the local backend log is /tmp/zhi3-prefund-run.log and the gateway log is /tmp/gateway7312-run.log.
- Gateway configuration uses bootstrap.yml with Nacos dev.zhi.com:8848, namespace suzhou-shiqu-fangchanzonghe, active dev, and port 8080.
- Earlier environment notes listed local 192.168.1.129:9214 as active with PID 24060 and required old 192.168.1.134:9214 to be disabled/removed; the newer 2026-12-09 process state lists PID 8644 on 9214.
- On 2026-12-09, the route-change login/405 conclusion had still not been recorded; separate story1546 UI screenshots were captured later in the day.

## Story1546 UI verification
- On 2026-12-09, story1546 UI verification used local frontend URL `http://127.0.0.1:8202/?cb=1653#/pages/leaseContract/index` with agent-browser viewport set to 390x844.
- During story1546 UI verification, `VITE_BASE_API` was not injected, so the index page showed a request-failed toast; the assistant classified this and visible Vue literals as data-wiring gaps, not layout defects.
- Story1546 backend integration used JDK21 `D:/sdk/apps/temurin21-jdk/21.0.13-9.0` from `D:/repository/苏州市房地产检测V3后端仓库`, existing fat jars for `common-gateway` and `zhi3-presale`, Nacos 8848 reachable, and target/classes present.
- The story1546 H5 frontend repo is `D:/repository/苏州市区租赁一件事H5`; `src/api/request.js` reads `VITE_BASE_API`, a `.env` file was created there on 2026-12-09, and a background `build:h5` job was started so the base API value would be baked into the bundle.
- For story1546 environment queries, `query_env.py` must receive project `苏州市区租赁一件事H5`; project_key `suzhou-lease-h5` was not found, and the panel had no `login_user` or `secret_ref` to resolve.

## Authentication and verification results
- Captcha relies on Nacos; security.captcha.enabled is true; POST /v3.0/code needs Accept: text/plain and returns captcha plus uuid; the login flow is captcha then login then JWT with permissions=*:*:*.
- Playwright e2e uses price-filing-helpers.js, and its auth path applies only to localhost:8081.
- On 2026-11-02 regulatorOrg CRUD, orgCode JGJG2026001, mainAccount, regulatoryAccountNew total=19, superviseAgree total=14, duplicate blocking, and soft deletion were verified.

<!-- MEMORY_FIELDS
{
  "category": "environment",
  "name": "sufang_v3_env",
  "source_extraction_id": "81dd282d1f024430b6b2467239501ffd",
  "version": 4,
  "memory_type": "entities"
}
-->