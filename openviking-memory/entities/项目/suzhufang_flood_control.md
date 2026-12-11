# 苏住房防汛C端移动查询H5（记录）
该项目是苏州住房公积金防汛相关 C 端移动查询 H5/移动端，使用 uni-app/Vue3，同时覆盖 H5 与小程序，工作目录 `D:\repository\苏住房防汛C端`，GitLab 为 `suzhufang-fe/zhi2-mobile-query-h5-c`，由 nginx 从 dist 目录提供，本地入口 `http://localhost:8187/#/`，API 经 `/api` 网关转发到 `/v2.0/...`。

## 身份、构建与依赖
- package.json 定义 `name: suzhufang-flood-mobile`、`version: 0.1.0`、`private: true`、`workspaces: ["tools/testing"]`、`type: module`、`packageManager: bun@1.4.4` 与 `node >=22.12.0`。
- 主要脚本：`install-dependencies`=`node scripts/install-deps.mjs`，`dev:h5`=`uni --host 127.0.0.1`，`dev:mp-weixin`=`uni -p mp-weixin`，`build`/`build:h5`=`uni build --outDir ./dist`，`build:mp-weixin`=`uni build -p mp-weixin --outDir ./dist-mp-weixin`。
- 测试脚本：`test`=`npm --prefix tools/testing run test && uni build -m test --outDir ./dist`，`test:watch`=`bun run --cwd tools/testing watch`，`typecheck`=`vue-tsc --noEmit && vue-tsc --noEmit -p tsconfig.tests.json`，`test:e2e`=`playwright test`，并有 ref8443/pixel/gate/shuzhi 变体使用 `playwright.ref8443.config.ts` 或 `playwright.shuzhi.config.ts`。
- 可见依赖包括 @dcloudio/uni-app/components/h5/mp-weixin 3.0.0-5030320261023001、@dcloudio/uni-ui 1.5.12、charenc 0.0.2、crypt 0.0.2、crypto-js 4.2.0、dayjs 1.11.9、echarts 5.4.1、is-buffer 2.0.5、jsencrypt 3.3.2、lodash.debounce 4.0.8、lodash.throttle 4.1.1、md5 2.3.0、pinia 2.3.1、tslib 2.6.2、vue 3.4.21、vue-router 4、z-paging 2.8.8、zrender 5.4.4。
- 使用 bun，无 ESLint CLI；Vitest 覆盖 `tests/**/*.test.ts`；远程 mock 修正 `bizState→status` 映射；语法校验以改动前后构建 exit code 0 为基准。

## 接口与请求层
- portal.ts 是门户首页/我的页接口层，路径与参数参照 zhi2-mobile-shimin 的 `src/api/*.js`；article/articleV1 映射 `/v2.0/article/richText/page` 与 `/v2.0/article/richText/{id}`，system 映射 `/v2.0/system/banner/page`、`/v2.0/system/msg/pageByRegion`、`/v2.0/system/msg/getByMsgIdNoPermissions/{msgId}`、`/v2.0/system/pageNavigation/page`。
- msg 映射 `/v2.0/msg/msg/page`、`/v2.0/msg/msg/msgNum`、`/v2.0/msg/msgRange/{id}`、`/v2.0/msg/msgRange/updateReadFlag`；property 映射 `/v2.0/property/msg/page`；security 映射 `/v2.0/security/ctAuth/profile`、`/v2.0/security/ctAuth/logout`、`/v2.0/security/ctUserRealName/getAuditByToken`；service-expand 映射 `/v2.0/article/richText/page?type=1..5`；common-flowable 映射 `/v2.0/flowable/task/taskCount` 与 `/v2.0/flowable/task/todoTaskList`。
- `richText/page?type=1..5` 覆盖学习园地 1 政策法规、2 办事指南、5 经典案例，并与 zhi2-web-admin 枚举对齐；getStudyList 因后端类型常量不对齐而停用；articlePage 发送 `type: '6'`、`publishState: 1`、`displayLocation: '3'` 并合并 params；richTextDetail/articleProblemDetail 对 ID 用 `encodeURIComponent`；recordVisit 在 2026-12-09 仍用 query string 调 `POST /v2.0/article/visitLog/record`，因后端使用 `@RequestParam`。
- `/api` 是 nginx 反向代理网关，`/v2.0/...` 保持同源和相同请求头；分页响应在根层返回 `{total,rows,code,msg}`，需 `raw:true` 并手动解包。
- request.ts 定义 `Transport` 与 `Envelope<T> {code,msg,data}`，createRequest 接受旧字符串直传或配置对象注入头并解包；要求 `baseUrl`（建议 `VITE_API_BASE_URL=/api`），设置 `Content-Type: application/json`、`zhi-project-id` 和有 token 时的 `Authorization: Bearer`；默认 GET，支持 `data`/`header`/`timeout: 20000`；401 状态或业务码清理 token/loginUser 并 `uni.reLaunch` 到 `/pages/login/index`（登录端点除外），`handlingUnauthorized` 在导航完成后结束。
- portal.ts 的 updateReadFlag 调 `POST /v2.0/msg/msgRange/updateReadFlag`，data 为 `{msgRangeIds: rangeIds, readFlag: 1}`；request.ts 有 `imageDataUrl` 辅助生成 `data:image/jpeg;base64`，并用 `createRequest(uniTransport, ...)` 导出 request；flood.ts 定义 `InspectionType='pre'|'mid'|'post'`、`FloodItem`、`FloodTemplate`、`FloodRecord`、`RescueLog`、`RescueInfo`、`HistoryQuery`，阶段映射为 pre/mid/post→2/3/4，禅道7252/7253 汛前五类主体透传仅 pre 生效、汛中/汛后固定 property；HistoryQuery 支持 kinds/status/keyword/complexId/eventId/subject；救援工单保存/提交接口为 `POST /v2.0/safety/flood/rescue/save` 与 `/submit`（data `{id: String(saved)}`），fallback 记录含 contactName/contactPhone/urgentLevel/dangerDesc/supportDesc。

