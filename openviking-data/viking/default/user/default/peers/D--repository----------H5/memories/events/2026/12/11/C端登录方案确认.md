# Summary
2026-12-11 用户在已审批方案中确认：C端非生产用账号密码+图形验证码登录、仅生产走苏服办 SSO；配置 login.mode=password|sso 环境开关，非生产启用 /user/login，生产=sso 时该接口返回 404/403 防绕过；登录入口匿名可达，验证码/密码错误统一 401 且不暴露用户存在；登录后建/找真实本地用户并由 TokenService.createToken 签发 token 返回 CendLoginVo；补齐 loginByTicket 票据校验清单（票据来源 SSO 回调 ticket、校验接口走配置、验签公钥/密钥走配置不硬编码、用户映射 ticket→userId→建/找本地用户→签 token），生产 sso 模式须落真实用户不留空壳。前端补登录页与未登录/401 跳转守卫（request.js authHeader 已具备 token 注入，仅补跳转）；提交前必须走 UI 强制验证门：agent-browser 实机打开登录页→真实账号密码+验证码登录→打开列表，截图带时间戳落 $env:TEMP→read_image/analyze_image 自检有效非空→同一正文 present 并内嵌 ![验证证据](...png)（正斜杠/尖括号/.png/时间戳//Temp/ 五项自检）→ask_user_question 用户确认通过后才本地 commit，未确认前禁止提交。
# 2026-12-11 (Friday) ChatLog:
**user [peer=D--repository----------H5]**: ...根因是无真实登录态——后端登录接口 `loginByTicket` 为 TODO 空壳、前端无登录页/用户态。按用户已锁定方案：非生产用账号密码+图形验证码登录、仅生产走苏服办 SSO，建真实用户并验证隔离、删 mock、前端补登录页与跳转。方案与提交方式（仅本地 commit）均已确认，不再询问。
18: - E1 `LeaseContractCendController.java:65-71` `currentUserId()` 依赖 `SecurityUtils.isLogin()`；`:79-85` `loginByTicket` 为 TODO 空壳（无票据校验/建用户/签 token）。
20: - E3 `CtAuthController.java:34-44,60-64` 已存在 `/security/ctAuth/loginOrSign`（手机+短信码）、`/justLogin`（账号密码，入参 phone/password，password 已 lowerCase），返回 `CtAuthAccessTokenResponseVo`（含 accessToken）；`CtAuthService/CtUserService` 可复用建/找用户与签 token。
22: - E5 token 约定 `Authorization: [REDACTED] `租赁h5登录态与鉴权`）；前端 `request.js:11-18` `authHeader()` 已从 identity store 取 token 注入，uploadFile 同样注入 →「请求携带 token」已具备。
23: - E6 前端 `identity.js:4-18` 有 token/userId/userName + `setLogin(info)`；`pages.json:9-22` 无 login 路由，首页为 index；`main.js:6-9` 已挂 pinia；`App.vue:4-6` onLaunch 仅打日志、无鉴权跳转。
32: | 3 后端登录 | `LeaseContractCendController.java:79-85` + 新 service | `/user/login`（账号密码+图形验证码 → 复用 CtAuthService/CtUserService 建/找本地用户 → TokenService.createToken，返回 CendLoginVo）。**P0②环境开关**：配置 `login.mode=password\|sso`，非生产=password 启用登录接口，生产=sso 时该接口返回 404/403 防绕过；登录入口匿名可达，验证码/密码错误统一 401 且不暴露用户存在。**P1③票据校验清单**：loginByTicket 明确①票据来源(SSO 回调 ticket)②校验接口(配置项)③验签(公钥/密钥走配置项,不硬编码)④用户映射(ticket→userId→建/找本地用户→签 token)；生产 sso 模式须落真实用户，不留空壳 | 非生产登录成功、错误 401、生产登录接口 404/403、SSO 落真实用户 |
33: | 3b mine 隔离兜底（P0①） | `LeaseContractServiceImpl.java:1884-1938 mine()`、`:1940-1949 mineBaseWrapper`（1942 null 不过滤为根因）、`LeaseContractCendController.java:65-71 currentUserId()` | 从登录态 token 解析 applicantUserId；`currentUserId()` 取真实登录用户 ID；applicantUserId 为 null 时 mine 不得放行全部，改返回空或 401。明确改 mine 文件本身（非仅前端筛选） | 无 applicantUserId 请求 mine 返回空/401；17 行无归属单据不出现 |
34: | 4 真实用户（P0②） | 后端系统用户表+配置 | 复用 CtUserService 在非生产库建真实 C 端测试账号（明确账号/手机号/初始密码），凭据走 privacy_upsert（明文不入库）；记录建号方式供复现 | 该账号经 `/user/login` 登录拿到 token |
36: | 6 前端守卫 | `App.vue:4-6`、`request.js:30-38` | 未登录/401 → 跳 login；登录后携带 token（authHeader 已具备，仅补跳转） | 未登录被拦截 |
46: - 前端 UI（强制验证门）：agent-browser 实机打开登录页 → 真实账号密码+验证码登录 → 打开列表；截图落 `$env:TEMP`（带时间戳）→ read_image/analyze_image 自检有效非空 → 同一正文 `present` + `![验证证据](<C:/Users/Administrator/AppData/Local/Temp/xxx-YYYYMMDD-HHMMSS.png>)` 内嵌（正斜杠/尖括号/.png/时间戳/`/Temp/` 五项自检）→ `ask_user_question` 用户确认通过；确认后才本地 commit。未确认前禁止提交。

<!-- MEMORY_FIELDS
{
  "event_name": "C端登录方案确认",
  "goal": "确认登录实现方案",
  "summary": "2026-12-11 用户在已审批方案中确认：C端非生产用账号密码+图形验证码登录、仅生产走苏服办 SSO；配置 login.mode=password|sso 环境开关，非生产启用 /user/login，生产=sso 时该接口返回 404/403 防绕过；登录入口匿名可达，验证码/密码错误统一 401 且不暴露用户存在；登录后建/找真实本地用户并由 TokenService.createToken 签发 token 返回 CendLoginVo；补齐 loginByTicket 票据校验清单（票据来源 SSO 回调 ticket、校验接口走配置、验签公钥/密钥走配置不硬编码、用户映射 ticket→userId→建/找本地用户→签 token），生产 sso 模式须落真实用户不留空壳。前端补登录页与未登录/401 跳转守卫（request.js authHeader 已具备 token 注入，仅补跳转）；提交前必须走 UI 强制验证门：agent-browser 实机打开登录页→真实账号密码+验证码登录→打开列表，截图带时间戳落 $env:TEMP→read_image/analyze_image 自检有效非空→同一正文 present 并内嵌 ![验证证据](...png)（正斜杠/尖括号/.png/时间戳//Temp/ 五项自检）→ask_user_question 用户确认通过后才本地 commit，未确认前禁止提交。",
  "ranges": "80-96",
  "source_extraction_id": "022c93e390404774b7bf9ea6e49fe3b2",
  "version": 1,
  "memory_type": "events"
}
-->