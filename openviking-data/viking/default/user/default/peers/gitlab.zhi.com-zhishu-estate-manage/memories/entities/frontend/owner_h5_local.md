# xishan-owner-h5/local
A local deployment panel used to call the estate-manage backend gateway.

## Description
- It runs on port 8194.
- Its backend gateway is `http://unlimited.c.h5.shimin.mobile.v0.wuguan.xishan.wuxi.dev.zhi.com`.

## Routing
- Its nginx config is `D:/nginx/conf/env-sites/xishan-owner-h5-local.conf`.
- The nginx config proxies `/api/v2.0/` to the remote backend gateway.
- The remote gateway forwards requests to `172.10.6.1:8080`, which is not the local machine and is TCP reachable.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhishu-estate-manage",
  "category": "frontend",
  "name": "owner_h5_local",
  "source_extraction_id": "08c45e02e35d45adb5515a6730edba07",
  "version": 1,
  "memory_type": "entities"
}
-->