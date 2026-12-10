# Suzhou Housing Flood-Control C-End（记录）
The Suzhou Housing Flood-Control C-end mobile query H5 is a uni-app/Vue3 H5 and miniprogram frontend at `D:\repository\苏住房防汛C端`, with GitLab `suzhufang-fe/zhi2-mobile-query-h5-c`, served by nginx from its dist directory and locally at `http://localhost:8187/#/`.

## Repository And Delivery
- On 2026-12-08 the active branch was `dev`; the main checkout was on `dev`, not detached; changes were made directly in the main checkout; the worktree was clean.
- The dist root is `D:\repository\苏住房防汛C端\dist`; nginx reads it directly; `防汛C端.conf` listens on 8161 with root `D:/repository/苏住房防汛C端/dist`; preview `localhost:8162` reads dist directly and on 2026-11-25 pointed to the new build; rebuilding updates the test site.
- The local test site depends on external 苏服办 login and gateway access; local backend changes usually do not affect real-device validation; `mvn compile` locally requires sibling jars `zhi2-property-api` and `common-framework-api` installed in the local Maven repository.
- On 2026-11-27, nginx 8095 with upstream `192.168.1.31` served another app with property home and phone/SMS login and no brand name, not this repository's dist; this project's dist is served by 8161/8162.
- Delivery facts include `fix/home-visual-20261114` (`a8f6c97652f4ae242135198bc2e3e335f73b527d`) pushed and the login brand changed on 2026-11-27 from `苏州市服务监管平台` to `苏小服` in commit `be74c68` pushed to `origin/dev`.

## Engineering Workflow
- Each task uses a Git worktree without `node_modules`, joined to the main repository by junction; the flow is verify, merge `dev`, and clean; `worktree-snapshot` isolates before commit, `submodule-commit` confirms and pushes, and a background build with exit 0 generated dist.
- `bun run build demo` uses seed data when `usePortalApi()` is false; `uni build -m test` remotely uses `.env.test`; the project uses bun and has no ESLint CLI; Vitest covers `tests/**/*.test.ts`; remote mocks fix the `bizState→status` mapping; syntax validation uses baseline and post-change builds with exit code 0 as the criterion.
- Frontend validation gate requires real-device screenshot evidence first, then user confirmation, then commit/push; temporary artifacts are cleaned after push; browser mocks need a simple pattern without `--allow-origin` because route URLs include the `/api` prefix.
- On 2026-11-25 build and unit tests passed, deploy panel and validation with two accounts were executed, and the corrected dist was deployed to the test site.

## Verification History
- On 2026-11-27T23:18:00+08:00, audit was valid and compatible with the 2026-11-27 record.
- On 2026-11-27 visual E2E used dedicated `playwright.visual.config.ts` because the default config only matched remote/portal-richtext, `PLAYWRIGHT_CHROMIUM_EXECUTABLE` selected local Chromium, five suite failures were pre-existing, and type errors in `store/user.ts`, `utils/index.ts`, and `responseDecrypt.ts` were pre-existing.
- On 2026-12-08, browser reproduction at `localhost:8187` was blocked because external 苏服办 gateway POST `https://ydzt.jszwfw.gov.cn/api-gateway/jpaas-jags-server/interface/gateway.do` (`interface_id szffluzm-yhcq`) failed with Network Error (`苏服办登录失败`, `loadMenu error`), so DB evidence and screenshots were used.

## Entity Pointers
- Detailed request/auth/URL-resolution facts are stored in `flood_request_config`; monthly-report facts are stored in `monthly_report_module`; rescue work-order facts are stored in `rescue_work_orders`; home, mine, and data page facts are stored in `flood_home_pages`.


<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "suzhufang_flood_control",
  "source_extraction_id": "41529fb69d9f437bbfed0c0a4bef6502",
  "version": 9,
  "memory_type": "entities"
}
-->