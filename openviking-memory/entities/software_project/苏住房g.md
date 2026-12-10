# 记录 Suzhou Housing G-end（记录）


# Suzhou Housing G-end
The project is the Suzhou Housing G-end management H5 front end built around the zhi2-web-admin submodule.

## 范围 and Structure
- The local workspace is `D:/repository/苏住房G`, the submodule is `D:/repository/苏住房G/zhi2-web-admin`, and the project shares the submodule with the portal project while keeping branches and deployment independent.
- It covers real estate contracts, enterprise registration, monthly reports, evaluation, asset/fund panoramic supervision, and accumulated debugging/refactoring/bugfix workflows; it has six company pages under `src/views/company/`.
- Routes are registered dynamically from backend menus and file paths act as route paths such as `company/companyManagement/property`; list/detail code builds REST paths through `src/mixins/table.js` as `/${moduleName}/${businessName}/${apiSuffix}`, with no separate `src/api/company/*.js` definitions.
- Business state options come from global store `main.js` as `bizStateOptions`, list `bizState` columns use tag rendering, the historical main/submodule branch was `develop/v2.6.2-suzhufang`, and as of 2026-12-07 the checked-out branch was `develop/v2.6.2-suzhufang-maintain`.
- Worktrees under `苏住房G/worktrees/` include bug5897 (`develop/v2.6.2-suzhufang-li`, HEAD `7675b3197` as of 2026-11-10) and task2192 (`evaluation`, HEAD `4e2cf39b3`), both unmerged but pushed to origin as of 2026-11-04; on 2026-11-09 `contractDialog.vue` was refactored to wrap public `zs-select-dialog` (`SelectDialog`), preserving parent `detail.vue` `@set` and `:visible.sync` through `$attrs`/`$listeners`, dropping hand-rolled table/pagination/search, on submodule branch `fix/contract-version-dialog-public-component`.

## Git Workflow and Changes
- Parent feature branches use a same-name parent branch to fix gitlink; `.gitmodules` is set to the branch then committed and pushed; as of 2026-11-04 parent branch `li` commit `44274f8` was pushed and `evaluation` commit `3940898` was rejected.
- On 2026-11-04 ZenTao 2295 changed `detail.vue` directly on `develop/v2.6.2-suzhufang`, submodule commit `8992db265`, parent commit `8fb06ce` updated gitlink.
- On 2026-11-05 merging `develop/v2.6.2` into `develop/v2.6.2-suzhufang` produced submodule commit `cc496589e` without conflict, parent pointer `0fb43ab`, clean workspace and local one commit ahead of remote.
- On 2026-11-05 the return-detail button fix was cherry-picked to `develop/v2.6.2` as submodule `1b3c7f6c5`; original branch commit was `1df2da437`; both branches were one commit ahead and unpushed in session `765750a0`.
- The B-end login flow was refactored around terminal user roles; the complete source evidence was recorded as extracted source `cursor`, project `苏住房G`, with source session `765750a0-13d8-4789-8d78-9bb82bdf1e1f`.

## Component Logic and Fixes
- `bulkImportDialog.vue` requires `feeMode`; `request.js` 401 handling uses `isLoggingOut` to suppress expiry dialog on active logout; `resolveServerAssetUrl.js` resolves assets from the current page for subpath deployment; monthly report submitted column uses `dictUrl: 'monthly_report_submitted'`; `src/api/flood/index.js:251 getRescue(rescueId)` calls `GET /safety/flood/rescue/{rescueId}` and list/detail use numeric `rescueId` end to end while `rescueNo` is display-only.
- In `RangeTable.vue` (`RefundRangeTable`), operation container and select column require `bizState == '0'`; the Refund Interest Calculation button is disabled when `!selection.length` and clicks set `showInterestDialog = true`; `showInterestDialog` starts false; `RefundInterestDialog` binds `:visible.sync="showInterestDialog"` and `:refundApplyId="getId()"`, with row requests also using `this.getId()` at lines 177 and 201.
- In `detail.vue`, `Headline` requires `form.bizState == 2`; `RangeTable` requires `formMode != 'add'`; `DetailTable` requires `formMode != 'add'`, `form.bizState == 2`, and `form.noticeNumber`; submit requires view mode and `bizState == 0`, approval requires `bizState == 1`, and the record button requires `bizState == '2'` with `noticeState == '0'`.
- `subTableMixins.js` defines `bizState` as String/Number default undefined, refreshes only for defined changed values present in `bizStateOptions`, `handleAdd()` resets `detailId`, sets `dialogMode='add'` and `showDialog=true`, `canAdd` allows `bizState=='0'` or falsy, `disableButton` blocks non-`0` states, and `refresh()` calls `getList()` and emits `refresh`; `getId()` prefers `router.currentRoute.path`, otherwise `window.location.hash` or `window.location.pathname` with leading `#` removed, splits on `?` and `/`, returns null for no segments, and checks whether the last segment is `add`.
- `zs-dialog.vue` renders an `el-dialog` with class `zs-dialog`, `v-dialogDrag`, `v-bind="attrs"`, `:class="zsSize"`, ref `elDialog`, and merged listeners; title comes from `$attrs.header` or `$attrs.title`; `zsSize` is String default `medium`; visible dialogs call `startAutoHeight()`, which sets `overflow: visible` and `maxHeight: none` on `.dialog-box .form-box`, `.dialog-left`, and `.dialog-right`; CSS uses border-radius 8px, flex display, visible overflow, width 100%, and border-box sizing. Other recorded fixes split B-end enterprise admins from multi-region practitioners via `terminalUser.js` (`isBTerminalPractitioner`/`isGTerminalLike`), temporarily set `passwordReset.js FORCE_RESET_PASSWORD_ENABLED=false` with `store/modules/user.js` sync ignore true during force-change requests then revert, define `saveLoading` in `OperationBtnGroup/index.vue` and manage it in `regionBankAuth/detail.vue`, filter community select by current district in `census/detail.vue handleOpenProjectDialog` instead of `/property/complex/page`, clear map markers and fall back on API failure in `statisticsMap/index.vue` and `map.vue`, render equal placeholder sectors for RepairPanel total 0, make `companyProjectStats handleQuery` call `getDetails()` when empty, and split homepage key/check data navigation by independent `regionCode` defaulting to the whole city.

