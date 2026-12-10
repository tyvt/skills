# 摘要
# Yuanqu G-Side Gateway
The Yuanqu benefit G-side development gateway is used for G-side API access.

## Access
- Domain: `unlimited.g.h5.admin.web.v2.benefit.yuanqu.suzhou.dev.zhi.com`.
- On 2026-12-08 it was reachable but returned HTTP 401, requiring login.
- A variant without "benefit", `unlimited.g.h5.admin.web.v2.yuanqu.suzhou.dev.zhi.com`, returned HTTP 404.

## Login Endpoints Checked
- `/api/v2.0/system/auth/login` returned HTTP 401 "token cannot be empty".
- `/api/v2.0/system/login` returned HTTP 401 "token cannot be empty".
- `/api/v2.0/login` and `/api/login` returned HTTP 404.


（正文技术细节保留英文。）

<!-- MEMORY_FIELDS
{
  "category": "dev_gateway",
  "name": "yuanqu_gateway",
  "source_extraction_id": "fc2a4516bbdd4beebb4baefe9428e670",
  "version": 1,
  "memory_type": "entities"
}
-->