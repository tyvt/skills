# Summary
2026-12-11 的 hop14 完成 C 端非生产账号密码登录 item2：新建 CendLoginDto（account/password/clientId/captcha）和 CendLoginService，/user/login 先校验一次性图形验证码，再经 RemoteUserService.getUserInfo 取 SysUser.password hash、SecurityUtils.matchesPassword 对 password.toLowerCase() 做 BCrypt 比对，最后通过 RemoteAuthService.getTokenByUsername 签 token 并回填 CendLoginVo；异常统一转 401 且不暴露用户存在性。
# 2026-12-11 (Friday) ChatLog:
**user [peer=D--repository----------H5]**: ...hop13 原文保留于该文档。本跳完成第4节 item2（/user/login 账号密码+验证码）与 item3（生产 SSO loginByTicket），JDK21 编译通过。

## 交接原因与阈值证据...
...
**user [peer=D--repository----------H5]**: ...勿重做任一项。
- 【hop14 本次新增·item2+item3，已落地+编译通过】
  - 新建 `CendLoginDto.java`（cend.domain）：字段 account/password/clientId/captcha，@Validated 入参。
  - 新建 `CendLoginService.java`（`contract/service/impl/`）：
    - `@Value("${login.mode:password}") loginMode` + `isSsoMode()`（:39/:50）。
    - `login(dto)`（:57）：① `cendCaptchaService.verify(clientId,captcha)` 一次性验证码 → ② `remoteUserService.getUserInfo(query,INNER)` 取 SysUser.password hash → ③ `SecurityUtils.matchesPassword(password.toLowerCase(), hash)` 本地 BCrypt 比对（与 CtAuthController.justLogin 的 toLowerCase 约定一致）→ ④ `remoteAuthService.getTokenByUsername(account,INNER).getCheckedData()` 签 token → ⑤ 回填 CendLoginVo（token/userId/maskName/maskIdNumber）。...
...
**user [peer=D--repository----------H5]**: ...- 改 `LeaseContractCendController.java`：+import CendLoginService(:19)、+@Autowired(:69)、新增 `@PostMapping("/user/login")` login()( :99，sso 模式 403、异常 401)、替换 `loginByTicket`(:119) 空壳为调 cendLoginService....

<!-- MEMORY_FIELDS
{
  "event_name": "C端账号密码登录代码落地",
  "goal": "记录账号密码登录代码",
  "summary": "2026-12-11 的 hop14 完成 C 端非生产账号密码登录 item2：新建 CendLoginDto（account/password/clientId/captcha）和 CendLoginService，/user/login 先校验一次性图形验证码，再经 RemoteUserService.getUserInfo 取 SysUser.password hash、SecurityUtils.matchesPassword 对 password.toLowerCase() 做 BCrypt 比对，最后通过 RemoteAuthService.getTokenByUsername 签 token 并回填 CendLoginVo；异常统一转 401 且不暴露用户存在性。",
  "ranges": "4,12-16,22",
  "source_extraction_id": "00fad1fdcfb44f689038cab0ff901751",
  "version": 1,
  "memory_type": "events"
}
-->