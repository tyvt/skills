# zhi2-mobile-query-h5-c
苏州住房防汛 C 端移动查询 H5，使用 uni-app + Vue3，GitLab 为 `suzhufang-fe/zhi2-mobile-query-h5-c`，活跃分支 `dev`，本地路径 `D:\repository\苏住房防汛C端`。

## 项目与工程
- 2026-11-04 `home/index.vue` 使用 `.scroll-tabs` + `BottomNav`，C 端资讯流含轮播、待办、学习角、新闻列表；2026-11-14 骨架将 banner 映射为 API 的 title/image、空值回退品牌文字，待办映射为首页任务摘要并保留 source/date/category，列表接入 C 端 API。
- 提交 `fix/home-visual-20261114`（`a8f6c97652f4ae242135198bc2e3e335f73b527d`）已推送；底部五项只有「我的」映射为「个人中心」。
- 每个任务一个 git worktree（无 node_modules，junction 到主仓），流程为验证、合并 `dev`、清理；`worktree-snapshot` 提交前隔离，`submodule-commit` 提交并推送；后台构建 exit 0 产出 `dist`。
- 默认 `bun run build demo` 在 `usePortalApi()` 为 false 时用种子数据；远端 `uni build -m test` 用 `.env.test`；项目使用 bun、无 ESLint CLI，Vitest 覆盖 `tests/**/*.test.ts`，远端 mock 请求锁定 `bizState→status` 映射。
- 2026-11-25 构建与单测通过，执行部署面板和双账号验证，修复后的 `dist` 部署到测试站；2026-11-27T07:44:25+08:00 审计 valid，`request.ts`/`home/index.vue` 命中，`request.ts` 175/187 行命中 `flood-token-v1`/`flood-login-user-v1`，源码含 `scroll-tabs` 与 `BottomNav`；2026-11-27T23:18:00+08:00 复核 valid，记忆内 2026-11-27 审计记录与本轮一致。

## 页面与缺陷
- `mine/index.vue`：`.user-card` 蓝色渐变、`.menu-card` 白色、`.mine-body` 骨架，数据由 `portalData.ts fetchMine` 组装；`data/index.vue` 的静态 `ref-assets.ts` 设计 DOM `REF_SEC0~REF_SEC5` 自动生成、禁止手改。
- `data/index.vue` 区域标签/指标原硬编码，现只绑定唯一标题文本（区域、区域面积、企业数量），详情子网格和物业评估因缺少 API 仍是设计稿。
- `project-check/form/index.vue`：ZenTao 6931 评价等级选择器已取消注释并传 level，3 个前端文件未提交，本地草稿切换等级重载问题仍在，`startCheck` 传 level，后端根因/提交/双验收见「ZenTao bug 6931 evaluation level transmission」。
- 2026-11-25 ZenTao 6955 移除 MOCK、区分 B 端展示并接入真实数据；2026-11-25 ZenTao 6968 在角色不含 `wyqy`/`wyqygly` 时显示 G 端救援详情操作栏（立即受理/上报/进度反馈/完成），并发会话 43f282f 修复 `detail.vue` 并实机截图通过，但受理 POST 未持久化、工单仍为 `status=1`。
- 2026-11-27 ZenTao 7034 将列表加载从 `onLoad` 移到 `onShow` 修复救援工单列表刷新，涉及 `src/pages/rescue-workorder/index.vue`，提交 `fca4df7e` 推送 `dev`，已解决并附图片 fileID 24710。
- 2026-11-30 ZenTao 7110 在 `src/App.vue` 的 `onLaunch` 增加 `pendingDeepLink`，token 鉴权成功后跳回进入时 hash 深链，无深链仍回首页，修复手持端工作台常用功能全跳首页；构建通过但实机验证受 agent-browser 故障阻塞，详见禅道 Bug 7110。
- 2026-12-03 ZenTao 6774 汛前检查人数字段文案按身份显示（政府「派出巡查组」、物业「出动人员(人次)」），对齐苏住房G端；根因旧 `isPropertyRole` 只读缓存 `wyqy|wyqygly` 漏判物业，改以 getInfo 的 `terminalType`/`isCompanyAdmin` 判定并保留回退，新建 `src/utils/terminalUser.ts`；构建/实机验证/提交/回写待下一跳，详见禅道 6774 事件。
- 2026-12-04 ZenTao 7258（codeerror）：门户登录后点子系统先闪登录页再进首页；根因 C 端 `pages.json:3` 首屏为登录页、`App.vue:44-52` 票据换 token 异步，换票期间登录页已渲染（手持端 `checkingTicket` 遮罩、G 端 `bootstrapWithTicket` 有门闩，C 端无）。用户确认目标为本仓、改完直接提交推送并部署后自验；计划经一次打回后通过，已新增门闩模块并改 App.vue/登录页（模板门闩+验证码延后），3 文件未构建未提交；成本触顶 P0 硬交接 hop1/10（14:37:35），禅道回写留用户验证后。详见禅道 7258 事件。

