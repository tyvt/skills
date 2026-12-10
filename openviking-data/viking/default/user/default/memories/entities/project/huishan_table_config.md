# Huishan Phase II G table column config（记录）
The custom table-column configuration feature (自定义表头 / 自定义列表显示) adds a config button to list pages and persists each user's visible columns.

## Infrastructure
- The config dialog is `components/global-table-config/global-table-config.vue`, globally registered in `App.vue` as `<global-table-config />`.
- `mixins/table.js` provides `configButton`, `displayColumns`, `openConfigDialog()`, `tableId`, and `buildDisplayColumns`; `displayColumns` starts as `[]` and is rebuilt from `originalColumns`; `operationButtons` is defined at `mixins/table.js:164`, and its default version was updated on 2026-12-09 to append `this.configButton` for inheriting pages.
- `utils/tableColumnConfig.js` and a Vuex store support column-config persistence.
- `mixins/ListTemplate.js` (15 lines) already renders `<zs-table-column v-for="column in displayColumns">` and the `operationButtons` loop inside `ListOperationButtonContainer`; its dedup guard was retained during the 2026-12-09 codemod work.

## Wiring Status
- Before 2026-12-09, only 4 of about 400 list pages were wired: `views/property/complex/index.vue` and `views/autonomy/regulation/{record,components,change}/index.vue`, each adding `this.configButton`.
- 253 pages use shared `ListTemplate.js` (`template: template`) and already render `displayColumns`; 0 pages render `columns` directly while using `ListTemplate`.
- The earlier inline-template plan covered about 339 pages that rendered `columns` directly and needed both `configButton` and a `columns`->`displayColumns` rendering change; on 2026-12-09 a codemod targeted 168 inline pages, switched 70 column loops to `displayColumns`, added `this.configButton` to 76 pages with their own `operationButtons`, and treated 89 inheriting pages as covered by the `table.js` default.
- Before the 2026-12-09 codemod, 368 pages defined `operationButtons` but not `configButton`; 244 use the `zs-button` `operationButtons` loop.
- After the bulk codemod, three conditional-return pages rendered the toolbar and already used `displayColumns`: `views/benefit/resourcesLeaseContractFiling/index.vue`, `views/msg/notice/components/userNoticeTable.vue`, and `views/property/syncObligee/components/roomTable.vue`; a targeted fix was prepared to add `this.configButton` to their return branches, but no successful rerun result was recorded.

## Scope and History
- Scale: 595 total `index.vue` list pages, 422 use `listMixins`, 18 use the `table.js` mixin, and 372 define `operationButtons`.
- Feature introduced by `7a31c5305` on 2025-12-30 (custom table header, task33248); `e0ec5bb4d` on 2025-12-30 renamed "列配置" to "自定义列表显示"; `8cb6e61c1` on 2026-06-23 restored lost business code.
- Investigated on branch `develop/v2.6.2-huishan` in session `session-fa1f34fc-fa14-46cf-a12f-9973dfde530a`; the infrastructure is committed and the submodule is clean.
- Plan/handoff docs live in `D:\plan\惠山二期G`; the template requires file:line evidence, a step table, risk/rollback, and agent-browser UI verification with user confirmation before submission.

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "huishan_table_config",
  "source_extraction_id": "3a9e2b72da4845c1a410c1c37b41eb04",
  "version": 2,
  "memory_type": "entities"
}
-->