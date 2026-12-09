# Suzhufang Flood Control C End
A C-end mobile project for the Su housing flood-control application.

## Project Configuration
- Local repository path: D:\repository\苏住房防汛C端.
- Default `VITE_PROJECT_ID` and `zhi-project-id` header value: `suzhufang`.
- API requests require `VITE_API_BASE_URL`; `/api` is the recommended value.
- Captcha is fetched with `GET /v2.0/code`, normally through the `/api` reverse proxy.
- Login endpoints excluded from unauthorized redirects are `/v2.0/security/auth/userLogin` and `/v2.0/security/auth/companyLogin`.

## Test Proxy
- The local test nginx site listens on port 8153 and serves `D:/repository/苏住房防汛C端/dist`.
- The configured gateway host is `unlimited.c.h5-zhishu.shimin.mobile.v2.suzhufang.shiqu.suzhou.test.zhi.com`.
- `/api/v2.0/` and `/api/v3.0/` are proxied to the gateway with prefixes preserved; `/zhi2/` and `/zhi2-dev/` are also proxied there.
- Direct `/v2.0/code` requests against the gateway host returned SPA HTML, while `/api/v2.0/code` through port 8153 returned captcha JSON.
- `X-Forwarded-For` is cleared because the gateway WAF rejects `XFF=127.0.0.1`.

## Dependencies
- `crypto-js` is present at `D:/repository/苏住房防汛C端/node_modules/crypto-js`.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "category": "software_project",
  "name": "suzhufang_floodcontrol",
  "source_extraction_id": "66e8c6d5e2fb4620b1564071fc964825",
  "version": 1,
  "memory_type": "entities"
}
-->