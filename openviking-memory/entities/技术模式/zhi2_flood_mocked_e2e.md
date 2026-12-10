# Suzhou Flood-Control C-End API-Mocked E2E（记录）
API-mocked Playwright E2E tests for the Suzhou flood-control C-end H5 run without a real backend or login state.

## Test Setup
- `tests/e2e/monthly-report-3098.spec.ts` is the ZenTao 3098 物业管理信息月报移动端 e2e test; it mocks all APIs with `page.route` and needs no real backend or login because App.vue `onLaunch` returns directly when there is no token.
- The site is served by local nginx on port 8150 from the built dist; no dev server is started.
- Coverage includes entry jump, list→detail, fill/save draft, next item, submit success, and failure prompts (required-field validation plus API failure).

## Mocked APIs And Fixtures
- Mocked endpoints are `**/property/monthlyReport/page`, `/detail`, `/save`, and `/submit`, each returning `{code: 200}`.
- LIST_ROW fixture: id `2116560838901526530`, reportName `物业管理信息月报`, reportYear `2026`, reportMonth `2026-11`, regionName `姑苏区`, submitted `0`.
- Detail fixture has section SEC1 `物业基本情况` with leaf K1 `在管项目数` (base 100) and, unless disabled, SEC2 `人员情况` with leaf K2 `从业人员` (base 50); filled month value is `5` and history value is `base + 5`.

## Token Injection Context
- `src/utils/request.ts` persists the token under key `flood-token-v1` through `getToken`/`setToken`/`clearToken` backed by `authStorage`, and sends it as `Authorization: Bearer <token>` with a `zhi-project-id` header.
- URL token parameters are supported: `peekUrlToken` reads `?token=xxx` or `#/...?token=xxx` after trim, tolerates failed `decodeURIComponent`, takes the first repeated token, and returns null when missing or empty; `stripUrlToken` removes it.
- The e2e scan listed `remote.spec.ts` and `visual.spec.ts` plus `bug6956-dual-session.spec.ts`, `ios-input-zoom.spec.ts`, `monthly-report-3098.spec.ts`, `portal-richtext.spec.ts`, and `shuzhi-permission.spec.ts`.

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "zhi2_flood_mocked_e2e",
  "source_extraction_id": "4a06f96375084979b9fd7a6566e04795",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "zhi2_flood_mocked_e2e",
  "source_extraction_id": "4a06f96375084979b9fd7a6566e04795",
  "version": 1,
  "memory_type": "entities"
}
-->