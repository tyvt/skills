# C端token登录链排查
2026-12-12 苏州市区租赁一件事H5 缺陷B（propertyRightVerification/save 注入 applicantUserId 为 null）排查中确认的 C 端 token 登录链事实。

## 拦截与取值链
- HeaderInterceptor.java:31-35 是写 LOGIN_INFO 唯一入口：AuthUtil.getLoginInfo() 非空才 set，afterCompletion(:41) remove（preHandle 亦从 header 取 userToken/userId/userName 写入 SecurityContextHolder、非空先 verifyLoginInfoExpire）；注册 WebMvcConfig.java:20-25（/**、order -10、excludeUrls 空）；取值链 AuthUtil.getLoginInfo()(:44-46)→AuthLogic.getLoginInfo()(:62-64)→TokenService.getLoginInfo()(:135-136)→getLoginInfo(SecurityUtils.getAccessToken())；SecurityUtils.getAccessToken()(:134-152) 从 authorization header 取 token，前端 request.js:11-18 发 `Bearer `+token（:14）与 identity.js:7/:14 键名一致，已排除前端 token 缺失假设。
- 2026-12-12 窄读前端补充：`src/utils/request.js` 与 `src/utils/identity.js` 缺失；`src/api/leaseContract.js:2-3` 注释确认 `/leaseContract/c` 数据按登录态隔离且前端不传 userId，`:9-18`/`:20-40` 定义 captcha、login、propertyRightVerification、verificationInfo、save、detail、mine、submit、certificate、extensionSave 及 lessee/lessor/coOwner 子接口；本次未读到 token 发送逻辑。
- TokenService.java:135-136/:144-167 getLoginInfo(String)：JWT 解析后从 claims 取 tokenType 与 token，任一为空即 :151-153 return null；仅 APP(:154-156)/USER(:158-160) 分支按 getRedisTokenKey(tokenType,token) 查 Redis，异常 :163-165 return null。
- SecurityUtils.java:61-71 getLoginInfo()：accessToken 为 null 抛 NotLoginException("未提供Token")；SecurityContextHolder 中 LOGIN_INFO 为 null 抛 NotLoginException("无效的Token")。
- TokenType 枚举（common-gateway/.../loginInfo/TokenType.java）：仅 APP("app","三方应用")、USER("user","系统用户") 两种。

## 签发与缺陷定位
- C 端 token 由 AuthServiceImpl.getTokenByUsername→createToken 签发，userLoginInfo.setTokenType(TokenType.USER.getCode())（AuthServiceImpl.java:400/403、:439/442）；CendLoginService.java:86/:121 账号密码与 ticket 登录走 RemoteAuthService.getTokenByUsername(username, SecurityConstants.INNER)（common-api/.../RemoteAuthService.java:31-32）。诊断5 结论：tokenType 不匹配假设排除——C 端签 user、TokenService 支持 user、枚举仅 app/user、类型字符串一致。
- LeaseContractCendController.java:72-78 currentUserId() 用 SecurityUtils.isLogin() 判断，未登录返回 null，使 propertyRightVerification(:134-139)/save(:158-163) 注入的 applicantUserId 为 null。
- 诊断5（hop6）后缺陷B 最底层根因仍未定死，收敛到五项待实测：claim key / Redis key / 过期校验 / getUserId / 请求带 token；用登录态会话 leasefix-1febfccb2285 带 Authorization 调 /save，查后端日志/断点确认 loginInfo 是否解析出、getUserId() 是否非空、/save 是否带 token。
- 2026-12-12 CendLoginService.java:75-83/:105-128/:62-70 源码补充：账号不存在/密码错误同一失败出口，不暴露用户存在性；ticket 非 sso/空值/无效均有明确异常，凭据走配置不硬编码；createToken 仅 APP/USER 并设 TokenVersion.V2。

<!-- MEMORY_FIELDS
{
  "category": "技术排查",
  "name": "C端token登录链排查",
  "source_extraction_id": "4226d76b6b3c492da3b59a47e47674ae",
  "peer_id": "D--repository----------H5",
  "version": 2,
  "memory_type": "entities"
}
-->