## 登录与约束
- 登录：`useFloodStore().login` 调 `/v2.0/security/auth/login`，返回 `nickName/userName/userId/phone/roles`；验证码占位符为「请输入图形验证码」；`request.ts` 设置 token key `flood-token-v1`、用户 key `flood-login-user-v1` 存 roles/roleKeys/deptId，注入两个 key 可模拟登录。
- 登录页品牌名 2026-11-27 由「苏州市服务监管平台」改为「苏小服」，提交 be74c68 推送 origin/dev（详见改名事件）。
- 2026-11-16 需求：汛前/汛中/汛后弹窗选择「物业管理区域」和「预警事项」，列表头显示所选值，弹窗样式按提供的 HTML。
- 坑点：`onShow` 必须从 `@dcloudio/uni-app` 导入（从 `vue` 导入会 TS2305）；浏览器需 hash query 绕过旧懒加载 chunk（`pages-home-index.*.js`）；hash 变化不触发 `onShow`；角色切换需整页重载。
- `store/user.ts`、`utils/index.ts`、`responseDecrypt.ts` 类型错误是预存问题；2026-11-24 救援详情问题涉及 `raw:true` 未解包及日志/区域字段名不一致，修复方案已批准（见「Rescue work order detail」）；本地预览 `localhost:8162` 直接读 `dist`，2026-11-25 指向新构建的 `dist`。

## 接口与部署
- `usePortalApi()` 仅在 API base 非空且有 token 时请求列表；预览构建设置 `VITE_API_BASE_URL=/api` 并拦截响应；部署必须设置 `VITE_API_BASE_URL` 或 `VITE_AUTH_BASE_URL`。
- `request(..., {raw:true})` 返回 `{code,msg,data}` 供调用方解包，默认解包 data；`portal.ts detail()` 会解包。
- `GET /v2.0/system/region/list(parentCode=320500)` 免登录，返回 `JsonResult<List<SysRegionVo>>`，字段 `{regionName,regionCode,level,parentCode}`；2026-11-11 按同样模式增加 `getKeyData/getBenefitData/getRepairData/getSunshineOverview/getRegionList`。
- 2026-11-27 核实：nginx 8095（upstream `192.168.1.31`）实际提供另一套应用（物业首页 + 手机号/短信登录，无品牌名），非本仓 dist；本仓 dist 由 8161/8162 提供，`防汛C端.conf` 监听 8161，site root 指向 `D:/repository/苏住房防汛C端/dist`，重建即更新线上站点。
- 本地后端改动通常不影响实机验证；本地后端 `mvn compile` 需要兄弟 API jar `zhi2-property-api` 与 `common-framework-api` 已装入本地 Maven 仓库。
- 2026-11-27 视觉 E2E 用专用 `playwright.visual.config.ts`（默认配置只匹配 remote/portal-richtext，不含 `visual.spec.ts`），支持 `PLAYWRIGHT_CHROMIUM_EXECUTABLE` 指定本机 Chromium；全套 5 个失败为预存问题（缺协议勾选文案等），与改名无关。

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "zhi2_query_h5",
  "source_extraction_id": "df506fd1edac4aebb18073ba1ceac2a4",
  "version": 61,
  "memory_type": "entities"
}
-->