# C端登录隔离实施方案
`cend-login-realuser` 是 Story1546 租赁合同 C 端登录链路与真实用户隔离的已批准实施方案。

## 状态与根因
- 文档标题“C端非生产账号密码+验证码登录与生产SSO分流、真实用户mine隔离”，章节标题“C端登录链路与真实用户隔离（cend-login-realuser）”；状态 approved、human_confirmed true、风险 low、review_override false，session `session-3acf7018-dcb4-4b75-b0db-16192b2f3e06`，`approved_sha256=cbc797514fe8e305d759a1cd8ca8b4b8492250d71b8e9597f35afd833dd017b7`。
- 方案文件 `D:/plan/苏州市区租赁一件事H5/session-3acf7018-dcb4-4b75-b0db-16192b2f3e06.md` approved；勿重审/改 frontmatter。首轮审核 reject(55)/3 意见：P0① token 取 applicantUserId 兜底、P0② /user/login 环境开关+真实测试用户、P1③ 苏服办票据校验清单；后 pass(85,p0=0)，hop4 UTF-8 二次 pass(85,p0=0)。
- 根因：`mine()` 在 `applicantUserId` 为 null 时不过滤，17 行无归属单据漏进列表；后端 `loginByTicket` 是 TODO 空壳；前端无登录页/用户态。

## 已锁方案
- 非生产用账号密码+图形验证码登录，生产仅苏服办 SSO；建真实用户并验证隔离、删 mock、前端补登录页与跳转；不再询问。
- 提交仅本地 commit（不推送、无禅道回写）；UI 改动须走前端验证门；后端 worktree `D:/repository/苏州市房地产检测V3后端仓库-wt-story1546-cend`，网关 9213，注册表 key `suzhou-lease-h5`。
- P0①：mine 隔离按登录用户 ID 写/过滤 `applicant_user_id`；不用 `applicantType` 过滤，不把 NULL 补成 1。
- P0②：配置 `login.mode=password|sso`；非生产 `password` 启用登录接口，生产 `sso` 时接口返回 404/403 防绕过；登录入口匿名可达；验证码/密码错误统一 401 且不暴露用户存在。

## 接口与验证
- 新增 `/leaseContract/c/user/captcha`，返回 `{clientId, imgBase64}`；复用现有验证码生成逻辑，登录前会话键改为一次性 `clientId`/uuid。
- `/user/login` 用账号密码+图形验证码，复用 `CtAuthService/CtUserService` 建/找本地用户与 `TokenService.createToken`，返回 `CendLoginVo`。
- P1③ `loginByTicket`：票据来源为 SSO 回调 ticket，校验接口配置化，验签公钥/密钥配置化不硬编码，映射 ticket→userId→建/找本地用户→签 token；生产 sso 必须落真实用户。
- 新接口真实请求验证：登录成功、验证码错误失败、生产 SSO 分支；后端 `mvn -pl zhi3-presale -am -DskipTests package` 通过。

## 现状与实现
- `CtAuthController` 已有 `/security/ctAuth/loginOrSign`（手机+短信码）与 `/justLogin`（账号密码，入参 phone/password，password lowerCase），返回含 `accessToken` 的 `CtAuthAccessTokenResponseVo`。
- token 约定 `Authorization: [REDACTED]`（租赁 h5 登录态与鉴权）；`request.js:11-18` 的 `authHeader()` 与 uploadFile 已从 identity store 注入 token。
- 前端 `identity.js` 有 token/userId/userName 与 `setLogin(info)`；`pages.json:9-22` 无 login 路由且首页为 index；`main.js:6-9` 已挂 pinia；`App.vue:4-6` 的 onLaunch 仅打日志、无鉴权跳转。
- `api/leaseContract.js:9` 仍暴露指向空壳的 `loginByTicket`；src 内未见 mock/demo 字面分支（仅 `Promise.resolve` 空守卫），mock 清理需实施时复核，不臆断存在；旧链 `cend-real-api-all-pages` sha=`68df9d2b099dfe99548c251683463aa2e6b3f7a04b46e526d82a8afdf48f7013` 仅覆盖旧附件页。
- 当前远程取用户代码按账号=userName 查，注释含 BCrypt password hash：`SysUser query` 设置 userName 后调用 `remoteUserService.getUserInfo(query, SecurityConstants.INNER)`；`LoginUser`/`SysUser` 均用 null-safe 取值；`user == null` 时按“账号不存在也走同一失败出口,不暴露用户存在性”抛 `CendLoginException("账号或密码错误")`。

<!-- MEMORY_FIELDS
{
  "category": "实施方案",
  "name": "cend_login_realuser",
  "source_extraction_id": "35091fc2d11848448cf558fd3620352b",
  "version": 3,
  "memory_type": "entities"
}
-->