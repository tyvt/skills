# zhi2_web_admin
Frontend H5 admin submodule of Suzhou Real Estate Monitoring V3, carrying presale and cash-sale plan maintenance pages.

## Description
- Git submodule of parent "Suzhou Real Estate Monitoring V3" (苏州市房地产监测V3) at path `zhi2-web-admin`; Vue-based H5 frontend; main branch `develop/v3.0.0`.
- Built with Vite 8.3.5; output goes to the parent repo `dist`; bug6169 fix commit is `b1bb05685`.
- The submodule directory was once empty with a missing `.git` link, a pre-existing uninitialized/damaged state unrelated to agent worktrees; its gitdir had all commits and could be restored with `git submodule update` on 2026-11-09.
- Related pages: `src/views/presale/cashsale/plan/detail.vue`, `src/views/presale/permit/plan/detail.vue`, and `src/views/commercialHousingSales/presale/exchangeContract/index.vue`.

## Pages and Registration Banner
- Registration top banners are rendered by shared `RegisterPageHeader`, used by `companyRegister.vue`, `InstitutionRegisterPage.vue`, and their two route entries, covering companyRegister, institutionRegister, and leaseInstitutionRegister.
- `/unitRegister` and `/propertyRegister` use a "logo + platform name" text header with no image, outside the banner replacement scope.
- `RegisterPageHeader/index.vue` changed background from `@/assets/images/register-page-banner.svg` to `@/assets/images/register-page-banner.png`, `aspect-ratio` from `1024 / 128` to `3840 / 322`, and `background-position` from `right center` to `center center`; the old SVG remains unreferenced.
- Current `register-page-banner.png` replaced `portal_city_banner.png` (3840×322, Suzhou city skyline + platform title, same SHA256 as source); post-deploy cropping must be checked at 1366-pixel and ultrawide screens; dev server was not started.

## Component Constraints
- In content-scroll, `zs-table` expanded `.el-table` with `max-content` while `.list-card{overflow:hidden}` clipped the right fixed "operation" column; bug-6358 added `.zs-table-container--content-scroll{overflow-x:auto;overflow-y:hidden}` under `index.scss` `--content-scroll` for horizontal scrolling. `v-dialogDrag` once intercepted `el-dialog` close-button click: `ImageViewer` with `:visible.sync` bound to a store computed could not close via X, while `zs-dialog` could because `visible` is a normal data prop; bug 6373 (commit `d71a36607`) returns early for `.el-dialog__headerbtn` in drag.js `onmousedown`, preserving click without repositioning.
- AGENTS.md rule 7 requires `zs-table-column` dictionary/tag columns to pass `dictUrl` (for example `dictUrl: 'BIZ_STATE'`); `displayColumns` recomputes only on column-signature changes, so async `options` from `getDicts` do not backfill and show raw codes; bug 6436 (commit `7ea6073b1`) changed the exchangeContract business state column from `options: this.bizStateOptions` to `dictUrl: 'BIZ_STATE'`.
- AGENTS.md says `public/version.json` is a build artifact that must not be committed; it is tracked, so stash/restore it separately before commit and stage only target files.
- `AppropriateTable.vue` was changed on 2026-12-07 to add a `detailIdKey` prop defaulting to `fundPlanDetailId`, use it for the `zs-table` row key, selection ID mapping, and delete ID lookup instead of hardcoded `planDetailId`, and return early for falsy single IDs or empty ID arrays.
- `AppropriateTable.vue` was also changed to make the delete URL configurable so planChange uses `/prefund/changedetail/delete` instead of the hardcoded `delJhdetail` to `/prefund/planDetail/delete`, avoiding wrong-endpoint soft deletion of a colliding row; `planChange/detail.vue` passes `detailIdKey: 'fundPlanChangeDetailId'` and `deleteUrl: '/prefund/changedetail/delete'`.

## Fix Records
- Detailed bug-fix changes, commits, and Zentao status are stored in corresponding zentao_bug entities such as `zentao_bug_6297`, `zentao_bug_6514`, `zentao_bug_6520`, and `zentao_bug_6909`; on 2026-12-07, `FundPlanChangeDetailController` was checked: `@RequestMapping("/prefund/changedetail")`, `@PostMapping("/delete")`, and `deleteByIds(@RequestBody List<Long> fundPlanChangeDetailIds)` calls `fundPlanChangeDetailService.deleteByIds(...)`.


<!-- MEMORY_FIELDS
{
  "category": "code_repository",
  "name": "zhi2_web_admin",
  "source_extraction_id": "0e5be64a55224bdcab01edafc4f17a7c",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "version": 12,
  "memory_type": "entities"
}
-->