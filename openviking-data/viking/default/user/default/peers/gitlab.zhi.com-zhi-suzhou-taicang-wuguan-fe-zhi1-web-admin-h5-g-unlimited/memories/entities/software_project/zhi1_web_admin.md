# zhi1-web-admin
It is a Vue-based admin frontend repository located under `D:\repository\太仓G\zhi1-web-admin`.
## Layout And Helpers
- `src/layout/index.vue` imports `AppMain`, `Navbar`, `Settings`, `Sidebar`, and `TagsView`, and reads settings for `sideTheme`, `showSettings`, `tagsView`, and `fixedHeader`.
- `src/layout/components/Navbar.vue` maps `sidebar`, `avatar`, `device`, `name`, and `nickName` getters and exposes VITE_APP_BASE_KAOPING, VITE_APP_BASE_WUYE, VITE_APP_BASE_INSPECT, and VITE_APP_PROJECT_NAME.
- `Navbar.vue` logout asks `确定退出系统吗？`, dispatches `LogOut`, then redirects to `VITE_APP_SSO_URL` if set or `/login` otherwise.
- `src/styles/functions.scss` defines `pxToVh($height)` and `pxToVw($width)`, which were found in Navbar.vue, ForgotPassword.vue, and login.vue.
- `src/api/menu.js` calls `/system/menu/getRouters` and `/system/menu/getRoutersByPid`; `src/api/index.js` imports `getToken` and exposes a `getToken` helper.
## Routing And Authentication
- `src/permission/index.js` whitelists `/login`, `register`, `accountQuery`, `/auth-redirect`, `/bind`, `MobileAssessment`, `AssessmentPublish`, `AssessmentPublish/:tableid`, `AssessmentInventory/:tableid`, `AssessmentInventory`, `Inspectors`, `Inspectors/:tableid`, `Estates`, and `Estates/:tableid`.
- Navigating away from the `register` route with `userType` not equal to `01` removes the token.
- With a token, users whose `userType` is `01` are redirected to `/register/add` unless the path starts with `/register/`.
- When roles are empty, the router dispatches `GetInfo`, `ListInfo`, `saveAreaInfo`, and `GenerateRoutes`, then adds the returned routes before continuing.
- Without a token, non-whitelisted routes redirect to `/login?redirect=<fullPath>`, while whitelisted routes commit `SET_SIDEBAR_ROUTERS` with `constantRoutes`.
## Dynamic Route Handling
- `src/store/modules/permission.js` converts backend route strings into component objects using `Layout`, `ParentView`, `InnerLink`, and `loadView`.
- `loadView` resolves views from `import.meta.glob('./../../views/**/*')` by matching the path after `views/`; `filterChildren` flattens children of `ParentView` routes.
## Http And Configuration
- `src/layout/components/TopNav/index.vue` `handleSelect` opens http(s) links in a new window, pushes `/redirect` paths internally, and otherwise syncs sidebar routes via `activeRoutes`.
- `src/api/index.js` configures `HttpRequest` with `baseURL` from `VITE_APP_BASE_API`, `contentType` `application/json;charset=utf-8`, `isOldVersion: false`, and a logout that dispatches `LogOut` then redirects to `VITE_APP_SSO_URL` or `/index`.
- `src/request/index.js` adds `Authorization: Bearer <token>` from `getToken`, and on code 401 shows confirm `登录状态已过期，请重新登录`, logs out, and assigns `/login`.
- `src/settings.js` sets `sideTheme: 'theme-light'` and `topNav: true`; `src/utils/element.js` overrides Element UI defaults such as small tables/buttons and medium inputs/selects.
- `src/main.js` registers global methods (`getDicts`, `getDictss`, `parseTime`, `download`) and configures BaiduMap and driver.js.

<!-- MEMORY_FIELDS
{
  "category": "software_project",
  "name": "zhi1_web_admin",
  "source_extraction_id": "c5a58710ddfe47f1b34010c979b34136",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited",
  "version": 2,
  "memory_type": "entities"
}
-->