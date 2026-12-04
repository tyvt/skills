# zhi2-mobile-shimin-h5-b-unlimited
这是苏州住房手持 B 端 H5 跳转域使用的 uni-app Vue3 H5 子模块项目，GitLab 路径为 `zhi-wuxi-huishan-product-fe/zhi2-mobile-shimin-h5-b-unlimited`，分支为 `main-suzhufang`。

## 配置与部署
- `src/env/mp.js:6` 定义 `H5_BASE`，`src/pages/workbench/index.vue:221` 组合 `${H5_BASE}/#${route}`；存储值不得带尾斜杠。
- 2026-11-30 确认当前 `H5_BASE` 为 `http://unlimited.c.h5.query.mobile.v2.suzhufang.shiqu.suzhou.test.zhishusz.com`，无尾斜杠；早先的 `...test.zhi.com` 域名已于 2026-11-30 替换。
- 部署面板项目 key 为「物业手持B端」（英文标识 `wuye-handheld`），环境只有 `local:8180` 与 `test:8182`；2026-12-03 确认 `test:8182` 服务最新构建 dist 并代理测试后端。
- 2026-12-03 用户给出不走 SSL VPN、与 `.zhishusz.com` 等价的手持端 test 验证域名 `http://unlimited.b.h5.shimin.mobile.v2.suzhufang.shiqu.suzhou.test.zhi.com`；该 `.zhi.com` 域名在 agent-browser 中被 `ERR_BLOCKED_BY_CLIENT` 拦截（curl 可通、新 session 同样被拦）。
- 2026-12-03 手持端 test 部署 build-commit 为 `3edd58c`，SSO 跳转回跳参数由 `peekUrlParam('returnUrl')` 接收，接收端无需改动。

## Git 工作流
- 落地改动前需要计划/待办与基线 `npm run build` exit 0，改后 `npm run build` 也须 exit 0；H5 改动另用 `npm run build:h5`（2026-12-03 bug7240 exit 0）。
- 全局 Git credential helper `manager` 在该 shell 无法解析；需显式使用 `wincred` 与 `git-credential-wincred.exe`。
- `H5_BASE` 改动提交 `0bc7609` 被 rebase 到含 5 个远端新提交的较新 `origin/main-suzhufang` 后推送为 `5ad195d..0bc7609`。
- 预存未跟踪 `bun.lock` 未纳入该提交。
- 2026-12-03 bug7216 returnUrl 回跳工作台：提交 `65539f4` 推送至 `main-suzhufang`（本地/远程 SHA 一致、快进），改动 `home/index.vue`、`workbench/index.vue` 携带工作台 tab 回跳地址；`home/index.vue:359` 的 3 个 lint 错误为预存问题（本次改动在 443-460/234-250）。

## 相对路径改造（2026-12-04）
- 用户要求静态资源、接口访问、跳转/附件 URL 三项全改相对路径以支持子路径部署；计划经 plan_review PASS（76/100）后用户确认实施；提交 `dbee504` 推送 `main-suzhufang`。
- 新增 `src/utils/resolveAssetUrl.js:1`：H5 用 `new URL(去前导斜杠, location.href)` 按当前页解析、完整 URL/空值直通，MP 分支原值返回（小程序保持绝对域名语义）；vite `base: ''` 原已相对。
- 接口 `src/api/index.js:11` H5 baseURL 经工具解析，`.env` 基准 `VITE_APP_API_BASE_URL=/api/v2.0` 与 dev `/api` 代理不变；`src/env/mp.js:1` `BASE_URL` 独立硬编码、MP 分支走 `${BASE_URL}/api/v2.0` 不读 `.env`，改 `.env` 不影响小程序。
- 静态资源：`ZsImage`/`ZsEye`/`CustomTabbar`/`GlobalAuthDialog` 及登录/消息/组织/收银台/巡检/报修等共 16 文件硬编码 `/static`、`/images` 改走工具，`import @/static` 引用不动；URL 拼接 `announcement/detail.vue:127`、`home/index.vue:450`、`workbench/index.vue:242`、`utils/index.js:346` 改走工具；共 17 改 + 1 新增。
- 路由：`manifest.json` 未显式配 `router.mode`，H5 默认 hash 路由，`new URL(rel, href)` 深层解析安全。
- 验证：改前/改后 `build:h5` 均 Build complete；grep `/static`/`/images`/`location.pathname` 零残留，剩 3 处 `window.location.origin` 仅环境判断/日志不拼 URL；实机 agent-browser（根路径 local）改造资源全 200、无新增 404，接口 502 为本地后端网关未启动（环境原因）、favicon 404 预存。
- 4 个无关未跟踪文件（`({src`、`i.src.slice(0`、`_review.json`、`bun.lock`）未纳入 `dbee504`，可按需清理。

## 线上子路径部署验证（2026-12-04）
- 线上子路径访问地址为 `https://szf.szzfcjj.cn/shimin/`；2026-12-04 用户反馈该地址仍「不行」，根因未定位。
- 本地根路径验证通过但线上子路径部署失败，需按交接文档第 9 节用 diag 脚本实机抓包诊断；诊断脚本已就绪。
- 已知坑：agent-browser 必须在单脚本内串行 open→抓包→截图→close，否则抓包为空。
- 因会话成本触顶已 P0 硬交接至下一会话继续线上排查（chain_id=物业手持B端相对路径线上排查、hop=1/10）。

## 个人中心未登录入口修复（2026-12-04）
- 提交并推送 `c9eb164`（fix(profile): 退出后停留我的页并显示未登录入口，点击发起重新登录），改动 `src/pages/profile/index.vue`、`src/store/user.js`（+23/-5），lint exit 0，`main-suzhufang` 本地=远端 SHA 一致；用户明示自接部署测试，禅道 7120 未回写。

<!-- MEMORY_FIELDS
{
  "category": "项目",
  "name": "zhi2_shimin_suzhufang",
  "source_extraction_id": "4360d5f992d64b13933c7cc307d03817",
  "version": 20,
  "memory_type": "entities"
}
-->