# zhi2-web-admin（苏住房）
苏住房前端项目在本地通过 nginx 提供静态服务。

## 描述
- 仓库 `D:\repository\苏住房G`；nginx 根目录 `D:/repository/苏住房G/dist`；本地应用 `http://localhost:8167/`；登录页 `http://localhost:8167/#/login?redirect=%2Findex`。
- 2026-12-10，菜单管理新增权限字符搜索条件；dev 的 localhost:8166 验证 `publicQuery` 正确传入 `queryParams.perms`。

## 服务规则
- nginx 静态扩展名：js、css、png、jpg、jpeg、gif、ico、svg、woff、woff2、ttf、eot、map、json。
- location 含 `/api/v2.0/`、`/api/v3.0/`；`/zhi2/`、`/zhi2-dev/`、`/zhi2-test/` 代理到 `unlimited.g.h5.admin.web.v2.maintain.gusu.suzhou.test.zhi.com`。
- 回退：`try_files $uri $uri/ /index.html`。

## 路由机制
- `zhi2-web-admin/src/store/modules/permission.js` 的 `loadView(view)` 用 `normalizeHomeComponent` 规范化，按 `path.split('views/')[1].split('.')[0]` 匹配模块，经 `importWithChunkRetry` 导入规范化视图。
- `permission.js` 第 183 行用 `import.meta.glob('./../../views/**/*')` 加载视图；TypeError/ChunkLoadError 陈旧 chunk（`Failed to fetch dynamically imported module`、`Importing a module script failed`、`error loading dynamically imported module`、`Loading chunk N failed`）触发 `importWithChunkRetry`：把 sessionStorage 键 `vite-chunk-reload` 设为 `1`，重载一次取新资源，删键，重复错误再抛出。
- `listMixins.js`：`handleView(row)` 校验 row 与 primaryKey 后跳 `${this.$route.path}/${row[this.primaryKey]}` 并带 `query.formMode=view`；`handleAdd` 跳 `/add` 带 `formMode=add`；`handleUpdate` 跳 id 路径带 `formMode=edit`。
- `module-main-DCKTC3JY.js` 将 `../../views/maintenance/fundAudit/index.vue` 映射到 `index-C7f2zCe3.js`、`../../views/maintenance/fundAudit/detail.vue` 映射到 `detail-DuTyDRB5.js`；路由元数据引用 `maintenance/fundAudit/index` 与 `maintenance/fundAudit/detail`。
- `filterAsyncRouter` 将后端菜单路由转换：`Layout`→`layout/index.vue`，`ParentView`→`store/components/ParentView.vue`，InnerLink 变体→`views/InnerLink/index.vue`，其他组件字符串经 `loadView`；fundAudit 用路由 `maintenanceProject/fundDeclareManagement/fundAudit` 映射到 `maintenance/fundAudit` 文件而非同名路径。2026-12-10 搜索详情组件引用命中 `zhi2-web-admin/src/mixins/dialogMixins.js:3`、`zhi2-web-admin/src/mixins/detailMixins.js:6`、`zhi2-web-admin/src/mixins/form.js:3`，均导入 `DetailTemplate` from `@/components/detail-template/detail-template.vue`。

## 菜单与页面
- 菜单管理：`zhi2-web-admin/src/views/system/menu/index.vue`；相关 `zhi2-web-admin/src/views/system/menu/requireIcons.js`、`zhi2-web-admin/src/views/system/menu/IconSelect.vue`。
- 菜单页用 `zs-search-form` 配合 `formItems`、`queryParams`、`handleQuery`、`resetQuery`；`queryParams` 含 `menuName`、`status`、`visible`，`formItems` 定义 `menuName`、`visible`、`status`，标签 `菜单名称`、`显示状态`、`菜单状态`。
- 菜单表展示 `menuName`、`orderNum`、`perms`、`path`、`component`、`visible`（字典 `sys_show_hide`）和 `status`（字典 `sys_normal_disable`）。
- 搜索 `menuName` 在 `zhi2-web-admin/src/views/tool/workflow/index.vue`、`zhi2-web-admin/src/views/tool/workflow/components/ConfigTable.vue` 发现警告 `请先前往菜单管理配置菜单业务编码`。
- `src/views/maintenance/fundAudit/index.vue`：组件 `FundDeclare`，用 `listMixins` 和 `ListTemplate`，`moduleName=maintenance`、`businessName=fundDeclare`、`fundType` 为 String prop；现场勘查管理路由 `#/maintenance/maintainanceProject/dispatch`（`maintainanceProject` 似拼写错误，可能为 `maintenanceProject`），映射 `src/views/maintenance/dispatch/index.vue`（组件 `SurveyDispatchList`），服务 `zhi2-maintenance`，基础 `/v2.0/maintenance/dispatch`，列表 GET `/page`，详情 GET `/{id}`。

<!-- MEMORY_FIELDS
{
  "category": "软件项目",
  "name": "zhi2_web_admin",
  "source_extraction_id": "a7b37391a6e241c6b455cfb9cdecfb6d",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "version": 9,
  "memory_type": "entities"
}
-->