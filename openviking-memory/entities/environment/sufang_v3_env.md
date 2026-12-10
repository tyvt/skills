# Suzhou V3 Integration Environment（记录）
Local development gateway, nginx proxy, and authentication setup for Suzhou Real Estate Monitoring V3, with integration verification on 2026-11-02 and API-route localization on 2026-12-09.

## Gateway and proxy
- API sources are chosen by VITE_APP_PROXY_ADDRESS; real interfaces are under /api/v3.0/..., and the gateway uses a fat jar of 68.6 MB.
- Repackaging requires stopping the gateway; historical PIDs were 8136 then 17316, and on 2026-12-09 gateway PID 25652 listened on 0.0.0.0:8080.
- nginx port 8098 proxies the development gateway; keeping /api with an explicit gateway Host returned 401 and authentication then passed.
- On 2026-11-02, location /api/v3.0/ had misrouted to remote dev and caused alternating 200/400 responses; backup nginx.conf.bak-flood-20261102-191756 was made and the route was corrected to the local gateway.
- On 2026-12-09, location /api/v3.0/ in D:/nginx/conf/sites-available/苏州市房地产监测V3 was again found pointing to unlimited.g.h5.admin.web.v3.fangdichan.shiqu.suzhou.dev.zhi.com; it was backed up and changed to proxy_pass http://127.0.0.1:8080/v3.0/ (strip /api, keep /v3.0), nginx -t passed, and reload exited 0.

## Runtime state and constraints
- Earlier on 2026-12-09, local backend PID 8644 listened on 0.0.0.0:9214 and [::]:9214; gateway job bash-e1c65e97b37c4a90 / PID 25652 was a hop23 artifact that was treated as already started and not to be restarted or killed.
- Durante a integração story1546 em 2026-12-09, o handoff reportou backend 8080 HTTP=000 com apenas conexões de saída para IPs remotos e presale 9213 sem listener, então um novo job em segundo plano do gateway 8080 foi iniciado; a nota antiga do gateway não deve ser lida como prova de que a porta 8080 ainda estava saudável.
- The new backend jar with the bug7312 fix is zhi3-prefund-3.0.0-SNAPSHOT.jar; the local backend log is /tmp/zhi3-prefund-run.log and the gateway log is /tmp/gateway7312-run.log.
- Gateway configuration uses bootstrap.yml with Nacos dev.zhi.com:8848, namespace suzhou-shiqu-fangchanzonghe, active dev, and port 8080.
- Earlier environment notes listed local 192.168.1.129:9214 as active with PID 24060 and required old 192.168.1.134:9214 to be disabled/removed; the newer 2026-12-09 process state lists PID 8644 on 9214.


## Authentication and verification results
- Captcha relies on Nacos; security.captcha.enabled is true; POST /v3.0/code needs Accept: text/plain and returns captcha plus uuid; the login flow is captcha then login then JWT with permissions=*:*:*.
- Playwright e2e uses price-filing-helpers.js, and its auth path applies only to localhost:8081.
- On 2026-11-02 regulatorOrg CRUD, orgCode JGJG2026001, mainAccount, regulatoryAccountNew total=19, superviseAgree total=14, duplicate blocking, and soft deletion were verified.

<!-- MEMORY_FIELDS
{
  "category": "environment",
  "name": "sufang_v3_env",
  "source_extraction_ids": [
    "c7a702b5fadd4ae2a1e68b36f63588da",
    "fe24d887fe5342169556eb7cb71eb47a"
  ],
  "source_extraction_id": "81dd282d1f024430b6b2467239501ffd",
  "version": 5,
  "memory_type": "entities"
}
-->