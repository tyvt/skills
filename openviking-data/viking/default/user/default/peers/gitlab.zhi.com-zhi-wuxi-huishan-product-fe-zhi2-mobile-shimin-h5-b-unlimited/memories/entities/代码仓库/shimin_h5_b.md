# zhi2-mobile-shimin-h5-b-unlimited（实体记录）
禅道 7120 门户退出回跳与门户回跳 URL 传参修复涉及的手持端 H5 客户端仓库，会话 peer 身份对应本仓。

## 仓库身份
- GitLab 路径 `gitlab.zhi.com/zhi-wuxi-huishan-product-fe/zhi2-mobile-shimin-h5-b-unlimited`，分支 `main-suzhufang`，独立非 git 子模块；与 C 端 `zhi2-mobile-shimin-h5-c-unlimited` 不同；会话 peer 身份即对应本仓，曾用于 hop23 浏览器与交接工作。

## 代码与行为
- 修复前 `login/index.vue:263-269` 仅在 `portalTokenByTicket(urlTicket)` 返回有效 token 时于兑换成功分支（:268）调 `savePortalReturnUrl()`；兑换失败或响应形状不符即无 `portal-return-url`，退出回落到本地登录页。
- 票据来源流程：门户标签页 `window.open` 带 `ticket` 进入手持端，经真实票据兑换写入 `portal-return-url`；`ticketAuth.js:74` 为 `savePortalReturnUrl`、`:114` 为 `redirectAfterLogout`，`peekUrlTicket` 在 `ticketAuth.js:30` 已导出并导入。
- `portal-return-url` 早期由 `document.referrer` 运行时动态取得、未写死；`redirectAfterLogout()` 读取后整页跳转，线上部署自然拿到真实门户域名。票据来源退出整页回跳门户 `http://localhost:8092/`；2026-12-04 起无 portal key 分支也由 `uni.reLaunch` 改为整页重定向，且跳转前清 sessionStorage 的 app/history/owner/vote pinia 键（同源 href 重载不清 sessionStorage，会恢复旧登录态），登录页域名用 `http://unlimited.b.h5.admin.mobile.v2.fangdichan.shiqu.suzhou.dev.zhi.com/` + 路由。
- 2026-12-04「点击登录按钮重做」：`src/pages/profile/index.vue` 4 处（删「未登录」/恢复 v-if、按钮改点击登录、`handleRelogin` 不再置 false、删 `.login-status` 样式）+ `src/utils/ticketAuth.js` 1 处；plan v2（sha `e12b7d19`，88/100、0 P0）已批准并经用户确认实施、提交推送，落地为提交 `c3d022e`（`fix(profile): 退出改点击登录按钮并清除会话登录态`），仅含这两个文件，lint/build 通过，用户自接部署测试。
- 2026-12-04 门户登录页回跳修复：门户 `systems/index` 把 `returnUrl` 设为自身，手持端 `isTrustedPortalUrl` 剥掉 hash/query 后只存门户根地址，旧 token 使用户停在 `systems/index`；修复仅改 `src/utils/ticketAuth.js:160`，门户分支用 `URL` 设置 hash `#/pages/login-design/index` 后整页跳并带 `try/catch`，不影响退出登录、401 与门户 H5。

## 构建与提交
- `vite.config.ts` 加仅构建期插件（`apply:'build'`、`execFileSync`），向 `index.html` 的 `</head>` 前注入 `<meta name="build-time">`、`<meta name="build-commit">` 及注释；不新增依赖、不改源文件、重复构建不叠加。提交 `042d57d` 已推并与 `origin/main-suzhufang` 同步（`build-commit=042d57d`、`build-time=2026-12-03T01:56:08.896Z`）；推送曾被拒（远端新增 bug 7151 提交 `53647f9`），rebase 后重推并重建产物，临时 build 日志已清理。
- 2026-12-04 提交 `1ead471`（`fix(profile): 点击登录直接回跳门户登录页`）推送 `origin/main-suzhufang`，本地/远端 SHA 一致；`npm run build` exit 0（26s）、lint exit 0；按用户明示实机由用户自测、无截图/未回写禅道；建议测试门户 token 有效/失效与回跳地址带/不带 hash；临时产物与后台任务已清理。


<!-- MEMORY_FIELDS
{
  "category": "代码仓库",
  "name": "shimin_h5_b",
  "source_extraction_id": "746663bf7783412cb5262ad81e631ac1",
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "version": 12,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "代码仓库",
  "name": "shimin_h5_b",
  "source_extraction_id": "746663bf7783412cb5262ad81e631ac1",
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "version": 12,
  "memory_type": "entities"
}
-->