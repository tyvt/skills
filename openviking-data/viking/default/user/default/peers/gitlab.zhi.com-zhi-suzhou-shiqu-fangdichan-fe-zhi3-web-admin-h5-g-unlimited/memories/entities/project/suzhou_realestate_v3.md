# Suzhou Real Estate Monitoring V3（记录）
The Suzhou real estate monitoring V3 local stack serves a zhi2-web-admin frontend through local nginx and a gateway-based backend chain.

## Local Paths
- The repository path is D:\repository\苏州市房地产监测V3.
- The frontend dist root in nginx is D:/repository/苏州市房地产监测V3/dist.
- The nginx site file is D:\nginx\conf\sites-available\苏州市房地产监测V3.
- The enabled site file D:\nginx\conf\sites-enabled\苏州市房地产监测V3.conf is a symbolic link to D:\nginx\conf\sites-available\苏州市房地产监测V3.

## Nginx
- The local nginx server listens on port 8098 with server_name localhost.
- The local login URL is http://localhost:8098/#/login.
- On 2026-12-10, the enabled site file's location /api/v3.0/ used proxy_pass http://58.210.252.230:9002/api/v3.0/.
- The same file then declares location ^~ /zhi2/.
- The /zhi2/, /zhi2-dev/, and /zhi2-test/ locations proxy to http://unlimited.g.h5.admin.web.v3.fangdichan.shiqu.suzhou.dev.zhi.com.

## Static Assets
- Static asset requests use try_files $uri =404 and are cached for 7 days with public Cache-Control.
- /index.html is served with no-cache, no-store, must-revalidate and Pragma no-cache.


<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "suzhou_realestate_v3",
  "source_extraction_id": "53504acbd1d3476f97dc81791fce981d",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "version": 2,
  "memory_type": "entities"
}
-->