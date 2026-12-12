# C端登录方案
租赁合同备案 C 端 `/user/login` 与 ticket 登录在 story1546-cend 工作树采用本地密码比对和 ticket 别名映射方案（2026-12-11 确认）。

## 账号密码登录
- C 端 `/user/login` 定案流程：图形验证码校验 → `RemoteUserService.getUserInfo(query, INNER)` 取 `sysUser.password` hash → `SecurityUtils.matchesPassword` 本地比对 → `RemoteAuthService.getTokenByUsername` 签 token → 回填 `CendLoginVo`；2026-12-12 `CendLoginService.java:75-83` 确认账号不存在和密码错误都抛 `CendLoginException("账号或密码错误")`，不暴露用户存在性。
- `RemoteAuthService.getTokenByUsername(username, INNER)` 服务端只校验账号状态、不校验密码，因此必须先本地比对密码再签 token；presale 复用服务端 createToken 签发本地访问令牌。
- C 端登录按 `CtAuthController.justLogin` 的小写密码约定传小写密码；`:89-93` 回填 token、userId、`maskName(user.getNickName())` 和 `maskIdNumber(user.getIdNumber())`。
- `login.mode=sso` 时禁用账号密码登录。
- `createToken` :62-70 仅接受 APP/USER tokenType，否则 `ServiceException("TOKEN类型错误")`，生成 token 后设置 `TokenVersion.V2`。

## Ticket 登录
- 2026-12-11 新建 `CendLoginService.java`，路径 `zhi3-presale/src/main/java/com/zhishu/presale/leaseContract/contract/service/impl/CendLoginService.java`，并在 controller 中增加 `/user/login` 端点、注入 service、填写 `loginByTicket`/`currentUserId`。
- 生产 SSO 最终方案：非 sso 模式禁用；sso 模式把 ticket 作为登录别名，经 `RemoteUserService.getUserInfoByLoginAlias` 获取含 `sysUser` 的 `LoginUser`，再调用 `RemoteAuthService.getTokenByUsername` 签 token，复用账号密码路径的签 token 逻辑。
- 2026-12-12 `loginByTicket` :105-128 补充：非 sso 抛“当前环境不支持ticket登录”，ticket trim 后为空抛“ticket为空”，user/userName 为空抛“ticket无效”；票据真实验签待 SSO 凭据到位后接入，凭据/验签密钥走配置项不硬编码。
- 曾考虑 `RemoteAuthService.unifiedLogin` 用 ticket 作为 authCode 加配置 businessItemCode（从配置读取、缺失时明确失败），但 `UserLoginInfo` 只直接显示 `extensions` 字段且字段来源不清，风险高，因此改用登录别名映射。

## 控制器日志修正
- 控制器异常日志包含“C端账号密码登录异常”和“C端ticket登录异常”；因 `BaseController` 提供 `protected final Logger logger = LoggerFactory.getLogger(this.getClass())` 而非 `log`，两处 `log.warn` 已改为 `logger.warn`，避免新增 `@Slf4j`。

<!-- MEMORY_FIELDS
{
  "category": "租赁备案C端技术",
  "name": "cend_login_scheme",
  "source_extraction_id": "4226d76b6b3c492da3b59a47e47674ae",
  "version": 2,
  "memory_type": "entities"
}
-->