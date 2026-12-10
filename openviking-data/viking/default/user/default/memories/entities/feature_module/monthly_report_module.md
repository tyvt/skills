# Monthly Report Module（记录）
The monthly-report module contains the property monthly-report pages, APIs, submission rules, E2E coverage, and known verification issues.

## Pages And APIs
- Monthly report pages in `pages.json` are `pages/monthly-report/index` (物业管理信息月报), `stats` (统计详情), `detail` (详情), and `form` (填报).
- On 2026-12-10 each page item had only `path` and `style.navigationBarTitleText`, with no route-level `busCode`/`meta`.
- `src/api/monthlyReport.ts` exposes `property/monthlyReport/page`, `detail`, `save`, `saveDraft`, `submit`, and `property/monthlyReportStat/page`, `detail`.

## Save And Submit
- `src/api/monthlyReport.ts` uses `saveType='1'` to trigger history-accumulation recalculation.
- `saveDraft` comes from backend task 2294, skips required-field validation, uses the same value table as formal save, and the detail endpoint backfills draft data from the same source.
- `submit` takes `id` plus `busCode 'monthlyReport'` (`MONTHLY_REPORT_BUS_CODE`, matching the `SYS_MENU` `BUS_CODE` for the property monthly report detail menu with `MENU_ID=2094951571484495903` and Su Housing G `route.meta.busCode`; without it the backend workflow reports "business code cannot be empty" and rejects submission).
- E2E coverage is in `tests/e2e/monthly-report-3098.spec.ts`.

## Verification And UI Issues
- On 2026-12-10 verification required hash routing: direct `/pages/monthly-report/detail?id=...` loaded home, while `http://localhost:8150/#/pages/monthly-report/detail?id=...` reached detail, and a route mock for `POST /api/v2.0/property/monthlyReport/detail` was needed before navigation.
- `agent-browser` `open`/`hash-set` could hang, so page state was checked in a fresh shell and `job_kill` was avoided because it terminates the process tree including the attached browser daemon.
- On 2026-12-10, `src/pages/monthly-report/detail.vue` and `stats.vue` render `node.itemName` directly from backend data with no unit suffix, so these pages show unitless labels; it remained unresolved whether the API returns a `unit` field or a frontend unit mapping is needed.
- Expected monthly-report UI and table-layout facts are stored in the `monthly_report_detail` and `report_items_table` entity cards.

<!-- MEMORY_FIELDS
{
  "category": "feature_module",
  "name": "monthly_report_module",
  "source_extraction_id": "41529fb69d9f437bbfed0c0a4bef6502",
  "version": 1,
  "memory_type": "entities"
}
-->