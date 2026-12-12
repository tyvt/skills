# Summary
2026-12-11 19:52:57，C端账号密码登录返回 401（账号或密码错误），但 getUserResult code=200、userNull=false；presale 调用 common-framework 的 getTokenByUsername 返回 1300 服务器异常，根因是 AuthServiceImpl.getTokenByUsername 第 590 行抛出 NullPointerException: date must not be null，发生在 createToken(loginUser) 调用 tokenService.createToken（第 458 行）时；此前 handoff 假设的 dept 问题已修复，并非本次原因。
# 2026-12-11 (Friday) ChatLog:
**user [peer=D--repository----------H5]**: CID=8c8da7df6784453c9638890e5a62bead BODYLEN=108
RESP: {"code":401,"msg":"账号或密码错误","data":null}
=== newest DEBUG ===
2026-12-11 19:52:57.909 [http-nio-9213-exec-1] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,74] - [CEND-LOGIN-DEBUG] getUserResult code=200 msg=操作成功 dataNull=false
2026-12-11 19:52:57.909 [http-nio-9213-exec-1] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,81] - [CEND-LOGIN-DEBUG] remote userNull=false remote password=[REDACTED]
**assistant [peer=D--repository----------H5]**: Progress: common-framework is back — `getUserResult code=200`, `userNull=false`. But login still 401, so the failure is now downstream at token signing (line 94 → common-framework `AuthServiceImpl`). Let me check the presale log around 19:52:57 for the actual exception.
**user [peer=D--repository----------H5]**: startIdx=1276 total=1334
2026-12-11 19:52:57.909 [http-nio-9213-exec-1] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,81] - [CEND-LOGIN-DEBUG] remote userNull=false remote password=[REDACTED]
2026-12-11 19:52:58.350 [http-nio-9213-exec-1] ERROR c.z.c.s.a.a.f.RemoteAuthFallbackFactory - traceId[] parentSpanId[] spanId[] - [create,20] - 调用失败:[400] during [POST] to [http://common-framework/security/auth/getTokenByUsername] [RemoteAuthService#getTokenByUsername(String,String)]: [{"code":1300,"msg":"服务器异常","data":null}]
2026-12-11 19:52:58.351 [http-nio-9213-exec-1] WARN  c.z.p.l.c.c.LeaseContractCendController - traceId[] parentSpanId[] spanId[] - [login,109] - C端账号密码登录异常
com.zhishu.common.core.exception.ServiceException: 获取用户token失败:[400] during [POST] to [http://common-framework/security/auth/getTokenByUsername] [RemoteAuthService#getTokenByUsername(String,String)]: [{"code":1300,"msg":"服务器异常","data":null}]
	at com.zhishu.common.web.domain.JsonResult.checkError(JsonResult.java:82)
	at com.zhishu.common.web.domain.JsonResult.getCheckedData(JsonResult.java:91)
	at com.zhishu.presale.leaseContract.contract.service.impl.CendLoginService.login(CendLoginService.java:94)
	at com.zhishu.presale.leaseContract.contract.controller.LeaseContractCendController.login(LeaseContractCendController.java:105)
	at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)
	at java.base/java.lang.reflect.Method.invoke(Method.java:580)
	at org.springframework.web.method.support.InvocableHandlerMethod.doInvoke(InvocableHandlerMethod.java:255)
	at org.springframework.web.method.support.InvocableHandlerMethod.invokeForRequest(InvocableHandlerMethod.java:188)
	at org.springframework.web.servlet.mvc.method.annotation.ServletInvocableHandlerMethod.invokeAndHandle(ServletInvocableHandlerMethod.java:118)
	at org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerAdapter.invokeHandlerMethod(RequestMappingHandlerAdapter.java:925)
	at org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerAdapter.handleInternal(RequestMappingHandlerAdapter.java:830)
	at org.springframework.web.servlet.mvc.method.AbstractHandlerMethodAdapter.handle(AbstractHandlerMethodAdapter.java:87)
	at org.springframework.web.servlet.DispatcherServlet.doDispatch(DispatcherServlet.java:1089)
	at org.springframework.web.servlet.DispatcherServlet.doService(DispatcherServlet.java:979)
	at org.springframework.web.servlet.FrameworkServlet.processRequest(FrameworkServlet.java:1014)
	at org.springframework.web.servlet.FrameworkServlet.doPost(FrameworkServlet.java:914)
	at jakarta.servlet.http.HttpServlet.service(HttpServlet.java:590)
	at org.springframework.web.servlet.FrameworkServlet.service(FrameworkServlet.java:885)
	at jakarta.servlet.http.HttpServlet.service(HttpServlet.java:658)
	at org.apache.catalina.core.ApplicationFilterChain.internalDoFilter(ApplicationFilterChain.java:205)
	at org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:149)
	at or
