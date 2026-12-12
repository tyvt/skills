# Summary
2026-12-11 18:56:48 与 18:57:23，presale 的 getUserResult 连续两次返回 500，POST http://common-framework/system/user/getByUserName 报 503「Load balancer does not contain an instance for the service common-framework」，确认 common-framework 服务实例已从 Nacos 掉线，C 端登录 token 200 验证因此受阻。
# 2026-12-11 (Friday) ChatLog:
**user [peer=D--repository----------H5]**: ...2026-12-11 18:56:48.569 [http-nio-9213-exec-9] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,74] - [CEND-LOGIN-DEBUG] getUserResult code=500 msg=获取用户失败:[503] during [POST] to [http://common-framework/system/user/getByUserName] [RemoteUserService#getUserInfo(SysUser,String)]: [Load balancer does not contain an instance for the service common-framework] dataNull=true
2026-12-11 18:56:48.569 [http-nio-9213-exec-9] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,81] - [CEND-LOGIN-DEBUG] remote userNull=true remote password=[REDACTED]
**assistant [peer=D--repository----------H5]**: **新情况**：这次 `getUserInfo` 返回 500 `Load balancer does not contain an instance for the service common-framework` —— common-framework 服务实例从 Nacos 掉线了！这解释了为什么之前 `getTokenByUsername` 返回 400/1300（服务半死）以及现在 500。

服务发现问题是外部依赖波动。之前 18:48/18:53 时 common-framework 还活着（getUserInfo code=200）。我需要等它恢复，或确认它是否稳定。先看 Nacos 里 common-framework 实例状态和 presale 能否再连上。

稍等重试一次（服务可能瞬时抖动）。先查 common-framework 服务健康。
...
**user [peer=D--repository----------H5]**: ...2026-12-11 18:56:48.569 [http-nio-9213-exec-9] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,74] - [CEND-LOGIN-DEBUG] getUserResult code=500 msg=获取用户失败:[503] during [POST] to [http://common-framework/system/user/getByUserName] [RemoteUserService#getUserInfo(SysUser,String)]: [Load balancer does not contain an instance for the service common-framework] dataNull=true
2026-12-11 18:56:48.569 [http-nio-9213-exec-9] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,81] - [CEND-LOGIN-DEBUG] remote userNull=true remote password=[REDACTED]
2026-12-11 18:57:23.176 [http-nio-9213-exec-5] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,74] - [CEND-LOGIN-DEBUG] getUserResult code=500 msg=获取用户失败:[503] during [POST] to [http://common-framework/system/user/getByUserName] [RemoteUserService#getUserInfo(SysUser,String)]: [Load balancer does not contain an instance for the service common-framework] dataNull=true
2026-12-11 18:57:23.176 [http-nio-9213-exec-5] WARN  c.z.p.l.c.s.i.CendLoginService - traceId[] parentSpanId[] spanId[] - [login,81] - [CEND-LOGIN-DEBUG] remote userNull=true remote password=[REDACTED]
**assistant [peer=D--repository----------H5]**: 确认：**common-framework 服务实例已从 Nacos 掉线**（连续两次 503 `Load balancer does not contain an instance`）。这是外部依赖故障，不是本 worktree 代码/数据能修复的——即使我补了 dept_id，服务不在线也无法验证 token 200。

成本已严重触顶。当前状态需要如实交接：本跳取得了**决定性进展**（彻底推翻 hop26 假设、定位真正卡点），但 token 200 验证被外部服务掉线阻塞。按交接规则写 hop27 交接文档并排下一跳。

先确认 worktree 当前改动状态（仅 debug 打点），供交接记录。

<!-- MEMORY_FIELDS
{
  "event_name": "common-framework服务从Nacos掉线",
  "goal": "记录服务掉线故障",
  "summary": "2026-12-11 18:56:48 与 18:57:23，presale 的 getUserResult 连续两次返回 500，POST http://common-framework/system/user/getByUserName 报 503「Load balancer does not contain an instance for the service common-framework」，确认 common-framework 服务实例已从 Nacos 掉线，C 端登录 token 200 验证因此受阻。",
  "ranges": "31-33,45-49",
  "source_extraction_id": "46131dc9babb451fb3bea66ca117edca",
  "version": 1,
  "memory_type": "events"
}
-->