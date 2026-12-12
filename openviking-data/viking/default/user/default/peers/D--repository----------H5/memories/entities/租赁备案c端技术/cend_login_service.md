# CendLoginService
`CendLoginService`（包 `com.zhishu.presale.leaseContract.contract.service.impl`，`@Service`，`@author zhishu`，`@date 2026-12-11`）是 zhi3-presale 中 Story1546 租赁合同备案 C 端账号密码+图形验证码登录与生产苏服办 SSO ticket 登录的服务实现（2026-12-11 查证/用户提供）。

## 定位与依赖
- 文件路径：`zhi3-presale/src/main/java/com/zhishu/presale/leaseContract/contract/service/impl/CendLoginService.java`；相关 DTO/VO 在 `contract/domain/cend/`（CendLoginVo、CendLoginByTicketDto、CendLoginDto）。
- `loginMode` 为 `@Value("${login.mode:password}")`；模式为 `password`（非生产账号密码+图形验证码）或 `sso`（生产苏服办 ticket）；`isSsoMode()` 用 `"sso".equalsIgnoreCase(loginMode)` 判断并在 SSO 下禁用账号密码登录。
- 注入 `RemoteUserService remoteUserService`、`RemoteAuthService remoteAuthService`、`CendCaptchaService cendCaptchaService`；静态日志 `log = LoggerFactory.getLogger(CendLoginService.class)`。
- zhi3-presale 编译期不可见 common-framework 的 `TokenService`/`CtAuthService`/`CtUserService`，故用 `RemoteUserService` 取用户 hash、`SecurityUtils#matchesPassword`（common-utils BCrypt）、`RemoteAuthService#getTokenByUsername`（服务端 createToken）和 `CendCaptchaService`（一次性 Redis 校验）；`RemoteUserService` 与降级见单独卡片。
- 相关 import：`DesensitizedUtil`(hutool)、`SecurityConstants`、`SecurityUtils`、`JsonResult`、`LoginUser`、`SysUser`、`CendLoginByTicketDto`、`CendLoginDto`、`CendLoginVo`。

## 账号密码登录
- 源码注释约定：成功返回 `CendLoginVo`，失败抛 `RuntimeException`（controller 转 401）；账号或密码 null/空白抛 `CendLoginException("账号或密码错误")`；先 `CendCaptchaService.verify(clientId, captcha)` 一次性校验，验证码错误抛 `CendLoginException("验证码错误或已失效")`，源码错误口径不区分验证码/账号以避免暴露差异。
- 账号 trim 后按 `userName` 调 `RemoteUserService.getUserInfo(query, SecurityConstants.INNER)`；用户不存在同样抛 `CendLoginException("账号或密码错误")`，不暴露用户存在性。
- 源码含 `[TEMP-DEBUG hop24]` 临时日志，记录 `getUserResult` 的 `code`、`msg`、`dataNull`，用于区分 Feign 降级与查无用户失败时 `data` 都可能为 null 但 `code/msg` 不同的情况。
- 密码按与 `CtAuthController.justLogin` 一致的 `toLowerCase()` 约定，用 `SecurityUtils.matchesPassword(password.toLowerCase(), user.getPassword())` 本地 BCrypt 比对；通过后复用服务端 createToken 签本地访问令牌（服务端只校验账号状态，密码已在此校验通过）。
- 回填 `CendLoginVo` 的 `token`、`userId`、`userName`（`maskName(nickName)` 脱敏）和 `idNumberMask`（`maskIdNumber(idNumber)` 脱敏）；错误统一由 controller 归一为 401。

## Ticket 登录
- `loginByTicket(dto)` 仅 sso 模式可用；非 sso 抛“当前环境不支持ticket登录”，ticket trim 后为空抛“ticket为空”。
- 该接口把 ticket 作为登录别名：query.userName=ticket，调 `RemoteUserService.getUserInfoByLoginAlias(query, SecurityConstants.INNER)`；用户或 `userName` 缺失抛“ticket无效”。
- 获取用户后复用 `RemoteAuthService` 签本地 token，并按同样方式回填 `CendLoginVo`。
- 生产 SSO 下 ticket 换本地登录态当前用别名映射保证接口可用；票据真实验签需 SSO 凭据到位后按配置接入，凭据/验签密钥不硬编码；更新后的 ticket 登录详细方案由 C 端登录方案记忆承载。

<!-- MEMORY_FIELDS
{
  "category": "租赁备案C端技术",
  "name": "cend_login_service",
  "source_extraction_id": "168c33249fa34eef9113ee40d6dbcebf",
  "peer_id": "D--repository----------H5",
  "version": 3,
  "memory_type": "entities"
}
-->