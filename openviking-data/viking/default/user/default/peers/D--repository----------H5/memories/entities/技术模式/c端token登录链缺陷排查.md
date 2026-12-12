# C端token登录链缺陷排查
2026-12-12 苏州市区租赁一件事 C端登录态失效（缺陷B）的 token 链排查、已排除假设与待实测项。

## 拦截与取值链
- HeaderInterceptor.java:31-35 是写 LOGIN_INFO 唯一入口：AuthUtil.getLoginInfo() 非空才 set，afterCompletion(:41) remove；preHandle 从 header 取 userToken/userId/userName 写入 SecurityContextHolder、非空先 verifyLoginInfoExpire。
- WebMvcConfig.java:20-25 注册该拦截器（/**、order -10、excludeUrls 空）；取值链 AuthUtil.getLoginInfo()(:44-46)→AuthLogic.getLoginInfo()(:62-64)→TokenService.getLoginInfo()(:135-136)→getLoginInfo(SecurityUtils.getAccessToken())。
- SecurityUtils.getAccessToken()(:134-152) 从 authorization header 取 token；前端 request.js:11-18 发 `Bearer `+token（:14），与 stores/identity.js:7/:14 键名一致。
- TokenService.java:135-136/:144-167 getLoginInfo(String)：JWT 解析后从 claims 取 tokenType 与 token，任一为空即 :151-153 return null；仅 APP(:154-156)/USER(:158-160) 分支按 getRedisTokenKey(tokenType,token) 查 Redis，异常 :163-165 return null。
- SecurityUtils.java:61-71 getLoginInfo()：accessToken 为 null 抛 NotLoginException("未提供Token")；SecurityContextHolder 中 LOGIN_INFO 为 null 抛 NotLoginException("无效的Token")。

## 签发与类型
- TokenType 枚举（common-gateway/.../loginInfo/TokenType.java）：仅 APP("app","三方应用")、USER("user","系统用户") 两种。
- C 端 token 由 AuthServiceImpl.getTokenByUsername→createToken 签发，userLoginInfo.setTokenType(TokenType.USER.getCode())（AuthServiceImpl.java:400/403、:439/442）；CendLoginService.java:86/:121 账号密码与 ticket 登录走 RemoteAuthService.getTokenByUsername(username, SecurityConstants.INNER)（common-api/.../RemoteAuthService.java:31-32）。
- LeaseContractCendController.java:72-78 currentUserId() 用 SecurityUtils.isLogin() 判断，未登录返回 null，使 propertyRightVerification(:134-139)/save(:158-163) 注入的 applicantUserId 为 null。

## 诊断结论与待实测
- 已排除：前端 token 缺失（Bearer 与键名一致）；tokenType 不匹配（C 端签 user、TokenService 支持 user、枚举仅 app/user、类型字符串一致）。
- 诊断5（hop6）后缺陷B 最底层根因仍未定死，收敛到五项待实测：claim key / Redis key / 过期校验 / getUserId / 请求带 token；用登录态会话 leasefix-1febfccb2285 带 Authorization 调 /save，查后端日志/断点确认 loginInfo 是否解析出、getUserId() 是否非空、/save 是否带 token。

<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "技术模式",
  "name": "C端token登录链缺陷排查",
  "source_extraction_id": "58c929a437774a1eb7ed518856bea164",
  "version": 1,
  "memory_type": "entities"
}
-->