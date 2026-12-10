# Project Settlement Management Blank Page（记录）
A blank-page defect on the 项目结算管理 route of zhi2-web-admin (苏住房G / 姑苏维修资金), fixed on 2026-12-07 by removing undefined remote-sort bindings from the table column.

## Defect and Reproduction
- Affected page: 姑苏维修资金 ST → 维修资金 → 项目结算管理, route `#/maintenance/maintainanceProject/maintenanceFinal`; the page body rendered fully blank with only sidebar and tabs visible.
- Original URL: `http://unlimited.g.h5.admin.web.v2.maintain.gusu.suzhou.test.zhi.com/#/maintenance/maintainanceProject/maintenanceFinal`.
- Acceptance criterion: the route must render the search form and list table normally.

## Root Cause and Fix
- Root cause: `zhi2-web-admin/src/views/maintenance/final/index.vue:9` bound `:sort-order="column.remoteSort ? getSortOrder(column.prop) : null"` and `:on-sort="handleRemoteSort"` on `<zs-table-column>`, but `getSortOrder`/`handleRemoteSort` are undefined in `src/mixins/table.js` and `src/mixins/listMixins.js` (no grep hit), throwing during render and blanking the page.
- Precedent: `git show ab55da763` fixed the same cause in `src/views/maintenance/fundAudit/index.vue` by removing undefined remote-sort bindings.
- Fix applied: the line became `<zs-table-column v-for="column in displayColumns" :key="column.prop" v-bind="column"/>`; `git diff --stat` = 1 file changed, 1 insertion(+), 1 deletion(-).
- User chose "确认修复（去掉排序绑定）" via `ask_user_question` and explicitly rejected adding `getSortOrder`/`handleRemoteSort` implementations; only the one-line change is allowed.
- Page config in `final/index.vue`: `businessName: 'maintenanceProject'`, `pageType: PAGE_TYPE.FINAL`, `currentState: CURRENT_STATE.FINAL`; `bottomSummaryItems` depends on `summaryData` from `response.summary` and is not the blank-page cause, so do not change it.

## Build and Environment
- Build passed: under `zhi2-web-admin`, `node ../node_modules/vite/bin/vite.js build` → `✓ built in 47.65s`, `EXIT=0`, log `/tmp/final-build.log`; directory `git status --short` was clean before the change.
- On 2026-12-07, `deploy-env` lookup gave `suzhufang-g` local=8165 and test=8167; local proxy `http://localhost:8167/` maps to the test env, returned `8167:200`, and `dist/index.html` built at 18:11 already contains the fix (no `sortOrder` in dist).

## Verification Status and Constraints
- Pending: live browser verification, user visual confirmation, commit/push (`submodule-commit`), redeploy, and ZenTao write-back (no ZenTao ticket provided); direct `*.zhi.com` access returns `net::ERR_BLOCKED_BY_CLIENT`, so the local nginx proxy must be used.
- The frontend verification gate requires a live screenshot and user confirmation before commit/push and write-back.
- Forbidden: agent-browser direct connection to `unlimited.g.h5.admin.web.v2.maintain.gusu.suzhou.test.zhi.com` (see `bug7192_browser_block`), and repeatedly reading all 372 lines of `final/index.vue`.
- Chain: chain_id=项目结算管理空白页, hop=1/10, maxHops=10; handoff doc `D:/plan/苏住房G/HANDOFF-CHAIN-项目结算管理空白页-hop1-20261207-1811.md`.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "bug",
  "name": "settlement_blank_page",
  "source_extraction_id": "ce388bcb5819496b9b1cfbf196cca51d",
  "version": 1,
  "memory_type": "entities"
}
-->