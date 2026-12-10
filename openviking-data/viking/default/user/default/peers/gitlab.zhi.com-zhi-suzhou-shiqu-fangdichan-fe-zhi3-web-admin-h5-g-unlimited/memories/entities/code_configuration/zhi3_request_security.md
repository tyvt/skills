# zhi3 request security（实体记录）


# zhi3_request_security
The zhi2-web-admin request and security configuration defines how Suzhou Real Estate Monitoring V3 H5 API calls are normalized, serialized, and selectively encrypted.

## Request Behavior
- `src/utils/request.js` moves URL query parameters and `config.params` into the JSON request body for non-whitelisted business APIs and uses POST for them.
- `HttpRequest` stores `baseURL`, token getter, timeout, content type, and logout callback; axios uses the configured content type and JSON response transforms.
- The request interceptor preserves browser-generated multipart `Content-Type` for `FormData`, then calls `normalizeV3ApiUrl(config, originalMethod)` after capturing the original HTTP method.
- `apiV3Normalize.js` converts V2 REST URLs to V3 POST paths, moves action path parameters into the body, and infers body keys for endpoints such as `dictData`, `genCode`, `getLatestNoticeId`, `getCommunity`, and `getProject`.

## Security And Environment
- `src/config/security.js` says all non-whitelisted APIs use SM2/SM4/HMAC-SM3 encryption; encryption is enabled unless `VITE_CRYPTO_ENABLED='false'`, with `ENCRYPT_PATHS: []` meaning all paths except the whitelist are encrypted and `TIMEOUT_MS: 30000`.
- `SM2_PUBKEY_FP` comes from `VITE_SM2_PUBKEY_FP` and is the first 16 digits of the server SM2 public key SM3 fingerprint; production requires operations to provide it.
- The whitelist includes `/security/public-key`, `/security/ctUser/avatar`, `/file/attachment/`, `/file/file/`, `/file/appendix/`, `/print/template/exportWordToPdfByteArray`, `/print/config/`, `/print/extraParam/`, `/system/user/importUser`, `/building/buildingImport/`, `/building/dataImport/`, `/building/house/exportMaintain`, `/building/house/importMaintain/preview`, `/building/house/importMaintain/confirm`, `/company/operatorImport/`, `/doc.html`, `/v3/api-docs/`, `/webjars/`, and `/actuator/`; whitelisted endpoints keep the gateway's original HTTP method and file-stream format.
- `isSecurityWhitelisted(url)` strips the query string and compares the pathname exactly or by prefix with trailing slashes removed.
- `env/.env` sets `VITE_APP_BASE_API='/api/v3.0'`, `VITE_CRYPTO_ENABLED='false'`, `VITE_APP_PROXY_ADDRESS='http://58.210.252.230:9002'`, `VITE_APP_FILE_PROXY_ADDRESS='http://localhost:8080'`, `VITE_APP_H5_ADDRESS='http://localhost:3333'`, `VITE_APP_Place_URL='http://58.240.192.148:9996/dmsp'`, and `VITE_APP_PROJECT_EXCLUDE_LIST='/src/views/indemnityLogin.vue,/src/views/LoginForm.vue'`; `env/.env.production` sets `VITE_CRYPTO_ENABLED='false'` and `VITE_APP_H5_ADDRESS='https://szf.szzfcjj.cn:8888'`.

## Proxy Facts
- `D:\nginx\conf\nginx.conf` includes `sites-enabled/*.conf`, `D:/nginx/conf/env-sites/*.conf`, `conf.d/*.conf`, and `streams-enabled/*.conf`.
- 于 2026-12-10, the nginx site config `D:\nginx\conf\sites-available\苏州市房地产监测V3` was updated so `/api/v3.0` is forwarded to port 9002 unchanged, without rewriting it to `/v3.0`.
- 于 2026-12-10, nginx syntax check and configuration test succeeded, but `Invoke-RestMethod` still returned 405 Not Allowed after the update.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "code_configuration",
  "name": "zhi3_request_security",
  "source_extraction_id": "41529fb69d9f437bbfed0c0a4bef6502",
  "version": 1,
  "memory_type": "entities"
}
-->