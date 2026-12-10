
# xishan 业主 H5 认证与辅助层
认证与辅助层说明 xishan 业主 H5 项目中的浏览器登录行为、API mock 约束和分页工具。

## 浏览器认证
- 选举列表需要 Lingxi/WeCom SSO 登录，部署面板没有测试账号；浏览器自动登录缺少 OAuth 参数。
- 登录状态通过 `uni.setStorageSync('user', ...)` 持久化。
- agent-browser 的 `network route` 自定义响应体可以 mock API，绕过登录校验组件的渲染；agent-browser 可通过 cmd.exe 截图，但 a11y 快照在 uni-app 页面上会挂起，独立 CLI 运行也可能因残留守护进程而挂起。

## 密码登录
- `src/pages/login/index.vue` 的密码登录调用 `justLogin`（`src/api/security.ts`：POST `/security/ctAuth/justLogin`），传入来自 `@/utils/formatter.js` 的 `encryptPwd(form.password)`。
- 它要求 `data.accessToken`；否则记录 `[Auth] V2登录接口(/security/ctAuth/justLogin)未返回accessToken` 并拒绝 `V2 token missing`。
- 拿到 token 后，它调用 `userStore.setToken`、`await userStore.getUserInfo()` 和 `uni.redirectTo({url: '/pages/index/home'})`；dev 模式从 `VITE_DEV_PHONE`/`VITE_DEV_PASSWORD` 预填手机号/密码。

## 分页辅助
- `src/hooks/useLoadMore.js` 导出 `useLoadMore(listFunction, type='pad')`，包含 list/total/status/pageParams（`pageNum:0`、`pageSize:10`）。
- `getList()` 绑定 pageParams、递增 pageNum、读取 `res.total` 和 `res.rows || res.data`；`pad` 表示追加，否则前插。
- `refresh()` 清空/重置；自动加载在 MP-WEIXIN 上用 `uni.createIntersectionObserver`、在 H5 上用 `IntersectionObserver`，针对 `.load-more`。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited",
  "category": "project_infrastructure",
  "name": "auth_helpers",
  "source_extraction_id": "fc9e45ccda38450abdf9467aa5d12bec",
  "version": 1,
  "memory_type": "entities"
}
-->