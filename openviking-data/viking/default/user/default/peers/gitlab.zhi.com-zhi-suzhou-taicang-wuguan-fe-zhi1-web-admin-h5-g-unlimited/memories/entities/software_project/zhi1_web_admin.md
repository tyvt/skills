# zhi1-web-admin
zhi1-web-admin 是基于 Vue 的管理端前端仓库，本地路径 `D:\repository\太仓G\zhi1-web-admin`。

## 布局与辅助
- `src/layout/index.vue` 引入 `AppMain`、`Navbar`、`Settings`、`Sidebar`、`TagsView`，读取 `sideTheme`、`showSettings`、`tagsView`、`fixedHeader` 设置。
- `src/layout/components/Navbar.vue` 映射 `sidebar`、`avatar`、`device`、`name`、`nickName` getters，暴露 `VITE_APP_BASE_KAOPING`、`VITE_APP_BASE_WUYE`、`VITE_APP_BASE_INSPECT`、`VITE_APP_PROJECT_NAME`；登出询问 `确定退出系统吗？`，dispatch `LogOut` 后跳 `VITE_APP_SSO_URL` 或 `/login`。
- `src/styles/functions.scss` 定义 `pxToVh($height)` 与 `pxToVw($width)`，在 `Navbar.vue`、`ForgotPassword.vue`、`login.vue` 中使用。
- `src/api/menu.js` 调 `/system/menu/getRouters` 与 `/system/menu/getRoutersByPid`；`src/api/index.js` 导入并暴露 `getToken` helper。

## 路由与认证
- `src/permission/index.js` 白名单：`/login`、`register`、`accountQuery`、`/auth-redirect`、`/bind`、`MobileAssessment`、`AssessmentPublish`、`AssessmentPublish/:tableid`、`AssessmentInventory/:tableid`、`AssessmentInventory`、`Inspectors`、`Inspectors/:tableid`、`Estates`、`Estates/:tableid`。
- 离开 `register` 且 `userType` 不为 `01` 会移除 token；有 token 且 `userType` 为 `01` 时，除 `/register/` 前缀外均重定向到 `/register/add`。
- `login.vue` 账号登录用 CryptoJS（CBC、Pkcs7）AES 加密密码后 dispatch `Login`、`GetInfo`，按 `userType` 跳转；手机登录调 `mobileLogin(userName/phoneNumber/code)`；`isPasswordExpired(passwordTime)` 用 dayjs 比较密码时间与当前时间。
- roles 为空时路由 dispatch `GetInfo`、`ListInfo`、`saveAreaInfo`、`GenerateRoutes` 并添加返回路由后再继续；无 token 时非白名单跳 `/login?redirect=<fullPath>`，白名单 commit `SET_SIDEBAR_ROUTERS` 为 `constantRoutes`。
- `src/store/modules/permission.js` 用 `Layout`、`ParentView`、`InnerLink`、`loadView` 把后端路由字符串转成组件对象；`loadView` 从 `import.meta.glob('./../../views/**/*')` 按 `views/` 后路径匹配视图，`filterChildren` 展平 `ParentView` 子路由。

## 动态路由与决策详情
- `src/views/estate/decisionCommon/config.js`：`getMaintainDecisionRouteSegment(route)` 取路由名第二段；`findMaintainDetailRoute` 查找组件 `estate/maintainDecision/detail` 或 `estate/ownerDecision/detail`（名称/路径匹配 maintain）的路由；`buildMaintainDetailLocation(tableid, query)` 用 `tableid` 参数构造详情路由 location。
- 维修资金表决详情路由：`/jcgl`→`Jcgl Layout`；`/jcgl/yzjc`→`Yzjc ParentView`；`/jcgl/yzjc/ownerDecision/maintain/:tableid`→`OwnerDecision/maintain/:tableid`→`estate/maintainDecision/detail`。
- 其他决策详情路由：`/jcgl/yzjc/generalDecision/:tableid`→`GeneralDecision/:tableid`→`estate/generalDecision/detail`；`/jcgl/yzjc/optionDecision/:tableid`→`OptionDecision/:tableid`→`estate/optionDecision/detail`。
- 业主决策详情路由：`/jcgl/yzjc/ownerDecision/vote/:tableid`→`OwnerDecision/vote/:tableid`→`estate/ownerDecision/detail`；`/jcgl/yzjc/sortDecison/:tableid`→`SortDecison/:tableid`→`estate/sortDecison/detail`；`/jcgl/yzjc/ownerDecision/supervisory/:tableid`→`OwnerDecision/supervisory/:tableid`→`estate/ownerDecision/detail`。

## 请求与配置
- `src/layout/components/TopNav/index.vue` 的 `handleSelect` 新窗口打开 http(s) 链接、内部 push `/redirect` 路径，其他情况用 `activeRoutes` 同步侧栏路由。
- `src/api/index.js` 配置 `HttpRequest`：`baseURL` 来自 `VITE_APP_BASE_API`，`contentType` 为 `application/json;charset=utf-8`，`isOldVersion: false`，登出 dispatch `LogOut` 后跳 `VITE_APP_SSO_URL` 或 `/index`。
- `src/request/index.js` 用 `getToken` 加 `Authorization: Bearer <token>`；code 401 时弹确认 `登录状态已过期，请重新登录`，登出并赋值 `/login`。`src/utils/auth.js` 的 `TokenKey = 'Admin-Token'`，getToken/setToken/removeToken 基于 `sessionStorage`；`src/store/modules/user.js` 的 Login 调 login 后 `setToken(data.access_token)` 并 commit `SET_TOKEN`，GetInfo 提交 roles/permissions/name/userType。
- `src/api/estate/ownerDecision.js` 提供 list GET（qs 序列化 repeat 数组）、同路径 POST、`/cancel`、`/{decisionId}`、`/estate/onlineDecisionProperty/hasOnlineDecisionPush`、`/calculationChart/{decisionId}`；另有 `advanceStartOwnerDecision`→POST `/estate/ownerDecision/inAdvanceStart`、`advanceEndOwnerDecision`→POST `/estate/ownerDecision/inAdvanceEnd`、`updateOwnerDecision`、POST `/estate/ownerDecision/postpone`（延期）。业主决策规则：未备案决策不允许开始表决，后端返回 `{"msg":"仅已备案决策允许开始表决","code":500}`。
- `src/settings.js` 设置 `sideTheme: 'theme-light'`、`topNav: true`；`src/utils/element.js` 覆盖 Element UI 默认小表格/按钮与中等输入框/选择器；`src/main.js` 注册全局方法 `getDicts`、`getDictss`、`parseTime`、`download`，并配置 BaiduMap 和 driver.js。


<!-- MEMORY_FIELDS
{
  "category": "software_project",
  "name": "zhi1_web_admin",
  "source_extraction_id": "dd967ca90ab84aea885260174e3df535",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited",
  "version": 5,
  "memory_type": "entities"
}
-->