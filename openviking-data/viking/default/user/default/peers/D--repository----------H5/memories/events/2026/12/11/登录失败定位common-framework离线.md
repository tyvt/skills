# Summary
2026-12-11，使用验证码 hWYL 的 C 端登录返回401；debug 日志显示 getUserInfo 因 common-framework 未在 Nacos 注册而报503/500（Load balancer does not contain an instance for the service common-framework）、remote userNull=true，且已到达行74说明验证码通过校验。确认401是控制器掩盖的用户获取失败而非验证码或密码错误，与交接记录的阻塞一致；属外部依赖，决定询问用户而非继续重试。
# 2026-12-11 (Friday) ChatLog:
**user [peer=D--repository----------H5]**: CID=9c1976ce4f394ae495da7f72f284d5ec BODYLEN=108
RESP: {"code":401,"msg":"账号或密码错误","data":null}
=== DEBUG LOG (last 10) ===
2026-12-11 18:53:45.322 [http-nio-9213-exec-10] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,74] - [CEND-LOGIN-DEBUG] getUserResult code=200 msg=操作成功 dataNull=false
2026-12-11 18:53:45.322 [http-nio-9213-exec-10] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,81] - [CEND-LOGIN-DEBUG] remote userNull=false remote password=[REDACTED]
2026-12-11 18:56:48.569 [http-nio-9213-exec-9] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,74] - [CEND-LOGIN-DEBUG] getUserResult code=500 msg=获取用户失败:[503] during [POST] to [http://common-framework/system/user/getByUserName] [RemoteUserService#getUserInfo(SysUser,String)]: [Load balancer does not contain an instance for the service common-framework] dataNull=true
2026-12-11 18:56:48.569 [http-nio-9213-exec-9] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,81] - [CEND-LOGIN-DEBUG] remote userNull=true remote password=[REDACTED]
2026-12-11 18:57:23.176 [http-nio-9213-exec-5] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,74] - [CEND-LOGIN-DEBUG] getUserResult code=500 msg=获取用户失败:[503] during [POST] to [http://common-framework/system/user/getByUserName] [RemoteUserService#getUserInfo(SysUser,String)]: [Load balancer does not contain an instance for the service common-framework] dataNull=true
2026-12-11 18:57:23.176 [http-nio-9213-exec-5] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,81] - [CEND-LOGIN-DEBUG] remote userNull=true remote password=[REDACTED]
2026-12-11 19:01:02.566 [http-nio-9213-exec-4] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,74] - [CEND-LOGIN-DEBUG] getUserResult code=500 msg=获取用户失败:[503] during [POST] to [http://common-framework/system/user/getByUserName] [RemoteUserService#getUserInfo(SysUser,String)]: [Load balancer does not contain an instance for the service common-framework] dataNull=true
2026-12-11 19:01:02.566 [http-nio-9213-exec-4] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,81] - [CEND-LOGIN-DEBUG] remote userNull=true remote password=[REDACTED]
2026-12-11 19:05:04.884 [http-nio-9213-exec-10] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,74] - [CEND-LOGIN-DEBUG] getUserResult code=500 msg=获取用户失败:[503] during [POST] to [http://common-framework/system/user/getByUserName] [RemoteUserService#getUserInfo(SysUser,String)]: [Load balancer does not contain an instance for the service common-framework] dataNull=true
2026-12-11 19:05:04.885 [http-nio-9213-exec-10] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,81] - [CEND-LOGIN-DEBUG] remote userNull=true remote password=[REDACTED]
=== LIVE LOG newest DEBUG ===

LastWriteTime : 2026/12/11 19:05:04

2026-12-11 19:01:02.566 [http-nio-9213-exec-4] WARN  c.z.p.l.c.s.i.Ce
[token-guard] 结果已截断；logRef=d03fe3d2d9ec4b7384c05e09c9546b7a，用 p0_log_read 窄读（2000字符/40行）。
**assistant [peer=D--repository----------H5]**: Definitive result: this time captcha "hWYL" **passed** verification (login reached line 74), and the live log at **19:05:04** shows:

```
[login,74] getUserResult code=500 msg=获取用户失败:[503] ... Load balancer does not contain an instance for the service common-framework dataNull=true
[login,81] remote userNull=true
```

So `common-framework` is **still offline** (not registered in Nacos), and the 401 is the controller masking the token-signing exception — not a password or captcha issue. This matches the handoff's blocker exactly. Per section 4 / 新会话第一步 step 2, this is an **external dependency** and I must not retry indefinitely — I need to ask you.

<!-- MEMORY_FIELDS
{
  "event_name": "登录失败定位common-framework离线",
  "goal": "定位登录失败根因",
  "summary": "2026-12-11，使用验证码 hWYL 的 C 端登录返回401；debug 日志显示 getUserInfo 因 common-framework 未在 Nacos 注册而报503/500（Load balancer does not contain an instance for the service common-framework）、remote userNull=true，且已到达行74说明验证码通过校验。确认401是控制器掩盖的用户获取失败而非验证码或密码错误，与交接记录的阻塞一致；属外部依赖，决定询问用户而非继续重试。",
  "ranges": "105-118",
  "source_extraction_id": "63bcb702e39f43668f4093289dd26191",
  "version": 1,
  "memory_type": "events"
}
-->