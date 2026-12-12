# Summary
2026-12-11 补齐 DEPT_ID 后用新验证码 vjbW 重触发 C 端账号登录，仍返回 401 账号或密码错误，随后 getTokenByUsername 报 [400] code:1300 服务器异常。排查确认验证码与密码已通过、异常发生在 common-framework 侧；该账号 SYS_USER.DEPT_ID=102240 但 SYS_USER_DEPT 关联数为 0，LoginUser.dept 仍为 null。根因未定位，怀疑 dept 装配依赖默认企业解析，或 common-framework 所查库与实际改动库不一致。
# 2026-12-11 (Friday) ChatLog:
**user [peer=D--repository----------H5]**: CID=714da2b7d7d04e4a994fdd98d531fed5 PNG=1206
**user [peer=D--repository----------H5]**: vjbW
**assistant [peer=D--repository----------H5]**: 更新登录脚本的验证码为 `vjbW` 并执行。
**user [peer=D--repository----------H5]**: CID=714da2b7d7d04e4a994fdd98d531fed5 BODYLEN=108
RESP: {"code":401,"msg":"账号或密码错误","data":null}
=== DEBUG LOG (last 10) ===
2026-12-11 18:48:31.331 [http-nio-9213-exec-5] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,74] - [CEND-LOGIN-DEBUG] getUserResult code=200 msg=操作成功 dataNull=false
2026-12-11 18:48:31.332 [http-nio-9213-exec-5] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,81] - [CEND-LOGIN-DEBUG] remote userNull=false remote password=[REDACTED]
2026-12-11 18:53:45.322 [http-nio-9213-exec-10] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,74] - [CEND-LOGIN-DEBUG] getUserResult code=200 msg=操作成功 dataNull=false
2026-12-11 18:53:45.322 [http-nio-9213-exec-10] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,81] - [CEND-LOGIN-DEBUG] remote userNull=false remote password=[REDACTED]
**assistant [peer=D--repository----------H5]**: 仍 401。且日志无新的 18:53 时刻的 RemoteAuthFallback ERROR——说明这次可能验证码没过（识别错），或 common-framework 用户缓存未刷新。检查 18:53 附近的完整链路日志（含验证码/Feign）。
**user [peer=D--repository----------H5]**: 2026-12-11 18:53:45.322 [http-nio-9213-exec-10] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,74] - [CEND-LOGIN-DEBUG] getUserResult code=200 msg=操作成功 dataNull=false
2026-12-11 18:53:45.322 [http-nio-9213-exec-10] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,81] - [CEND-LOGIN-DEBUG] remote userNull=false remote password=[REDACTED]
2026-12-11 18:53:45.427 [http-nio-9213-exec-10] ERROR c.z.c.s.a.a.f.RemoteAuthFallbackFactory - traceId[] parentSpanId[] spanId[] - [create,20] - 调用失败:[400] during [POST] to [http://common-framework/security/auth/getTokenByUsername] [RemoteAuthService#getTokenByUsername(String,String)]: [{"code":1300,"msg":"服务器异常","data":null}]
2026-12-11 18:53:45.428 [http-nio-9213-exec-10] WARN  c.z.p.l.c.c.LeaseContractCendController - traceId[] parentSpanId[] spanId[] - [login,109] - C端账号密码登录异常
**assistant [peer=D--repository----------H5]**: 仍 400/1300。验证码过了（打点出现），密码过了，但 token 签发仍 NPE。说明 common-framework 的 `getUserInfo` 装配 LoginUser 时 dept 仍为 null——**因为 common-framework 缓存了用户数据**，或它查的是另一个库/另一个 schema（记忆提示 common-framework 读苏住房dev 172.9.1.1，而我改的是门户Dameng-dev2）。

关键矛盾：presale 的 `getUserInfo`（第 72 行）拿到 hash，说明 **presale 用的 RemoteUserService 目标服务**能查到 {{ov_privacy:default:viking://~/privacy/credential/suzhou-lease-h5-local-cend-login#/values/username}}；但 common-framework 内部 `getTokenByUsername` 再调 `getUserInfo`（它自己的 RemoteUserService）时也查同一个 system 服务，应拿到同样数据。除非 system 服务（非 common-framework）装配 LoginUser 的 dept 逻辑有缓存。

先确认：presale 拿到的 LoginUser.dept 到底是不是 null。加一条打点最快——但成本已触顶。改用更省方式：查 common-framework/system 是否有缓存配置，或直接看 `getUserInfo` 返回的 user 是否有 dept（presale 侧同一次调用的对象）。

我在第 81 行打点处再加 `user.getDept()` 的是否为空——一次 edit + 重编译。但要权衡。其实更根本的：`getCheckedData()` 前 common-framework 返回 1300，异常在 common-framework 侧，我看不到它的堆栈。让我直接把该用户的完整信息通过 SQL 确认是否还有 user_dept 关联表影响装配。

查 `getUserInfo` 的装配逻辑在哪个服务、如何组装 dept。用 grep 定位 selectUserByUserName 的 ServiceImpl。
**user [peer=D--repository----------H5]**: | USER_ID | USER_NAME | DEPT_ID | USER_DEPT_CNT |
|---|---|---|---|
| 2094740000000000001 | {{ov_privacy:default:viking://~/privacy/credential/suzhou-lease-h5-local-cend-login#/values/username}} | 102240 | 0 |
(1 rows, 7ms)

<!-- MEMORY_FIELDS
{
  "event_name": "C端登录补部门后仍失败",
  "goal": "确认登录失败状态",
  "summary": "2026-12-11 补齐 DEPT_ID 后用新验证码 vjbW 重触发 C 端账号登录，仍返回 401 账号或密码错误，随后 getTokenByUsername 报 [400] code:1300 服务器异常。排查确认验证码与密码已通过、异常发生在 common-framework 侧；该账号 SYS_USER.DEPT_ID=102240 但 SYS_USER_DEPT 关联数为 0，LoginUser.dept 仍为 null。根因未定位，怀疑 dept 装配依赖默认企业解析，或 common-framework 所查库与实际改动库不一致。",
  "ranges": "26-41",
  "source_extraction_id": "0e03d9354705414fa7483d7c75259816",
  "version": 1,
  "memory_type": "events"
}
-->