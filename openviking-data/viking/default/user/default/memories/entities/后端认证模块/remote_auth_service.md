# RemoteAuthService
后端仓库 `D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend` 的 `RemoteAuthService` 提供 C 端登录可复用的远程认证与 token 生成接口（2026-12-11 查证）。

## 远程接口
- `unifiedLogin(authCode, businessItemCode)`（`/security/auth/unifiedLogin`，统一平台跳转登录）返回 `JsonResult<UserLoginInfo>`。
- `getTokenByUsername(username, source)`、`getAccessTokenByUsername(username, source)`、`getAccessTokenByUserId/{userId}`（限内部调用）返回 `JsonResult<String>`。
- `RemoteAuthService.java:31` 定义 `POST /security/auth/getTokenByUsername`，`RemoteAuthFallbackFactory.java:36` 提供 `JsonResult<String> getTokenByUsername(String username, String source)` 降级实现。

## 调用链
- presale 侧通过 `RemoteAuthService.getTokenByUsername(account, SecurityConstants.INNER)` 调 common-framework 获取 token。
- token 签发依赖 Feign，实际服务端行为与降级返回分别记录在 `AuthServiceImpl`、`AuthController` 与 `RemoteAuthFallbackFactory` 对应记忆中。

<!-- MEMORY_FIELDS
{
  "category": "后端认证模块",
  "name": "remote_auth_service",
  "source_extraction_id": "bbe5063976fa4916a38890350971a6be",
  "version": 6,
  "memory_type": "entities"
}
-->