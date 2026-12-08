# Yuanqu G-Side Gateway
The Yuanqu benefit G-side dev gateway domain used for G-side API access.

## Access
- Domain: unlimited.g.h5.admin.web.v2.benefit.yuanqu.suzhou.dev.zhi.com.
- On 2026-12-08 it was reachable but returned HTTP 401, requiring login.
- A variant without "benefit", unlimited.g.h5.admin.web.v2.yuanqu.suzhou.dev.zhi.com, returned HTTP 404.

## Login Endpoints Checked
- /api/v2.0/system/auth/login returned HTTP 401 "token cannot be empty".
- /api/v2.0/system/login returned HTTP 401 "token cannot be empty".
- /api/v2.0/login and /api/login returned HTTP 404.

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