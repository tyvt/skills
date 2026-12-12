# JwtUtils/TokenService 的 user_id claim 读取
后端 worktree `D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend` 中 JwtUtils 与 TokenService 读取 JWT `user_id` claim 的能力，是产权核验缺陷B（Controller `currentUserId()` 与 ServiceImpl `mine()` 增加 applicantUserId 兜底）拟用的根因修复原语（2026-12-12 查证）。

## JwtUtils 读取原语
- `JwtUtils.getUserId(String accessToken)`（JwtUtils.java:87-90）：先 `parseToken(accessToken)` 验签解析 Claims，再 `getValue(claims, SecurityConstants.USER_ID_KEY)` 取 user_id。
- `getValue(Claims,key)`（:130-132）用 `Convert.toStr(claims.get(key), "")`，取不到返回空串；`getUserId(Claims)`（:98-100）为直接传 Claims 的重载。
- 同类还有 `getToken(accessToken/claims)`、`getUserName(...)`；`parseToken` 在 :42。
- JwtUtils.java 在 common-gateway 与 common-utils 各有一份。

## TokenService claim 键与写入
- createToken 以 `claimsMap.put(getUserIdKey(), loginInfo.getUserId())` 写入 user_id claim（:77，另 :103/:122 同样写入）。
- `getUserIdKey()`≈:297、`getTokenTypeKey()`≈:305、`getTokenKey()`≈:309；`logoutByAccessToken`（:199-215）在 :210-212 用 getUserIdKey 读 user_id 并删 Redis 键。
- `getLoginInfo(accessToken)`（:144-167）验签解析后只校验 tokenType/token，再从 Redis `getCacheObject(getRedisTokenKey(...))` 装载登录信息，不直接把 user_id claim 塞进 LoginInfo——这是 mock/SSO 未接管时 LoginInfo 缺 userId 的根因。

<!-- MEMORY_FIELDS
{
  "category": "后端认证模块",
  "name": "jwt_userid_fallback",
  "source_extraction_id": "6a5cd0e2da9c428ab45bbfaf695405f8",
  "version": 1,
  "memory_type": "entities"
}
-->