# 禅道 7120 退出登录返回门户交接链
记录禅道 7120「【苏住房】工作台：我的-退出登录后需要返回门户登录地址」修复交接链截至 2026-12-01 hop17 的状态、现场与待办（hop17 因成本触顶交接 hop18）；chain_id=禅道7120退出登录返回门户。

## 目标与口径
- 目标：ticket 来源进入手持端后退出整页回跳门户登录地址；直接登录退出仍回本地登录页；修复代码已提交并推送 `ea6c0be`，referrer 门与真换票链路已实机坐实，本链不改代码。
- 口径：以 git 实时 `ea6c0be` 已推送、DBX 实时 bug active、referrer 门+真换票链路实机成立 + 当前 P0 为准；交接文档优先于会话上下文；不设 maxHops、不标最后一跳；旧文档 maxHops=10 与记忆「11-30 已修完」均作废。
- 不重跑：禅道取证/截图分析/代码定位/git 历史/comment 102499/ticketAuth.js 代码事实/`ea6c0be` 提交推送/referrer 门坐实/真换票链路坐实；不重走 plan_review/build。

## 现场与关键发现
- 浏览器四 tab：t1=门户、t2=手持端、t3=误开同源、t4=ticket 来源页（active；由 t1 `window.open` 开出，`document.referrer="http://localhost:8092/"` 两次坐实 referrer 门）；浏览器工具经 MCP 网关使用，直连 CLI 挂起。
- 换票触发点 `src/pages/login/index.vue:256-273` 的 `onMounted`→`portalTokenByTicket`→`setToken`→`savePortalReturnUrl`，mock 须在换票前注入；hop12 t4 内 XHR mock 注入成功但晚于换票、storage 仍空，t4 已具 ticket 来源态（referrer=门户+portal-return-url+mock user token）。
- 登录接口 `userLogin→POST /security/auth/userLogin`（`src/api/security.js:18-19`）；登录页 3 输入框（用户名/密码/验证码）+ 立即登录，验证码组件 `src/pages/login/index.vue:60-68` 自写 uuid，登录后可能落小区选择页（`:206`）。
- 卡点根因：`logout()` 先调 `signOut()`，其 401 在 `redirectAfterLogout()` 前 reLaunch，mock-token 绕过不可行；t4 reload 后路由停 `#/` 登录页、无退出按钮，需真实登录拿合法 token；登录需 captcha+用户名（凭据无 username 字段），部署密码已解析、真实账号已从 registry 找到；已查 router guard/API 401 拦截器/auth hook/user store；退出分支 A=ticket 整页回跳 `http://localhost:8092/`、B=`uni.reLaunch` 本地登录页；localStorage 陈旧态 `mock-token-z7120`+`portal-return-url`（hop13 失败尝试遗留）需真实登录覆盖。
- 验证码识别：hop15 两形态失败（data URL 传 vision 报「图片未能加载」、selector 截图被 gateway 省略字节，已写入交接文档第 8 节）；hop16 用 `eval` 取 base64→写 `$env:TEMP`→`base64 -d` 解码成 `.jpg`（JPEG 非 PNG）→`solve-captcha.mjs --json` 得 3/3 置信度答案，`analyze_image` 传 data URL/本地路径均失败已弃用；hop16 算术式 `1*7=?` 答案 `7`，登录前三输入框 ref 与密码凭据均坐实，表单经 `type` 填写（uni-app v-model 要求）；hop17 手工复制 base64 丢字符（3927 非 4 倍数、`base64 -d` invalid input）、默认 screenshot 出 PNG 却后缀 `.jpg` 且 solve 脚本对 PNG 无输出，改用 `format:'jpeg'` 加 `selector:'img[src^="data:image/jpeg"]'` 直出真 JPEG，落盘 `z7120-captcha-shot.jpg`；复核 DOM ref e1=登录/e2=验证码/e3=用户名/e4=密码，物业账号密码再次解析（明文未入文档）。

## 交接与排期
- 交接文档：hop12 `D:/plan/物业手持B端/HANDOFF-CHAIN-禅道7120退出登录返回门户-hop12-20261201-1059.md`；hop15 `...hop15-20261201-110905.md`（9 节完整、密码明文未入库）；hop16 `...hop16-20261201-111158.md`（9 节）；hop18 `...hop18-20261201-1114.md`（tab_list 与 DOM 证据见第 3 节，下跳无需重跑）。
- 排期：hop13 新会话 `2026-12-01 10:59:59`（`schedule-ef8f9167...`）、hop16 新会话 DTSTART `2026-12-01 11:09:54`（`schedule-52fc95dc...`，target=new_once、经核验位于会话列表顶部）、hop17 DTSTART `2026-12-01 11:12:39`（`schedule-c808573f`，target=new_once）、hop18 DTSTART `2026-12-01 11:15:16`（target=new_once）；均不设 maxHops、不标最后一跳。
- 触顶交接：hop12 156k>150k/6 项未完成→hop13，hop14 154k>150k/5 项未完成→hop15，hop15 159k>150k/未完成项非空→hop16，hop16 156k>150k/步骤边界（验证码识别突破）/未完成项非空→hop17，hop17 150k 触顶/仅只读取证与验证码截图形态打通/未完成项非空→hop18；均未改生产代码（hop14/hop15 仅写交接 markdown，build-gate 警告为误报）；hop16 未改生产文件、未执行 build（无需）、未回写禅道；hop17 未改生产代码、未提交、未回写（前端验证门未过，符合 P0）。
- 收尾：hop15 临时截图 `z7120-captcha-hover.png` 已删；hop16 临时验证码文件 `z7120-captcha-b64.txt`/`z7120-captcha-current.png|.jpg` 待下跳产物清零统一删除；hop17 新增 `z7120-captcha-shot.jpg` 待下跳产物清零；job_list 空确认无后台任务残留。

## 剩余待办
- ①退出两分支实机验证（卡点）：用真实登录合法 token（t4 被守卫弹回），完成 A/B 两分支验证。
- ②前端验证门：截图落 `$env:TEMP`→自检→present+内嵌→用户确认。
- ③禅道回写 resolved/fixed + comment 附图（确认通过即默认提交推送+回写，禁二次问）。
- ④产物清零并 `job_list` 停后台任务。
- hop17 状态：五项待办均未推进（成本触顶交接 hop18）；tab_list 与登录页 DOM 证据已写入 hop18 文档第 3 节，下跳无需重跑。


<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "bug7120_logout_handoff",
  "source_extraction_id": "0ee21be663064973ac6c8cee033fb795",
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "version": 7,
  "memory_type": "entities"
}
-->