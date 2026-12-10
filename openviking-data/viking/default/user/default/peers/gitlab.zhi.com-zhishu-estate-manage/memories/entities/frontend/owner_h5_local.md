# xishan-owner-h5/local（实体记录）


# xishan-owner-h5/local
一个用于调用 estate-manage 后端网关的本地部署面板。

## 描述
- 运行在 8194 端口。
- 后端网关为 `http://unlimited.c.h5.shimin.mobile.v0.wuguan.xishan.wuxi.dev.zhi.com`。

## 路由
- nginx 配置为 `D:/nginx/conf/env-sites/xishan-owner-h5-local.conf`。
- 该 nginx 配置将 `/api/v2.0/` 代理到远程后端网关。
- 远程网关将请求转发到 `172.10.6.1:8080`，该地址并非本机，且 TCP 可达。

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