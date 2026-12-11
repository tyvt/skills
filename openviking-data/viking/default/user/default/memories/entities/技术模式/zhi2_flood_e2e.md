# 苏住房防汛C端真实后端E2E（zhi2_flood_e2e）
记录联调 E2E 的运行配置、登录注入、定位约定及验证结果。

## 运行配置与审计
- `playwright.config.ts`：`baseURL=http://127.0.0.1:8095`（nginx 站点、hash 路由），`testDir=tests/e2e`，`testMatch` 为 `['**/remote.spec.ts', '**/portal-richtext.spec.ts']`，单 worker，不启 webServer（站点已由 nginx 提供）。
- 无头 Chromium；路径读 env `PLAYWRIGHT_CHROMIUM_EXECUTABLE`，本机 Edge 为 `C:\Program Files (x86)\Microsoft\Edge\Application\msedge.exe`，设置后用 `executablePath`。
- 写作用域仅 `tests/e2e/remote.spec.ts`（新增）与 `playwright.config.ts`（修改）；不改 `flows.spec.ts` 及其它源码。
- 另有 `playwright.ref8443.config.ts`（`testMatch='**/ref8443-*.spec.ts'`，timeout 120s/expect 30s）与 2026-12-11 新建的 `playwright.monthly.config.ts`（月报专项配置）。
- 2026-11-26T15:44:07+08:00 审计有效：`flood-token-v1` 命中 `src/utils/request.ts:175` 等 9 处，`submitInspectionRemote` 命中 `stores/flood.ts:323`，remote.spec 在 `playwright.config.ts:6/13`，配置与缺陷修复实证充分。

## 联调环境与登录
- nginx 8095 同源反代：`/api-flood/`→`http://127.0.0.1:9610/`，`/api-auth/`→`http://127.0.0.1:9211/`。
- API 登录 `POST /api-auth/v2.0/security/auth/login`，body `{username,password}`（AES-256 后 base64），头 `zhi-project-id: suzhufang`，返回 `{code:200,data:{accessToken}}`。
- E2E 用已知密文登录后取 token（凭据见隐私 `deploy_env.fangxun-c.dev.admin`，不在测试内实现 AES）；`addInitScript` 注入 localStorage `flood-token-v1`，首屏带 Authorization。
- 应用登录：`flood.ts` 的 `login` 用 `aesEncrypt(password)`，payload 含 username/password 及可选 code/uuid；账户登录走 `/v2.0/security/auth/userLogin`，机构统一社会信用代码登录走 `/v2.0/security/auth/companyLogin`；校验 code=200，从 `data.accessToken` 或 `data.token` 取 token 并 `setToken`。

## 定位约定
- uni-app placeholder 在 `uni-input` wrapper 而非 `<input>` 属性，`getByPlaceholder` 失效；检查页仅一个文本 input，用 `locator('input').first()` 填“小”。
- 物业区域选项为 `.complex-option`（role=button），选中后断言 `.complex-picked-text`；数值项用 stepper“增加”点到 `.stepper-value = 8`；模板项 label 为 `.sec-item-label`。
- 详情“物业管理区域”为 `.detail-row-label`（无冒号）、值 `.detail-row-value`，按 label 文本断言，勿用带冒号正则。
- 断言全用 role/可见文本/class，不对任何 id 做 Number 处理。

## 验证结果
- task-2 五场景连续两次 3/3 通过（1+2、3、4+5）。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "zhi2_flood_e2e",
  "source_extraction_id": "77f879a1c9c147939c1eeff8c5c19b85",
  "version": 6,
  "memory_type": "entities"
}
-->