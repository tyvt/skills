# 苏住房防汛C端
苏住房防汛C端是苏州住房防汛业务的 H5 前端项目，本地代码路径为 `D:\repository\苏住房防汛C端`，与物业手持B端通过 `from=handheld` 和 returnUrl 互跳。

## 登录与角色分流
- `src/pages/login/index.vue` 为主登录页（参考站 8443 版），含用户登录/机构登录两 tab，均为账号密码登录；验证码登录（身份证后四位）与子系统选择页已迁移至门户 H5 仓库。
- 登录身份 `tab` 默认 `user`；用户登录用 username/userPwd，机构登录用统一社会信用代码 orgCode/orgPwd；验证码入口仅用户登录 tab 提供。
- 图形验证码始终请求后端（同源 /api 反代），点击可刷新；`refreshCaptcha()` 调用 `fetchLoginCaptcha()` 读取 `payload.enabled`。
- `src/pages/home/index.vue:51`：角色分流按 roles[].roleKey 命中 wyqy/wyqygly 判 B 端，roles 为空/未登录默认 G 端。

## 手持端回跳与 returnUrl
- `src/pages/inspection/index.vue:412-419`：关闭填报页时，手持端来源带可信 returnUrl 则整页回跳其工作台，否则保留原返回/兜底逻辑。
- bug7216：手持端入口显式携带指向手持端工作台 tab 的 returnUrl，提交后由 `peekUrlReturnUrl()` 读取并以 `window.location.href = returnUrl` 整页回跳。
- `src/utils/request.ts:148-164`：returnUrl 做可信域名白名单校验以防开放重定向。
- bug7292：只有来源标记 `from=handheld` 与 returnUrl 处于同一个 query 容器（search 或 hash query）时才消费；门户 H5 跳转在 outer search 自带的登录回跳 returnUrl 不得当作提交后回跳地址。

## 相关模块
import `fetchLoginCaptcha`/`getToken`.
- `src/utils/portalData.ts` `portalSignOut()` first calls `api.signOut()` when `usePortalApi()` is true (backend failures are ignored so logout is not blocked), then clears local tokens; `src/pages/mine/index.vue` uses it in the logout flow.
- `src/pages/login/index.vue` gates captcha loading in `onMounted`/`watch` on `checkingPortalTicket` being false and no existing token, so no captcha is requested while portal-ticket login hides the login content.
- `src/utils/request.ts:412` 存在 `win.location.href = objectUrl` 的跳转逻辑。

## Portal Mine, Settings And Navigation
- `src/composables/usePortalNav.ts` centralizes portal routes: `PORTAL_TABS` are 政策法规/新闻公告/流程指南/在线课堂/常见问题/经典案例 with `TAB_CODES` 1/6/2/3/4/5 (news announcements use `articlePage` default type '6'); `PORTAL_ROUTES` provides list/detail/webview/setting/profile/workbench/home/mine/login; `go()` uses `uni.navigateTo` and `reLaunch()` uses `uni.reLaunch`.
- `src/pages/mine/index.vue` loads user/unread/todo via `fetchMine()` and offers 资讯中心 and 任务中心 entries routing to `PORTAL_ROUTES.list('message')` and `list('task')`; the personal-settings entry was removed per 走查 row3; logout confirms, calls `portalSignOut()` and `store.logout()`, then `reLaunch(PORTAL_ROUTES.login)`.
- `src/pages/mine/index.vue` self-heals avatar failures: `retryAvatar()` remounts the `<image>` via `avatarKey` without changing its URL (to preserve OSS signature params), up to `AVATAR_MAX_RETRY = 2` with `AVATAR_RETRY_DELAY = 400` ms before falling back to the gray placeholder; the retry budget resets on `onShow` or avatar URL change.
- `src/pages/portal/setting/index.vue` is the 个人设置 page: it shows 头像/姓名/登录名/手机号/实名认证状态 from `fetchMine().user`; menu entries 个人信息/资讯中心/任务中心/通知公告/修改密码 route to `PORTAL_ROUTES.profile`, `list('message')`, `list('task')`, `list('notice')`; `onChangePassword()` toasts '请在门户端修改密码' because no password-change API is wired.

<!-- MEMORY_FIELDS
{
  "category": "code_repository",
  "name": "suzhufang_flood_h5",
  "source_extraction_id": "07b9bca69a184b2a9b2310cc3db6d911",
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "version": 3,
  "memory_type": "entities"
}
-->