[token-guard] 结果已截断；logRef=5cec39b882734c9e8ad12c2d570d0ca6，用 p0_log_read 窄读（2000字符/40行）。
**assistant [peer=D--repository----------H5]**: common-framework is reachable, but token signing (`getTokenByUsername`) returns `1300 服务器异常`. This is the known `AuthServiceImpl` dept issue. Let me check the **common-framework** log for the actual root exception.
**user [peer=D--repository----------H5]**: === lines around getTokenByUsername / 1300 / NPE ===
L36: 19:51:23,638 |-INFO in ch.qos.logback.core.model.processor.AppenderModelHandler - Processing appender named [file_error]
L40: 19:51:23,639 |-INFO in c.q.l.core.rolling.SizeAndTimeBasedRollingPolicy@1649320501 - Will use the pattern logs/common-framework/old/error/error.%d{yyyy-MM-dd}-%i.log for the active file
L41: 19:51:23,639 |-INFO in ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP@3932c79a - The date pattern is 'yyyy-MM-dd' from file name pattern 'logs/common-framework/old/error/error.%d{yyyy-MM-dd}-%i.log.gz'.
L45: 19:51:23,640 |-INFO in ch.qos.logback.core.rolling.RollingFileAppender[file_error] - Active log file name: logs/common-framework/error.log
L46: 19:51:23,640 |-INFO in ch.qos.logback.core.rolling.RollingFileAppender[file_error] - File property is set to [logs/common-framework/error.log]
L68: 19:51:23,646 |-INFO in ch.qos.logback.core.model.processor.AppenderRefModelHandler - Attaching appender named [file_error] to Logger[ROOT]
L343: 19:52:06.164 [http-nio-9211-exec-1] ERROR c.z.c.w.h.GlobalExceptionHandler - traceId[] parentSpanId[] spanId[] - [handleException,243] - 请求地址'/v2.0/common-framework/version',发生系统异常.
L378: 	at org.apache.catalina.valves.ErrorReportValve.invoke(ErrorReportValve.java:93)
L432: 19:52:58.346 [http-nio-9211-exec-4] ERROR c.z.c.w.h.GlobalExceptionHandler - traceId[] parentSpanId[] spanId[] - [handleException,158] - 系统异常.
L433: java.lang.NullPointerException: date must not be null
L440: 	at com.zhishu.security.auth.service.impl.AuthServiceImpl.getTokenByUsername(AuthServiceImpl.java:590)
L441: 	at com.zhishu.security.auth.controller.AuthController.getTokenByUsername(AuthController.java:157)
L481: 	at org.apache.catalina.valves.ErrorReportValve.invoke(ErrorReportValve.java:93)
**assistant [peer=D--repository----------H5]**: Root cause found — different from the handoff's assumption. The locally-built common-framework throws:

```
java.lang.NullPointerException: date must not be null
  at com.zhishu.security.auth.service.impl.AuthServiceImpl.getTokenByUsername(AuthServiceImpl.java:590)
```

