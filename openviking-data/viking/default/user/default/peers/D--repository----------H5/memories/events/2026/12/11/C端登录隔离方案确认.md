# Summary
2026-12-11，用户确认 Story1546 租赁合同 C 端采用非生产账号密码+图形验证码登录、生产仅苏服办 SSO，建真实用户并验证 mine 隔离、删除 mock、前端补登录页与跳转，且提交仅本地 commit，不再询问。
# 2026-12-11 (Friday) ChatLog:
**user [peer=D--repository----------H5]**: LINES=48
   1: ---
   2: status: approved
   3: human_confirmed: true
   4: approved_sha256: cbc797514fe8e305d759a1cd8ca8b4b8492250d71b8e9597f35afd833dd017b7
   5: risk: low
   6: review_override: false
   7: session: session-3acf7018-dcb4-4b75-b0db-16192b2f3e06
   8: title: C端非生产账号密码+验证码登录与生产SSO分流、真实用户mine隔离
   9: ---
  10:
  11: # C端登录链路与真实用户隔离（cend-login-realuser）
  12:
  13: ## 一、前因后果
  14: C 端 `mine()` 在 `applicantUserId` 为 null 时不过滤，17 行无归属单据漏进列表；根因是无真实登录态——后端登录接口 `loginByTicket` 为 TODO 空壳、前端无登录页/用户态。按用户已锁定方案：非生产用账号密码+图形验证码登录、仅生产走苏服办 SSO，建真实用户并验证隔离、删 mock、前端补登录页与跳转。方案与提交方式（仅本地 commit）均已确认，不再询问。
  15:
  16: ## 二、已核验事实
  17: > 证据均来自本会话窄读，不重跑交接文档第 3 节已完成项。
  18: - E1 `LeaseContractCendController.java:65-71` `currentUserId()` 依赖 `SecurityUtils.isLogin()`；`:79-85` `loginByTicket` 为 TODO 空壳（无票据校验/建用户/签 token）。
  19: - E2 `LeaseContractServiceImpl.java:1940-1949` `mineBaseWrapper` 按 `applicantUserId` 等值过滤；`:1942-1944` 仅非空才过滤 → null 不过滤（根因）；`:256` save 写 `applicantUserId`。
  20: - E3 `CtAuthController.java:34-44,60-64` 已存在 `/security/ctAuth/loginOrSign`（手机+短信码）、`/justLogin`（账号密码，入参 phone/password，password 已 lowerCase），返回 `CtAuthAccessTokenResponseVo`（含 accessToken）；`CtAuthService/CtUserService` 可复用建/找用户与签 token。
  21: - E4 `CtAuthPictureCodeService.java:11` `generateCaptcha(Long userId)`；`CtAuthPictureCodeServiceImpl.java:31-47` 生成 base64 图片并把文本存 Redis `CtConstants.CT_PICTURE_CODE + 分隔 + userId`（按 userId 键；登录前无 uid，需改用一次性 clientId/uuid 会话键）。
  22: - E5 token 约定 `Authorization: [REDACTED] `租赁h5登录态与鉴权`）；前端 `request.js:11-18` `authHeader()` 已从 identity store 取 token 注入，uploadFile 同样注入 →「请求携带 token」已具备。
  23: - E6 前端 `identity.js:4-18` 有 token/userId/userName + `setLogin(info)`；`pages.json:9-22` 无 login 路由，首页为 index；`main.js:6-9` 已挂 pinia；`App.vue:4-6` onLaunch 仅打日志、无鉴权跳转。
  24: - E7 `api/leaseContract.js:9` 仍暴露 `loginByTicket`（指向空壳），其余为真实 request 封装；src 内扫描未见 mock/demo 字面分支（仅 `Promise.resolve` 空守卫）——mock 清理项需实施时复核确认无残留，不臆断存在。
  25: - E8 环境/约束见交接文档第 4/6 节：后端 worktree 限定 `D:/repository/苏州市房地产检测V3后端仓库-wt-story1546-cend`、网关 9213、注册表 key `suzhou-lease-h5`；提交=仅本地 commit（已锁定）；UI 改动须走前端验证门。
  26:
  27: ## 三、实施方案（分步）
  28: | 步骤 | 落点文件:位置 | 改动 | 验证 |
  29: |---|---|---|---|
  30: | 1 基线 | 前端仓 | 改代码前跑 `npm run build:h5` 存基线（本会话未执行，见四） | build 通过 |
  31: | 2 后端验证码 | `CtAuthPictureCodeService` + C 端新 captcha 端点 | 复用生成逻辑，登录前会话键改一次性 clientId；新增 `/leaseContract/c/user/captcha` 返回 `{clientId, imgBase64}` | 调接口得图、Redis 有值 |
  32: | 3 后端登录 | `LeaseContractCendController.java:79-85` + 新 service | `/user/login`（账号密码+图形验证码 → 复用 CtAuthService/CtUserService 建/找本地用户 → TokenService.createToken，返回 CendLoginVo）。**P0②环境开关**：配置 `login.mode=password\|sso`，非生产=password 启用登录接口，生产=sso 时该接口返回 404/403 防绕过；登录入口匿名可达，验证码/密码错误统一 401 且不暴露用户存在。**P1③票据校验清单**：loginByTicket 明确①票据来源(SSO 回调 ticket)②校验接口(配置项)③验签(公钥/密钥走配置项,不硬编码)④用户映射(ticket→userId→建/找本地用户→签 token)；生产 sso 模式须落真实用户，不留空壳 | 非生产登录成功、错误 401、生产登录接口 404/403、SSO 落真实用户 |
  33: | 3b mine 隔离兜底（P0①） | `LeaseContractServiceImpl.java:1884-1938 mine()`、`:1940-1949 mineBaseWrapper`（1942 null 不过滤为根因）、`LeaseContractCendCon
[token-guard] 结果已截断；logRef=75220dde32d9472c98aa00ff37e1e023，用 p0_log_read 窄读（2000字符/40行）。

<!-- MEMORY_FIELDS
{
  "event_name": "C端登录隔离方案确认",
  "goal": "确认登录隔离方案",
  "summary": "2026-12-11，用户确认 Story1546 租赁合同 C 端采用非生产账号密码+图形验证码登录、生产仅苏服办 SSO，建真实用户并验证 mine 隔离、删除 mock、前端补登录页与跳转，且提交仅本地 commit，不再询问。",
  "ranges": "128-151",
  "source_extraction_id": "1621a0bc7788405b84d2a7b7c54daddf",
  "version": 1,
  "memory_type": "events"
}
-->