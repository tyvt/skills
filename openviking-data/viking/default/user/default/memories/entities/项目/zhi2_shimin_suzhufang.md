# zhi2-mobile-shimin-h5-b-unlimited（实体记录）
该项目是苏州住房手持 B 端跳转域的 uni-app Vue3 H5 子模块，GitLab 路径为 zhi-wuxi-huishan-product-fe/zhi2-mobile-shimin-h5-b-unlimited，分支 main-suzhufang。

## 配置与部署
- `src/env/mp.js:6` 定义 `H5_BASE`，`src/pages/workbench/index.vue:221` 拼接 `${H5_BASE}/#${route}`；存储值末尾不能有斜杠；2026-11-30 当前值为 `http://unlimited.c.h5.query.mobile.v2.suzhufang.shiqu.suzhou.test.zhishusz.com`，当天替换旧的 `...test.zhi.com` 域名。
- 部署面板键为物业手持B端（`wuye-handheld`），仅有 `local:8180` 和 `test:8182`；2026-12-03 `test:8182` 提供最新 dist 并代理测试后端，手持测试构建提交为 `3edd58c`。
- 2026-12-03 用户给出非 SSL-VPN 手持测试域名 `http://unlimited.b.h5.shimin.mobile.v2.suzhufang.shiqu.suzhou.test.zhi.com`，等同 `.zhishusz.com`；`curl` 可用但 agent-browser 显示 `ERR_BLOCKED_BY_CLIENT`，新会话也如此。
- 2026-12-03 手持 SSO 返回参数由 `peekUrlParam('returnUrl')` 接收，接收端无需改动。

## 工作流与提交
- 改动前用 plan/todo 并跑基线 `npm run build` 退出 0；改动后 `npm run build` 也须退出 0，H5 改动额外跑 `npm run build:h5`（bug7240 于 2026-12-03 退出 0）。
- 本 shell 中全局 Git credential helper `manager` 失败，改用 `wincred` 与 `git-credential-wincred.exe`。
- `H5_BASE` 提交 `0bc7609` 已 rebase 到含 5 个远端提交的较新 `origin/main-suzhufang`，并以 `5ad195d..0bc7609` 推送；原有未跟踪 `bun.lock` 未纳入。
- Bug7216 returnUrl 工作台跳转提交 `65539f4` 已推送到 `main-suzhufang`（本地/远端 SHA 相等，快进），改动 `home/index.vue` 与 `workbench/index.vue` 以携带工作台 tab 返回 URL；`home/index.vue:359` 的 3 个 lint 错误原有存在，本次触及 443-460/234-250。
- 2026-12-04 个人中心修复提交并推送为 `c9eb164`：退出登录后停留在我的页并显示登录入口，点击开始重新登录；改动 `src/pages/profile/index.vue`、`src/store/user.js`（+23/-5），lint 退出 0，`main-suzhufang` 本地=远端；用户明确自行处理部署测试，禅道 7120 未回写。

## 相对路径改造
- 2026-12-04 用户要求静态资源、API 访问、跳转/附件 URL 全部相对化以支持子路径部署；plan_review PASS 76/100，用户确认实现，提交 `dbee504` 已推送到 `main-suzhufang`。
- 新增 `src/utils/resolveAssetUrl.js:1`：H5 将去掉前导斜杠的值用 `new URL(rel, location.href)` 按当前页面解析，完整 URL/空值原样通过；MP 分支返回原值以保持小程序绝对域名语义；Vite `base: ''` 本来就是相对。
- API `src/api/index.js:11` 的 H5 baseURL 走该工具；`.env` 基础 `VITE_APP_API_BASE_URL=/api/v2.0` 与 dev `/api` 代理未变；`src/env/mp.js:1` 的 `BASE_URL` 独立硬编码，MP 使用 `${BASE_URL}/api/v2.0` 而非 `.env`，所以改 `.env` 不影响 MP。
- `ZsImage`、`ZsEye`、`CustomTabbar`、`GlobalAuthDialog`、登录/消息/组织/收银/巡检/报修等共 16 个文件的 `/static` 与 `/images` 改用工具，`import @/static` 不变；`announcement/detail.vue:127`、`home/index.vue:450`、`workbench/index.vue:242`、`utils/index.js:346` 的 URL 拼接也用工具，合计 17 个修改文件加 1 个新增文件。
- `manifest.json` 未显式设置 `router.mode`，H5 默认 hash 路由，因此 `new URL(rel, href)` 对深层路径解析安全。

## 验证与后续
- 相对路径验证：改造前后 `build:h5` 都报告 Build complete；grep 零 `/static`、`/images`、`location.pathname` 残留；剩余 3 处 `window.location.origin` 仅用于环境检查/日志，非 URL 拼接；agent-browser 根路径本地资源均 200 且无新 404；接口 502 是本地后端网关未运行（环境原因），favicon 404 原有。
- 4 个无关未跟踪文件（`({src`、`i.src.slice(0`、`_review.json`、`bun.lock`）未纳入 `dbee504`，可清理。
- 2026-12-04 用户报告线上子路径 `https://szf.szzfcjj.cn/shimin/` 仍“不工作”；根因未定位，本地根路径通过而线上失败；按交接文档第 9 节运行 diag 脚本做真实捕获，脚本已就绪。
- agent-browser 必须在同一脚本里串行 open→capture→screenshot→close，否则 capture 为空；因成本上限触顶，按硬 P0 交接继续线上排查（chain_id=物业手持B端相对路径线上排查，hop=1/10）。

<!-- MEMORY_FIELDS
{
  "category": "项目",
  "name": "zhi2_shimin_suzhufang",
  "source_extraction_id": "96653f474cd449708d8e444d243d6dfb",
  "version": 23,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "项目",
  "name": "zhi2_shimin_suzhufang",
  "source_extraction_id": "96653f474cd449708d8e444d243d6dfb",
  "version": 23,
  "memory_type": "entities"
}
-->