Not the dept issue (already fixed), but a **new NPE at line 590**. Let me read the surrounding code.
**user [peer=D--repository----------H5]**: 560:             }
 561:         } else {
 562:             log.error("未查询到默认角色：roleKey={},result={}", thirdAccountDefaultRole, jsonResult);
 563:         }
 564:     }
 565:
 566:     @Override
 567:     public String getTokenByUsername(String username) {
 568:         SysUser query = new SysUser();
 569:         query.setUserName(username);
 570:         LoginUser loginUser = remoteUserService.getUserInfo(query, SecurityConstants.INNER).getCheckedData();
 571:         SysUser user = loginUser.getSysUser();
 572:         SysDept dept = user.getDept();
 573:         if (UserStatus.DELETED.getCode().equals(user.getDelFlag())) {
 574:             saveLoginLog(username, Constants.LOGIN_FAIL, "对不起，您的账号已被删除");
 575:             throw new ServiceException("对不起，您的账号：" + username + " 已被删除");
 576:         }
 577:         if (UserStatus.DISABLE.getCode().equals(dept.getStatus())) {
 578:             saveLoginLog(username, Constants.LOGIN_FAIL, "用户所在部门已停用，请联系管理员");
 579:             throw new ServiceException("企业已停用");
 580:         }
 581:         if (UserStatus.DISABLE.getCode().equals(user.getUserAccountState())) {
 582:             saveLoginLog(username, Constants.LOGIN_FAIL, "用户已冻结，请联系管理员");
 583:             throw new ServiceException("对不起，您的账号：" + username + " 已冻结");
 584:         }
 585:         if (UserStatus.DISABLE.getCode().equals(user.getStatus())) {
 586:             saveLoginLog(username, Constants.LOGIN_FAIL, "用户已停用，请联系管理员");
 587:             throw new ServiceException("对不起，您的账号：" + username + " 已停用");
 588:         }
 589:         saveLoginLog(username, Constants.LOGIN_SUCCESS, "登录成功");
 590:         return createToken(loginUser).getToken();
 591:     }
 592:
 593:
 594:     public LoginUser validateForProperty(String username, String password) {
 595:         // 用户名或密码为空 错误
 596:         if (StrUtil.hasBlank(username, password)) {
 597:             saveLoginLog(username, Constants.LOGIN_FAIL, "用户/密码必须填写");
 598:             throw new ServiceException("用户/密码必须填写");
 599:         }
 600:
**assistant [peer=D--repository----------H5]**: NPE is now inside `createToken(loginUser)` — "date must not be null" (a JWT claims error). Let me find `createToken`.
**user [peer=D--repository----------H5]**: 240:         return createToken(loginUser);
 327:         return createToken(userInfo);
 400:     public UserLoginInfo createToken(LoginUser loginUser,Long expireMinutes) {
 419:         tokenService.createToken(userLoginInfo,expireMinutes);
 428:                 String newDate = sd.format(new Date());
 430:                 if (newDate.compareTo(passwordTime) > 0) {
 439:     public UserLoginInfo createToken(LoginUser loginUser) {
 458:         tokenService.createToken(userLoginInfo);
 467:                 String newDate = sd.format(new Date());
 469:                 if (newDate.compareTo(passwordTime) > 0) {
 519:         return createToken(loginUser);
 590:         return createToken(loginUser).getToken();
 706:         return createToken(loginUser);
 732:         return createToken(loginUser).getAccessToken();
 735:     public String getAccessTokenByUserId(Long userId,Long expireMinutes) {
 757:         return createToken(loginUser,expireMinutes).getAccessToken();
 767:         return createToken(loginUser);
 887:         return createToken(loginUser);
**user [peer=D--repository----------H5]**: 439:     public UserLoginInfo createToken(LoginUser loginUser) {
 440:         UserLoginInfo userLoginInfo = new UserLoginInfo();
 441:         userLoginInfo.setVersion(TokenVersion.V2.getCode());
 442:         userLoginInfo.setTokenType(TokenType.USER.getCode());
 443:
 444:         SysUser sysUser = loginUser.getSysUser();
 445:         BeanUtil.copyProperties(sysUser, userLoginInfo, "roles");
 446:         userLoginInfo.setRoleKeys(loginUser.getRoles());
 447:         userLoginInfo.setPermissions(loginUser.getPermissions());
 448:         List<SysRole> roles = sysUser.getRoles();
 449:         if (CollUtil.isNotEmpty(roles)) {
 450:             List<RoleInfo> roleInfos = BeanUtil.copyToList(roles, RoleInfo.class);
 451:             userLoginInfo.setRoles(roleInfos);
 452:         }
 453:         userLoginInfo.setAdmin(sysUser.ifAdmin());
 454:         // 扩展字段须在持久化会话前写入，随 UserLoginInfo 进 Redis（一人多企业的当前企业、门户跳转的菜单域收窄标记）
 455:         if (loginUser.getExtensions() != null && !loginUser.getExtensions().isEmpty()) {
 456:             userLoginInfo.setExtensions(loginUser.getExtensions());
 457:         }
 458:         tokenService.createToken(userLoginInfo);
 459:
 460:         //判断用户是否需要修改密码
 461:         Boolean isUpdatePwd = true;
 462:         if (sysUser != null) {
 463:             if (sysUser.getUpdatePasswordTime() == null) {
 464:                 isUpdatePwd = false;
 465:             }
 466:             if (sysUser.getPasswordTime() == null) {
 467:                 String newDate = sd.format(new Date());
 468:                 String passwordTime = sd.format(sysUser.getPasswordTime());
 469:                 if (newDate.compareTo(passwordTime) > 0) {
 470:                     isUpdatePwd = false;
 471:                 }
 472:             }
 473:         }
 474:         userLoginInfo.setIsUpdatePwd(isUpdatePwd);
 475:         return userLoginInfo;
 476:     }
 477:
 478:     public void refreshToken() {
**assistant [peer=D--repository----------H5]**: "date must not be null" is inside `tokenService.createToken` (line 458). Let me find that implementation.

<!-- MEMORY_FIELDS
{
  "event_name": "C端登录令牌签名失败定位",
  "goal": "定位登录失败根因",
  "summary": "2026-12-11 19:52:57，C端账号密码登录返回 401（账号或密码错误），但 getUserResult code=200、userNull=false；presale 调用 common-framework 的 getTokenByUsername 返回 1300 服务器异常，根因是 AuthServiceImpl.getTokenByUsername 第 590 行抛出 NullPointerException: date must not be null，发生在 createToken(loginUser) 调用 tokenService.createToken（第 458 行）时；此前 handoff 假设的 dept 问题已修复，并非本次原因。",
  "ranges": "70-156",
  "source_extraction_id": "5ae9961e326a4f71af8ae2c5e04d7b94",
  "version": 1,
  "memory_type": "events"
}
-->