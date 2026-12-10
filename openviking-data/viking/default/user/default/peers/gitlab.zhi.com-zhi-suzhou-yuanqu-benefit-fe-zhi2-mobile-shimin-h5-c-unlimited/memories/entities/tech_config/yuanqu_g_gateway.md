
# 圆曲 G 侧网关
用于 G 侧 API 访问的圆曲福利 G 侧开发网关域名。

## 访问
- 域名：unlimited.g.h5.admin.web.v2.benefit.yuanqu.suzhou.dev.zhi.com.
- 2026-12-08 可访问，但返回 HTTP 401，需要登录。
- 不带 "benefit" 的变体 unlimited.g.h5.admin.web.v2.yuanqu.suzhou.dev.zhi.com 返回 HTTP 404。

## 已检查的登录端点
- /api/v2.0/system/auth/login 返回 HTTP 401 "token cannot be empty"。
- /api/v2.0/system/login 返回 HTTP 401 "token cannot be empty"。
- /api/v2.0/login 和 /api/login 返回 HTTP 404。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "category": "tech_config",
  "name": "yuanqu_g_gateway",
  "source_extraction_id": "2cf39149aaa74997bd6117694e12c9f4",
  "version": 1,
  "memory_type": "entities"
}
-->