## Maintenance Fund Migration and Menus
- Maintenance fund frontend work is gap-filling migration rather than full Yuanqu alignment: about 19 subdirectories and corresponding API/components/utils were imported and build passed; same-path diff has about 501 inconsistencies such as accountOpen, accountQuery, and accountCancel; Yuanqu still has at least seven files Suzhufang lacks, including PrintDialog, VoteTip, and RefundInterestDialog; Suzhufang-only accRefund, wxjjBO, and planDecision must not be overwritten.
- On 2026-11-25 the user decided to fully cover the maintenance directory with Yuanqu; execution showed that full coverage of Yuanqu `ruoyi.js` would wipe Suzhufang utilities, so Suzhufang `ruoyi.js` was restored and only maintenance-fund-required exports were merged.
- To make maintenance equal Yuanqu V2 latest, the options are full overwrite of `src/views/maintenance` with impact on Suzhufang customizations, or replacing same-name directories per menu list followed by regression.
- Menus are stored in `COMMON_FRAMEWORK.SYS_MENU` with `SYS_PROJECT_MENU` and `SYS_ROLE_MENU`; DBX connection `苏住房dev` has maintenance fund root menu MENU_ID=10000311, subtree about 134 rows, PATH/COMPONENT containing maintenance about 55 rows, and gbDeposit menu/component query returns 0 rows so newly imported national subsidy/fund screen pages likely lack menu entries.
- The Yuanqu gateway is `unlimited.g.h5.admin.web.v2.benefit.yuanqu.suzhou.dev.zhi.com` for the Yuanqu public benefits project; current DBX connections have no Yuanqu public benefits Dameng, so Yuanqu menus cannot be selected in-session; migration requires adding a Yuanqu dev/test `COMMON_FRAMEWORK` connection or exporting `SYS_MENU`, aligning paths by COMPONENT, MERGE/INSERT in dev/demo with MENU_ID/PARENT_ID/PERMS/BUS_CODE handling, syncing `SYS_PROJECT_MENU` and `SYS_ROLE_MENU`, backing up, and confirming dev/test/uat.

## Deployment, Verification, and Audit Notes
- Build command is `node scripts/vite-build.mjs build`, output is repository-root `D:/repository/苏住房G/dist`; nginx site `苏住房G.conf` listens on localhost:8101 with root `D:/repository/苏住房G/dist`, was reloaded, and is preconfigured so rebuilding dist needs no nginx change or reload; delivery gate requires build and ESLint exit 0.
- Narrow-screen UI verification uses nginx 8101 plus Playwright with mock token, interface mocks, and narrow viewport such as 900px for screenshot assertions; homepage files are `src/views/home/index-v2.vue` and `v2/components`; 2026-11-14 task 2468 Navbar visual work was in `D:/repository/苏住房G/worktrees/task2468-navbar-visual/zhi2-web-admin` and candidate UI was deployed for reference-image comparison.
- On 2026-11-13 `vite.config.js` `svgoOptions` changed from only `removeViewBox` to preset-default with `removeViewBox:false`; 410 SVG icons went from about 1804KB to about 727KB, `npm run build` from about 150 seconds to 107.5 seconds (about 28% saving), and icon symbols with viewBox remained complete.
- Audit notes: 2026-11-27T10:42:53+08:00 marked the entity valid after 23/35 core symbol hits in the Yuanqu public benefits repository for accountcancel, accountopen, accountquery, and accrefund; 2026-11-26T22:46:08+08:00 marked the project valid because commits 8992db265, cc496589e, 1b3c7f6c5, and 1df2da437 plus terminalUser.js/passwordReset.js were found; 2026-11-27T21:57:26+08:00 marked deployment facts valid after vite-build.mjs, the zhi2-web-admin submodule, and dist path were found, while the svgoOptions detail was not directly present in current build config.
- As of 2026-12-07, other branch log entries included 72ca65acd for bug 7283 public-link login dialog, 86b82df2a for zs-table `container-height` dialog-table scrolling, 7c752d5fc for ZenTao 7210 removal of the interest settlement field from account opening details, and e34218dcf for elevator account opening tree-node empty-name fallback; browser reproduction in this session was blocked by `net::ERR_BLOCKED_BY_CLIENT` with no interactive elements, and a background browser job cancellation was requested.

<!-- MEMORY_FIELDS
{
  "category": "software_project",
  "name": "苏住房G",
  "source_extraction_id": "188ebb4c8c2d4a09aac084bf12693b2e",
  "version": 5,
  "memory_type": "entities"
}
-->


<!-- MEMORY_FIELDS
{
  "category": "software_project",
  "name": "苏住房G",
  "source_extraction_id": "188ebb4c8c2d4a09aac084bf12693b2e",
  "version": 5,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "software_project",
  "name": "苏住房G",
  "source_extraction_id": "188ebb4c8c2d4a09aac084bf12693b2e",
  "version": 5,
  "memory_type": "entities"
}
-->