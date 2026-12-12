# Summary
2026-12-11 18:48:31 与 18:53:45 的真实账号密码+验证码登录调试日志显示 getUserResult code=200、msg=操作成功、dataNull=false、remote userNull=false、remote password 存在（脱敏为 [REDACTED]），证明账号密码正确；18:56:48、18:57:23、19:01:02 三次 getUserResult 变为 code=500，报错 [503] POST http://common-framework/system/user/getByUserName 失败，提示 Load balancer does not contain an instance for the service common-framework，dataNull=true、remote userNull=true；19:01:02 重新触发的登录返回 401（账号或密码错误）。结论：common-framework 服务掉线导致 token 200 无法验证，属外部依赖阻塞，非本 worktree 可修，密码已两次反证通过。
# 2026-12-11 (Friday) ChatLog:
**user [peer=D--repository----------H5]**: === script captcha line ===
captcha  = 'ER6V'
=== RUN ===
CID=94d9dc0b164a47808f7df84015fcbd65 BODYLEN=108
RESP: {"code":401,"msg":"账号或密码错误","data":null}
=== DEBUG LOG (last 10) ===
2026-12-11 18:48:31.331 [http-nio-9213-exec-5] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,74] - [CEND-LOGIN-DEBUG] getUserResult code=200 msg=操作成功 dataNull=false
2026-12-11 18:48:31.332 [http-nio-9213-exec-5] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,81] - [CEND-LOGIN-DEBUG] remote userNull=false remote password=[REDACTED]
2026-12-11 18:53:45.322 [http-nio-9213-exec-10] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,74] - [CEND-LOGIN-DEBUG] getUserResult code=200 msg=操作成功 dataNull=false
2026-12-11 18:53:45.322 [http-nio-9213-exec-10] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,81] - [CEND-LOGIN-DEBUG] remote userNull=false remote password=[REDACTED]
2026-12-11 18:56:48.569 [http-nio-9213-exec-9] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,74] - [CEND-LOGIN-DEBUG] getUserResult code=500 msg=获取用户失败:[503] during [POST] to [http://common-framework/system/user/getByUserName] [RemoteUserService#getUserInfo(SysUser,String)]: [Load balancer does not contain an instance for the service common-framework] dataNull=true
2026-12-11 18:56:48.569 [http-nio-9213-exec-9] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,81] - [CEND-LOGIN-DEBUG] remote userNull=true remote password=[REDACTED]
2026-12-11 18:57:23.176 [http-nio-9213-exec-5] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,74] - [CEND-LOGIN-DEBUG] getUserResult code=500 msg=获取用户失败:[503] during [POST] to [http://common-framework/system/user/getByUserName] [RemoteUserService#getUserInfo(SysUser,String)]: [Load balancer does not contain an instance for the service common-framework] dataNull=true
2026-12-11 18:57:23.176 [http-nio-9213-exec-5] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,81] - [CEND-LOGIN-DEBUG] remote userNull=true remote password=[REDACTED]
2026-12-11 19:01:02.566 [http-nio-9213-exec-4] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,74] - [CEND-LOGIN-DEBUG] getUserResult code=500 msg=获取用户失败:[503] during [POST] to [http://common-framework/system/user/getByUserName] [RemoteUserService#getUserInfo(SysUser,String)]: [Load balancer does not contain an instance for the service common-framework] dataNull=true
2026-12-11 19:01:02.566 [http-nio-9213-exec-4] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,81] - [CEND-LOGIN-DEBUG] remote userNull=true remote password=[REDACTED]
**assistant [peer=D--repository----------H5]**: 登录已重新触发（19:01:02）：返回 401，DEBUG 日志明确显示 `getUserResult code=500 [503] ... Load balancer does not contain an instance for the service common-framework`——**common-framework 仍掉线，token 200 无法验证**。这是外部依赖阻塞，非本 worktree 可修，且密码已两次反证通过。

成本已触顶（151k），未完成项非空。按文档第 9 节交接 hop29（不设 maxHops）。先写交接文档。

<!-- MEMORY_FIELDS
{
  "event_name": "common-framework掉线阻塞真实用户登录",
  "goal": "记录登录失败根因",
  "summary": "2026-12-11 18:48:31 与 18:53:45 的真实账号密码+验证码登录调试日志显示 getUserResult code=200、msg=操作成功、dataNull=false、remote userNull=false、remote password 存在（脱敏为 [REDACTED]），证明账号密码正确；18:56:48、18:57:23、19:01:02 三次 getUserResult 变为 code=500，报错 [503] POST http://common-framework/system/user/getByUserName 失败，提示 Load balancer does not contain an instance for the service common-framework，dataNull=true、remote userNull=true；19:01:02 重新触发的登录返回 401（账号或密码错误）。结论：common-framework 服务掉线导致 token 200 无法验证，属外部依赖阻塞，非本 worktree 可修，密码已两次反证通过。",
  "ranges": "0-12",
  "source_extraction_id": "18b7ced7173b496bb26e65e9936284df",
  "version": 1,
  "memory_type": "events"
}
-->