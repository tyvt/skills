# zhi2-web-admin (Suzhufang)
The Suzhufang frontend project is stored in D:\repository\苏住房G and served locally through nginx from its dist directory.

## Description
- Repository working directory: D:\repository\苏住房G.
- Nginx root: D:/repository/苏住房G/dist.
- Local app URL: http://localhost:8167/.
- Observed login URL: http://localhost:8167/#/login?redirect=%2Findex.

## Serving Rules
- Nginx serves static assets with extensions such as js, css, png, jpg, jpeg, gif, ico, svg, woff, woff2, ttf, eot, map, and json.
- Nginx locations include /api/v2.0/ and /api/v3.0/.
- Nginx proxies /zhi2/, /zhi2-dev/, and /zhi2-test/ to unlimited.g.h5.admin.web.v2.maintain.gusu.suzhou.test.zhi.com.
- Nginx fallback location uses try_files $uri $uri/ /index.html.

## Routing
- Source file zhi2-web-admin/src/store/modules/permission.js defines loadView(view), normalizes the view with normalizeHomeComponent, and matches modules by path.split('views/')[1].split('.')[0].
- When the normalized view matches, loadView imports the module through importWithChunkRetry.
- View modules are loaded from `import.meta.glob('./../../views/**/*')` in permission.js (line 183).
- `importWithChunkRetry` recovers from post-deploy stale-chunk failures: on TypeError/ChunkLoadError messages such as "Failed to fetch dynamically imported module", "Importing a module script failed", "error loading dynamically imported module", or "Loading chunk N failed", it sets sessionStorage key `vite-chunk-reload` to `1` and reloads once to fetch fresh assets; after reload it removes the key and rethrows any repeat error.
- In `listMixins.js`, `handleView(row)` pushes `${this.$route.path}/${row[this.primaryKey]}` with `query.formMode=view` after validating row and primaryKey; `handleAdd` pushes `/add` with `formMode=add`, and `handleUpdate(row)` pushes the id path with `formMode=edit`.
- Built module-main-DCKTC3JY.js maps ../../views/maintenance/fundAudit/index.vue to index-C7f2zCe3.js and ../../views/maintenance/fundAudit/detail.vue to detail-DuTyDRB5.js.
- Built route metadata references maintenance/fundAudit/index and maintenance/fundAudit/detail.
- Backend-provided dynamic menu routes are converted into components by filterAsyncRouter in permission.js: 'Layout' maps to layout/index.vue, 'ParentView' to store/components/ParentView.vue, InnerLink variants to views/InnerLink/index.vue, and all other component strings through loadView.
- The fundAudit page is reached through the dynamic menu route maintenanceProject/fundDeclareManagement/fundAudit, which maps to the maintenance/fundAudit component files rather than a matching filesystem path.
- src/views/maintenance/fundAudit/index.vue defines component name 'FundDeclare', uses listMixins and ListTemplate, sets moduleName 'maintenance' and businessName 'fundDeclare', and accepts a fundType String prop.
- 现场踏勘管理页面通过动态菜单路由 `#/maintenance/maintainanceProject/dispatch` 进入（路径段 maintainanceProject 拼写有误，疑似应为 maintenanceProject），对应组件 `src/views/maintenance/dispatch/index.vue`（组件名 SurveyDispatchList），服务 zhi2-maintenance，基路径 `/v2.0/maintenance/dispatch`，列表 GET /page、详情 GET /{id}。

<!-- MEMORY_FIELDS
{
  "category": "software_project",
  "name": "zhi2_web_admin",
  "source_extraction_id": "389b4d70cd6a4dc7be48e496ed90de65",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "version": 4,
  "memory_type": "entities"
}
-->