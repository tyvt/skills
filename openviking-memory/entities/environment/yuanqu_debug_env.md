# Yuanqu Local Debug Environment（记录）
Local debug setup and gateway state for 园区V2H5 on 2026-12-08.

## Services and Routes
- Panel project 园区V2H5 env local served the frontend on port 8201 and the property JAR on port 9604; on 2026-12-08 the route and local property service were restored for click-through verification and came back up.
- On 2026-12-08, the announcement list showed 暂无公告 because the local property service (port 9604) was down and the temporary nginx route had been removed, so `/property/msg/page` hit the dev gateway instead of local SYS_MSG pushes.
- The temporary route in `D:/nginx/conf/env-sites/园区V2H5-local.conf:25-30` was `location ^~ /api/v2.0/property/ { rewrite ^/api/(.*)$ /$1 break; proxy_pass http://127.0.0.1:9604; }`, marked TEMP-LOCAL-PROPERTY, had to be removed after testing, and was removed/restored during validation; `nginx -t` and `nginx -s reload` succeeded.
- An in-page raw fetch of `/property/msg/page` returned 401 "令牌不能为空" because it lacked app auth headers (expected); the earlier 405 on `/api/msg` was because nginx did not proxy `/api/msg`; the dev gateway host `unlimited.c.h5.shimin.mobile.v2.benefit.yuanqu.suzhou.dev.zhi.com` resolved to `192.168.1.30`.

## Runtime State
- At 06:50-06:51 ports 8201, 9605 and 9606 were listening and browser sessions `tipcheck-e818a43c00ed`, `tooltips-e818a43c00ed` and `zt-login` were active.
- No local system service existed for the local Java services.

<!-- MEMORY_FIELDS
{
  "category": "environment",
  "name": "yuanqu_debug_env",
  "source_extraction_ids": [
    "607894f853b14917bfb3efb737db2f55",
    "a43dadf8eea14218871cd4a86c4131e6"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->