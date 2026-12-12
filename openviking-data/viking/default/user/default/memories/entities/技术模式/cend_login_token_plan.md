# C端登录令牌路径决策与待定
Story1546 C 端登录改真实登录态过程中，关于建用户与 token 签发的选型结论与未决点（2026-12-11）。

## 已证伪与定案
- 已审批方案 E3 建议复用 `CtAuthService/TokenService`，但这些位于 common-framework，对 zhi3-presale 不可见（hop11 已证伪），不能直接复用。
- 方案①定案：走 `RemoteUserService`/自建，而非 common-framework 的 CtAuth 链。

## 关键待定
- token 如何签发并被 `SecurityUtils.getLoginInfo()` 解析仍是关键决策点，决定 `currentUserId()` 能否取到真实用户。
- 2026-12-11 发现 common-api `security/api/auth/RemoteAuthService.java` 含 token 相关方法（4 处），可能是 remote 签发 token 的正路，待读其方法签名确认。
- 2026-12-11 hop29 实测：common-framework 仍未恢复（实时日志报 503 / `Load balancer does not contain an instance for the service common-framework`），登录 token 返回 200 但无法验证，属外部依赖阻塞，按交接文档要求不再无限重试，需用户决策。
- 2026-12-11 用户建议：可本地启动服务解决 common-framework 依赖阻塞。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "cend_login_token_plan",
  "source_extraction_id": "cd7988bd4b8a4f1691f9b1c2b9a0d08f",
  "version": 2,
  "memory_type": "entities"
}
-->