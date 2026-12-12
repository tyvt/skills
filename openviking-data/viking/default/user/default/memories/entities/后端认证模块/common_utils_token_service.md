# common-utils TokenService
后端工作树 `D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend` 的 `common-utils` 中 `com.zhishu.common.security.service.TokenService` 负责本地登录态签发（2026-12-11 查证）；zhi3-presale 编译期不可见它，故改用 Feign `RemoteAuthService`。

## createToken 行为
- `createToken(LoginInfo)` 仅允许 `TokenType.APP`/`TokenType.USER`，否则抛 `ServiceException("TOKEN类型错误")`；生成 token 并 setToken、setVersion(`TokenVersion.V2`)，`refreshToken(loginInfo, expireTime, soloLogin)`（`soloLogin=true` 不允许多终端；expireTime=`CacheConstants.EXPIRATION`）。
- claimsMap 写入 getTokenTypeKey/getTokenKey/getUserIdKey/getUserNameKey；`setAccessToken(JwtUtils.createToken(claimsMap))`、`setExpiresIn(expireTime)`，并 `applicationContext.publishEvent(new TokenCreateEvent(loginInfo))`。
- 提供 `createToken(LoginInfo, Long expireMinutes)` 重载可自定义有效期；`MILLIS_MINUTE_TEN = CacheConstants.REFRESH_TIME * MILLIS_MINUTE`。
- `PortalSsoService.java:86` 注释指出扩展字段须在 `createToken` 持久化会话前写入，才会随 `UserLoginInfo` 进 Redis；该处调用 `authService.createToken(loginUser, CacheConstants.EXPIRATION)`。

## 依赖与注解
- 注入 `RedisService`、`ApplicationContext`；类注解 `@Slf4j @Service`，`@author ruoyi`；logger 为 `LoggerFactory.getLogger(TokenService.class)`。

## 注册与登录态读取（2026-12-12 查证）
- `SecurityConfig.java`（common-utils 的 `.../security/config/`）通过 `@Bean dictUtilsInit(TokenService tokenService)` 调用 `AuthLogic.setRedisService(tokenService)`，把 TokenService 注入 AuthLogic；自定义 `tokenService()` bean 已被注释，实际使用默认实例。
- `getLoginInfo()` 无参实现委托 `getLoginInfo(SecurityUtils.getAccessToken())`，再按 token 解析登录态。
- `SecurityUtils.getAccessToken()`（`SecurityUtils.java:134-152`）→ `getAccessToken(ServletUtils.getRequest())`，从 `Authorization` header 取 token 并用 `replaceTokenPrefix` 裁剪 `TokenConstants.PREFIX`（Bearer）前缀，另有第二处 header 取值，兜底 `request.getParameter(TokenConstants.REPORT_TOKEN)`。

<!-- MEMORY_FIELDS
{
  "category": "后端认证模块",
  "name": "common_utils_token_service",
  "source_extraction_id": "bbe5063976fa4916a38890350971a6be",
  "version": 3,
  "memory_type": "entities"
}
-->