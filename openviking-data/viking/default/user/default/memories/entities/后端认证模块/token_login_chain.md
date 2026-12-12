# C端 token 登录链
后端仓库 `D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend` 中 C 端登录态签发、读取涉及的关键代码事实（2026-12-12 查证）。

## 请求头与上下文读取
- HeaderInterceptor.java:23-37 preHandle：从请求 header 取 userToken/userId/userName 写入 SecurityContextHolder，再调 AuthUtil.getLoginInfo()；非 null 时先 verifyLoginInfoExpire 再写入 SecurityConstants.LOGIN_INFO；afterCompletion(:41) 清理 ThreadLocal。
- SecurityUtils.java:61-71 getLoginInfo()：accessToken 为 null 抛 NotLoginException("未提供Token")；SecurityContextHolder 中 LOGIN_INFO 为 null 抛 NotLoginException("无效的Token")。
- AuthLogic.java（common-utils/.../security/auth/）getLoginInfo()/getLoginInfo(String) 委托 tokenService.getLoginInfo()；verifyLoginInfoExpire(loginInfo) 委托 tokenService.verifyToken（相差不足 360 分钟自动刷新缓存）；getRoleList/getPermiList 读 loginInfo 的 roleKeys/permissions，异常返回空 HashSet。
- AuthUtil.java:44-49 getLoginInfo()/getLoginInfo(String) 委托 authLogic；:103-106 isLogin() 从 SecurityContextHolder 取 LOGIN_INFO 返回 loginInfo != null，:111 checkLogin() 未登录抛异常。

## TokenService 解析与键
- TokenService.java:135-167 getLoginInfo(String accessToken)：JWT 解析后取 tokenType 与 token claim，任一为空即返回 null；仅识别 TokenType.APP("app")/USER("user")，按 getRedisTokenKey(tokenType,token) 从 redis 取 LoginInfo；异常被吞并返回 null。
- TokenService.java:135-136 getLoginInfo()（无参）委托 getLoginInfo(SecurityUtils.getAccessToken())；SecurityUtils.getAccessToken() 返回 getAccessToken(ServletUtils.getRequest())。
- TokenType 枚举（common-gateway/.../loginInfo/TokenType.java）：仅 APP("app","三方应用")、USER("user","系统用户") 两种。
- TokenService.getRedisTokenKey(tokenType,token)（:290-295）：APP 用 CacheConstants.REDIS_APP_TOKEN_KEY+token，其余（USER）用 REDIS_USER_TOKEN_KEY+token；getTokenTypeKey()→SecurityConstants.TOKEN_TYPE_KEY、getTokenKey()→TOKEN_KEY、getUserIdKey()→USER_ID_KEY。

## 签发路径
- CendLoginService.java:86/:121：账号密码登录与 ticket 登录均用 `remoteAuthService.getTokenByUsername(username, SecurityConstants.INNER).getCheckedData()` 签发本地 token（2026-12-12 重新查证，代码注释称复用服务端 createToken；服务端 C 端 createToken 写入 TokenType.USER）。
- AuthServiceImpl.java:400/:439：createToken(LoginUser, Long expireMinutes) 在 :403 调用 setTokenType(TokenType.USER.getCode()) 并于 :419 tokenService.createToken(userLoginInfo, expireMinutes)；createToken(LoginUser) 在 :442 设置 TokenType.USER。
- AppAuthServiceImpl.java:71/:109/:155/:197/:248/:277 将 appLoginInfo 设为 TokenType.APP，并在 :82/:119/:166/:208/:258/:288 调用 tokenService.createToken(appLoginInfo, expireTime, false)。
- AuthController.java:130-132 定义 POST /refreshToken 调 authService.refreshToken()；:155-157 定义 POST /getTokenByUsername 调 authService.getTokenByUsername(username) 并返回 JsonResult.success。


<!-- MEMORY_FIELDS
{
  "category": "后端认证模块",
  "name": "token_login_chain",
  "source_extraction_id": "2e0d679b9f7d4508ad5bb16b81908b39",
  "version": 7,
  "memory_type": "entities"
}
-->