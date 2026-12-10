# zhi2 flood e2e（实体记录）


# zhi2_flood_e2e
This card records the configuration, login injection, locator conventions, and defects found and fixed during real-backend E2E testing of Suzhufang Flood Control C End.

## Audit And Runtime Configuration
- Audit status is valid; last checked was 2026-11-26T15:44:07+08:00.
- Verdict: `flood-token-v1` appears in `src/utils/request.ts:175` and eight other places, `submitInspectionRemote` appears in `stores/flood.ts:323`, and `remote.spec` is configured in `playwright.config.ts:6/13`; E2E configuration and defect-fix evidence are sufficient.
- `playwright.config.ts`: baseURL=`http://127.0.0.1:8095` (nginx site, hash route), testDir=`tests/e2e`, testMatch only `remote.spec.ts`, single worker, no webServer because nginx already serves the site.
- Headless Chromium reads executable path from env `PLAYWRIGHT_CHROMIUM_EXECUTABLE`; local Edge is `C:\Program Files (x86)\Microsoft\Edge\Application\msedge.exe`; if configured, `executablePath` is used.
- Write scope is limited to newly added `tests/e2e/remote.spec.ts` and modified `playwright.config.ts`; `flows.spec.ts` and other source files are not changed.

## Integration Environment And Login
- nginx 8095 same-origin proxies: `/api-flood/` to `http://127.0.0.1:9610/`, and `/api-auth/` to `http://127.0.0.1:9211/`.
- Login is `POST /api-auth/v2.0/security/auth/login` with body `{username,password}` (AES-256 then base64), header `zhi-project-id: suzhufang`, and response `{code:200,data:{accessToken}}`.
- E2E uses a known ciphertext to log in through the API and obtain a token (account/password/ciphertext in privacy credential `deploy_env.fangxun-c.dev.admin`), avoiding AES implementation inside tests.
- `addInitScript` injects the token into localStorage key `flood-token-v1`, so the first screen already carries Authorization.

## Locator Conventions And Defects
- uni-app placeholders are on the `uni-input` wrapper, not the `<input>` attribute, so `getByPlaceholder` fails; the inspection page has only one text input, so use `locator('input').first()` and fill `小`.
- Property-area options are `.complex-option` (role=button); after selection assert `.complex-picked-text`; numeric items use stepper `增加` until `.stepper-value` is 8; template item labels use `.sec-item-label`.
- Detail label `物业管理区域` is an independent `.detail-row-label` without a colon, with value in `.detail-row-value`; assert by label text, not by a colon regex.
- 于 2026-11-03, 19-digit snowflake IDs (eventId/templateItemId/complexId) lost precision through JS `Number()` (2117093674846941186 became 2117093674846941200), causing a backend `预警不存在` error; `submitInspectionRemote` was changed to `String()` and save/submit/detail then all returned 200.
- history-to-detail missed `kind`, causing help requests to use the wrong API; this was fixed; API validation with string IDs returned save 200, submit 200, and detail with `inspectionNo=XZXJ20261103000005`, `complexName=天地华城小区`, and items filled to 8; task-2 five scenarios passed 3/3 twice (1+2, 3, 4+5).


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "category": "technical_pattern",
  "name": "zhi2_flood_e2e",
  "source_extraction_id": "4684db0fcd77403baa34018314a0de2c",
  "version": 1,
  "memory_type": "entities"
}
-->