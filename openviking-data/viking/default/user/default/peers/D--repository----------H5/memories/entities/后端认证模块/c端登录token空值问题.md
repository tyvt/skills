# C端登录token空值问题
2026-12-12 查证的 C 端账号密码登录响应 token 为 null 的缺陷现象、结论与最可能根因。

## 现象与结论
- HAR 抓包确认 localhost:8202 的 `/leaseContract/c/user/login` 成功响应中 `"token":null`（原始字节 charcodes 110,117,108,108 = "null"，显示层 `[REDACTED]` 掩盖字面 null），TOKEN_LEN=0。
- login、/mine 等后续请求 authLen=0、无 Authorization header；结论为登录根本未签发 JWT，store 里 token 从未存在。
- 交接文档“刷新页面丢失 token”假设被推翻，currentUserId() 也无法从空 token 兜底取 uid。
- zhi3-presale 与 common-framework 服务进程均在跑，2026-12-12 仍在查 error.log 确认 Feign 失败原因。

## 登录侧实现
- `CendLoginService.login()`（:57-94）：先 captcha 一次性校验，按账号=userName 远程取用户，用 `SecurityUtils.matchesPassword(password.toLowerCase(), user.getPassword())` 本地 BCrypt 比对，再用 getTokenByUsername 签 token 并 vo.setToken(token)。
- 账号/密码错误与验证码错误统一报错，不暴露用户存在性。
- `CendLoginService.loginByTicket()`（:135-139，仅 sso 模式）同样用 getTokenByUsername 签 token；`isSsoMode()` 为 "sso" 时禁用账号密码登录返回 403 防绕过。

## 服务端签发与失败回退
- RemoteAuthService（common-api/.../security/api/auth/）定义 POST /security/auth/getTokenByUsername(@RequestBody String username, String source) 返回 JsonResult<String>。
- AuthServiceImpl.java:567 getTokenByUsername 取用户后依次检查 delFlag 删除、dept.status 停用、userAccountState 冻结、user.status 停用并记登录日志，最终 `return createToken(loginUser).getToken()`（服务端返回真实 token）。
- RemoteAuthFallbackFactory.getTokenByUsername 在 Feign 失败时返回 JsonResult.fail("获取用户token失败:" + throwable.getMessage())，登录侧 getCheckedData() 得到的 token 为 null；这是当前 token:null 的最可能来源。


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "后端认证模块",
  "name": "C端登录token空值问题",
  "source_extraction_id": "2e0d679b9f7d4508ad5bb16b81908b39",
  "version": 1,
  "memory_type": "entities"
}
-->