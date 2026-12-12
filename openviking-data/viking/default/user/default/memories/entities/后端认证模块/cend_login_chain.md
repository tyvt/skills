# C端登录认证链路
zhi3-presale 的 C端登录通过 `RemoteAuthService` 调用 common-framework 完成用户名取 token，异常被 Feign 降级并统一转成 401。

## 调用链
- `LeaseContractCendController.login`（`LeaseContractCendController.java:99-111`）调用 `CendLoginService.login`（`CendLoginService.java:57-104`）。
- `CendLoginService.java:89` 做密码比对；`CendLoginService.java:94` 调用 `remoteAuthService.getTokenByUsername(account, INNER)` 签发 token；验证码由 `CendCaptchaService.java` 处理。
- common-framework `AuthServiceImpl.getTokenByUsername`（约 567-590 行）在第 570 行二次查用户、第 572 行读取 `user.getDept().getStatus()`，异常时返回 `{"code":1300,"msg":"服务器异常"}` HTTP 400。

## 降级与错误表现
- common-framework 返回异常时，presale Feign 走 `RemoteAuthFallbackFactory`；`LeaseContractCendController.java:108-110` 的 `catch(Exception)` 将登录异常统一转为 401“账号或密码错误”。
- 排查时判断 9211 更像网关/nginx 而非 common-framework 直接端口；直接裸调接口会得到 404，需核对 Nacos namespace 与路由前缀。

## 日志与探测
- presale stdout 日志在 `$env:TEMP/cend-hop27-presale.log`，含 `[CEND-LOGIN-DEBUG]`；编译日志 `$env:TEMP/cend-hop27-build.log`。
- 登录脚本在 `$env:TEMP/cend-hop27-login.ps1`；验证码图片为 `$env:TEMP/cend-hop27-captcha*.png`。


<!-- MEMORY_FIELDS
{
  "category": "后端认证模块",
  "name": "cend_login_chain",
  "source_extraction_id": "0c43f93be41441d4b7ac991adb2cd802",
  "version": 1,
  "memory_type": "entities"
}
-->