# AuthLogic 登录态认证链
`common-utils/src/main/java/com/zhishu/common/security/auth/AuthLogic.java`（2026-12-12 查证）通过静态 `TokenService` 代理登录态读写，配合 `AuthUtil`、`HeaderInterceptor`、`SecurityUtils` 构成 common-utils 登录态认证链。

## AuthLogic 方法
- 静态字段 `private static TokenService tokenService`，由 `setRedisService(TokenService service)` 注入；`SecurityConfig` 启动时以 `args -> AuthLogic.setRedisService(tokenService)` 装配。
- `logout()` 取 accessToken，非空则调用 `logoutByAccessToken(accessToken)`；后者委托 `tokenService.logoutByAccessToken(accessToken)`。
- `getLoginInfo()` 委托无参 `tokenService.getLoginInfo()`；`getLoginInfo(String accessToken)` 委托 `tokenService.getLoginInfo(accessToken)`。
- `verifyLoginInfoExpire(LoginInfo loginInfo)` 校验有效期，相差不足 360 分钟时自动刷新缓存。

## SecurityContextHolder 登录态
- `HeaderInterceptor`（L33-34）先 `AuthUtil.verifyLoginInfoExpire(loginInfo)`，再 `SecurityContextHolder.set(SecurityConstants.LOGIN_INFO, loginInfo)`。
- `AuthUtil.verifyLoginInfoExpire(loginInfo)`（L87-88）委托 `authLogic.verifyLoginInfoExpire(loginInfo)`。
- `SecurityUtils`（L66、L104、L116）以 `SecurityContextHolder.get(SecurityConstants.LOGIN_INFO, LoginInfo.class)` 读取登录态。
- `SecurityConstants.LOGIN_INFO = "login_info"`，common-utils 与 common-gateway 中均有定义。

<!-- MEMORY_FIELDS
{
  "category": "后端认证模块",
  "name": "auth_logic",
  "source_extraction_id": "9ccdcdde2b604ce58f173c549918328b",
  "version": 1,
  "memory_type": "entities"
}
-->