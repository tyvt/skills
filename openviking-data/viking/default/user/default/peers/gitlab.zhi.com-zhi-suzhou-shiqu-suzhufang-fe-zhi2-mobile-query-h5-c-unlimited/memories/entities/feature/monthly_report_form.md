# Flood Monthly Report Form（记录）
This card records front-end and back-end behavior for the 苏住房防汛C端 property-management monthly report form.

## Frontend API and Drafts
- Homepage data came from `src/utils/portalData.ts` (~121 lines), loaded by `src/pages/home/index.vue` (~26 lines); `src/pages/project-check/form/index.vue` supported `local=1` drafts written to localStorage by 发起检查 before they could be read.
- Monthly report calls `property/monthlyReport/page|detail|save|submit` and `property/monthlyReportStat/page|detail`.
- `saveDraft` targeted `property/monthlyReport/saveDraft` but was undeclared, so mobile 暂存 used local drafts; `src/pages/monthly-report/form.vue` used draft key `monthly-report-draft-${id}` with 暂存成功/暂存失败 toasts.
- `MONTHLY_REPORT_BUS_CODE='monthlyReport'` matched SYS_MENU 物业管理信息月报表详情 (MENU_ID=2094951571484495903) and G-end `route.meta.busCode`; submit posted `{id,busCode}`.

## Backend Draft Semantics
- On 2026-12-10, `saveDraft` returned `doSave(saveDto, true)`; task #2294 specified that draft mode skips only required completeness checks for leaf missing items and empty required columns.
- In draft mode, document existence and pending-submit state, duplicate report items, "3" not-filled columns being set blank, historical cumulative recalculation, unit attribute precision, and nonnegative checks stayed identical to formal save and used the same value table.
- Required completeness was ultimately checked by the submit endpoint.
- `doSave` loaded the report by id and threw `单据不存在` when absent, then threw `单据已提交，无法编辑` unless `FlowableConstants.BizState.PENDING_SUBMIT`.
- `listTreeByStatId(report.getStatId())` populated a `LinkedHashMap` leafMap and leafPathMap so missing items followed template DFS order and messages stayed stable; leafPathMap mapped leaves to full name paths because leaf names could duplicate.

## Rendering and Styles
- On 2026-12-08, `form.vue` and `monthly-report.scss` were updated to compute ancestor headings from leaf path diffs and render `.mr-group-title` views, and the E2E spec was updated.
- On 2026-12-10, `monthly-report.scss:160-193` had `.mr-grid-row` with flex/stretch/bottom border and no last border; a comment said the grid replaced prior single-row border-top tiling.
- `.mr-grid-cell` used flex/center/padding 10px 12px/font-size 13px/color #0f172a/right border/box-sizing with no last border; `.mr-grid-name` used flex/min-width 0; `.mr-grid-val` was width 72px centered.
- Head/group and their cells used #f1f5f9/bold; sub used #f8fafc/#475569; leaf padding-left was 24px; `.mr-stat-btn` was inline-flex/align center/gap 4px and `.mr-stat-icon` was 16px flex:none replacing the `▧` text with a bar-chart SVG.
- `src/pages/monthly-report/stats.vue:109` rendered group rows as one `view` with background `#f1f5f9`, padding `10px 8px`, font-weight `700`, bottom border `#e2e8f0`, and `@click="toggle(row)"`.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "feature",
  "name": "monthly_report_form",
  "source_extraction_id": "0986387b88864528bc28e564b91679e1",
  "version": 1,
  "memory_type": "entities"
}
-->