## 交付环境与工作流
- 2026-12-08 活跃分支为 `dev`，主检出于 `dev` 且未 detached，改动直接在主检出中进行，工作区干净；local 环境端口 8150、frontend_url `http://localhost:8150/`、backend_gateway `http://unlimited.c.h5-zhishu.shimin.mobile.v2.suzhufang.shiqu.suzhou.dev.zhi.com`；test 环境端口 8152、frontend_url `http://localhost:8152`、backend_gateway `http://unlimited.c.h5-zhishu.shimin.mobile.v2.suzhufang.shiqu.suzhou.test.zhi.com`。
- dist 根目录为 `D:\repository\苏住房防汛C端\dist`，nginx 直接读取；`防汛C端.conf` 监听 8161 且 root 为 `D:/repository/苏住房防汛C端/dist`；preview `localhost:8162` 直接读 dist，2026-11-25 指向新构建，重建会更新测试站点；防汛C端 dev 环境记录不存在，`project='suzhufang-c'` 与 `project='wuye-handheld'` 的 local 环境记录也未找到。
- 本地测试站点依赖外部苏服办登录和网关访问，本地后端改动通常不影响真机验证；本地 `mvn compile` 需要同级 jar `zhi2-property-api` 与 `common-framework-api` 已安装到 Maven 本地库。
- 2026-11-27 nginx 8095 上游 `192.168.1.31` 服务的是另一个带物业首页和手机/短信登录且无品牌名的应用，不是本仓库 dist；本项目 dist 由 8161/8162 提供。
- 每个任务使用不含 `node_modules` 的 Git worktree，并通过 junction 连到主仓库；流程为验证、合并 dev、清理，`worktree-snapshot` 在提交前隔离，`submodule-commit` 确认并推送，后台构建 exit 0 生成 dist；`bun run build demo` 在 `usePortalApi()` 为 false 时用种子数据，`uni build -m test` 远程使用 `.env.test`。

## 验证、缺陷与专题卡
- 前端验证门要求先真机截图证据，再用户确认，最后提交/推送；临时产物在推送后清理；浏览器 mock 需要简单模式且不用 `--allow-origin`，因为路由 URL 含 `/api` 前缀。
- 2026-11-25 构建与单测通过，执行部署看板与两个账号验证，修正后的 dist 部署到测试站点；交付事实包括 `fix/home-visual-20261114`（`a8f6c97652f4ae242135198bc2e3e335f73b527d`）已推送，以及 2026-11-27 登录品牌从 `苏州市服务监管平台` 改为 `苏小服`（commit `be74c68` 推送到 `origin/dev`）。
- 2026-11-27T23:18:00+08:00 审计有效且与 2026-11-27 记录兼容；2026-11-27 视觉 E2E 用专用 `playwright.visual.config.ts`，因为默认配置只匹配 remote/portal-richtext；`PLAYWRIGHT_CHROMIUM_EXECUTABLE` 选择本地 Chromium；五个套件失败为既有问题，`store/user.ts`、`utils/index.ts`、`responseDecrypt.ts` 类型错误也为既有问题。
- 2026-12-08 在 `localhost:8187` 的浏览器复现被外部苏服办网关阻断：`POST https://ydzt.jszwfw.gov.cn/api-gateway/jpaas-jags-server/interface/gateway.do`（`interface_id szffluzm-yhcq`）出现 Network Error（`苏服办登录失败`、`loadMenu error`），因此改用 DB 证据和截图。
- 详细 request/auth/URL 解析事实在 `flood_request_config`，月报事实在 `monthly_report_module`，求援工单事实在 `rescue_work_orders`，首页/我的/数据页事实在 `flood_home_pages`。


<!-- MEMORY_FIELDS
{
  "category": "项目",
  "name": "suzhufang_flood_control",
  "source_extraction_ids": [
    "0ca9a4d168314bbeb2b36a5adf24535e",
    "8637f0cc279543868bc27e0c588db516"
  ],
  "source_extraction_id": "a99e9a3db5ff4d4d8d3c56378ca819aa",
  "version": 11,
  "memory_type": "entities"
}
-->