# Su Housing Flood Prevention H5（记录）
H5 mobile query app for Su housing flood prevention, developed under D:\repository\苏住房防汛C端.

## Authentication
- Auth token is stored under key `flood-token-v1`; `getToken()` in src/utils/request.ts reads it.
- In H5 non-test mode, the token and login user are held in `sessionStorage`; use CDP `--state` files or a real login in one browser instance rather than localStorage injection for built-app validation.
- Login user data is stored under key `flood-login-user-v1` using `authStorageSet`/`authStorageGet`.
- A first-screen request returning 401 triggers `handleUnauthorized`, which clears the token and login user and calls `uni.reLaunch` to `/pages/login/index`.
- The 401 handler skips the user login and company login endpoints (`/v2.0/security/auth/userLogin`, `/v2.0/security/auth/companyLogin`).

## E2E Validation
- The local monthly-report page is http://localhost:8150/#/pages/monthly-report/index, titled 物业管理信息月报.
- `agent-browser storage` subcommands fail with "Storage error: Uncaught" here; write browser storage through CDP with `--state` state files instead.
- Each `agent-browser open` launches a new browser instance, so injected sessionStorage is lost between separate command invocations.
- Keeping login state requires a real UI login in a single browser instance and navigating within that same instance.
- Do not trust `agent-browser` exit code 0 alone: commands can silently no-op with no output and create no files, so always confirm verification artifacts exist.

<!-- MEMORY_FIELDS
{
  "category": "software_project",
  "name": "su_housing_flood",
  "source_extraction_id": "61801c657bc74e3faea0f899487e68b1",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "version": 3,
  "memory_type": "entities"
}
-->