# Flood Request Config（记录）


# Flood Request Config
The flood-control C-end request configuration covers authentication, token storage, API base URLs, portal data access, and browser URL-resolution behavior.

## Request And Auth
- `useFloodStore().login` calls `/v2.0/security/auth/login` and returns `nickName/userName/userId/phone/roles`.
- The captcha placeholder is `请输入图形验证码`.
- `request.ts` uses `flood-token-v1` and `flood-login-user-v1` with `roles/roleKeys/deptId`; injecting both keys simulates login.
- At 2026-11-27T07:44:25+08:00, audit hit `request.ts` and lines 175/187 hit `flood-token-v1`/`flood-login-user-v1`.

## Base URL And Payloads
- `src/utils/request.ts` token key is `flood-token-v1`.
- The base URL comes from `VITE_API_BASE_URL` (recommended `/api`) with fallback to `VITE_AUTH_BASE_URL`; deploy must set `VITE_API_BASE_URL` or `VITE_AUTH_BASE_URL`.
- `src/utils/upload.ts` derives API_BASE from `VITE_API_BASE_URL ?? VITE_AUTH_BASE_URL` and PROXY_TARGET from `VITE_API_PROXY_TARGET || DEFAULT_API_PROXY_TARGET`, consistent with `vite.config.ts`.
- `request(..., {raw:true})` returns `{code,msg,data}` and `portal.ts detail()` unwraps `data`.

## Data Access
- `usePortalApi()` requests lists only when the API base is non-empty and a token exists.
- Preview sets `VITE_API_BASE_URL=/api` and intercepts responses.
- `GET /v2.0/system/region/list(parentCode=320500)` without login returns `JsonResult<List<SysRegionVo>>` with `{regionName,regionCode,level,parentCode}`.
- 于 2026-11-11, `getKeyData/getBenefitData/getRepairData/getSunshineOverview/getRegionList` were added in the same pattern.

## Browser Routing
- Browser needs a hash query to bypass stale lazy chunk `pages-home-index.*.js`; hash changes do not trigger `onShow`; role switching requires a full reload; `onShow` must be imported from `@dcloudio/uni-app` or TS2305 occurs.


<!-- MEMORY_FIELDS
{
  "category": "code_configuration",
  "name": "flood_request_config",
  "source_extraction_id": "41529fb69d9f437bbfed0c0a4bef6502",
  "version": 1,
  "memory_type": "entities"
}
-->