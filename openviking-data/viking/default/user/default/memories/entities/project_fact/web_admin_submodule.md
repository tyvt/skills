# zhi2-web-admin Portal Submodule（记录）
zhi2-web-admin is the Git submodule of the real-estate portal parent repository "门户" containing the Vue2 big-screen frontend on branch `develop/v2.6.2-portal`.

## Deployment and Build
- The nginx target is port 8092 with root `D:/repository/门户/dist`; `npm run build` in the submodule generates that `dist` directly, without changing or reloading nginx.
- The build command is `node scripts/vite-build.mjs build`; the audit at 2026-11-26T16:28:41+08:00 was `valid`, with structure and symbol checks including BrokerPages, BuyerOverviewPanel, DetailModalC, and 成交面积段结构 items.
- nginx sets `immutable, max-age=2592000` for js/css and `no-cache` for `index.html`.

## Task Isolation
- The main worktree may have parallel uncommitted changes in `TradePanel.vue`, `BuyerOverviewPanel.vue`, `vite.config.js`, and `public/version.json`; avoid including them.
- `fix/portal-summary-two-per-row` (2026-11-09, top building-list cards from three-column flex to two-column grid) committed `226061cf9`, merged `14affaef2` into `develop/v2.6.2-portal` (HEAD `77a7e6dee`), removed worktree `zhi2-web-admin-wt-portalsummary`, and synced the parent gitlink.
- `fix/portal-broker-transactions-loading` (2026-11-09, `BrokerPages.vue` skeleton fix) committed `e2d7219dd`, advanced `166c325c8..60808eac1`, removed worktree `zhi2-web-admin-wt-brokertrans`, and did not sync the parent gitlink.
- `fix/portal-house-detail-overview-align` (2026-11-09, six-column summary alignment in `PropertyDetailDialog.vue`) merged `f3556a5b3` into `develop/v2.6.2-portal`, removed worktree `zhi2-web-admin-wt-housedetail-align` without push; `RentalDetailDialog.vue` (`c20b0443c`) was not touched.
- Convention: by default, change and keep modifications in the main worktree; the user may also commit only their own changes.

## Components and Conventions
- The top building-list card is in `src/views/home/publicPortal/pages/PropertyPages.vue`; on 2026-11-09 it changed from three-column flex to two-column grid (project name|company name, address|agent company name), with two columns on narrow screens and one column below 768px.
- The property detail dialog is in `src/views/home/publicPortal/components/PropertyDetailDialog.vue`; on 2026-11-09 the six-column summary (室号(编号)/房屋性质/层高(m)/单元号/所在自然层/套型) labels and values were aligned (branch `fix/portal-house-detail-overview-align`, merge `f3556a5b3`).
- Source project: portal / zhi2-web-admin; information source: 2026-11-09 real-estate dashboard change sessions.

<!-- MEMORY_FIELDS
{
  "category": "project_fact",
  "name": "web_admin_submodule",
  "source_extraction_id": "d44e8ca4517e4d0db2ea04c35122203e",
  "version": 16,
  "memory_type": "entities"
}
-->