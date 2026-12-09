# Summary
On 2026-12-09, token-bearing endpoints returned `{"code":401,"msg":"无效的Token"}` from `SecurityUtils.java:68`; the chain was `HeaderInterceptor.java:34` injecting login state and `TokenService.getLoginInfo()` querying `login_tokens:user:<uuid>` in server-side Redis. New and old tokens had no session key there, no token returned `令牌不能为空`, fake token returned 500, a third token beginning `682a876a` caused 15-second timeouts on remote and local calls, and the diagnosis was a token/session Redis mismatch rather than a business-code problem.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: ...配置加载零 403。注意：那次能起靠的是当时 hosts 把 `redis` 指向 127.0.0.1 + portproxy 转发，现已全部回滚删除。
14 | - 401 根因定位（本跳）：所有带 token 接口返回 `{"code":401,"msg":"无效的Token"}`（`SecurityUtils.java:68`），链路 `HeaderInterceptor.java:34` 注入登录态 → `TokenService.getLoginInfo()` 查 Redis `login_tokens:user:<uuid>`。新/旧 token 都无效=会话 key 不在服务端 Redis；无 token=`令牌不能为空`、假 token=500。诊断结论：token 会话与服务端 Redis 不匹配，非业务代码问题。
15 | - redis 改动回滚（本跳，按用户指示）：hosts 的 `127.0.0.1 redis` 行已删（无残留）、portproxy 6379→192.168.1.100:16379 规则已删。用户明确：本地启动不需要改任何本地 redis 相关东西。
16 | - 部署面板定位：`xishan-owner-h5/local`，port 8194，backend_gateway=`http://unlimited.c.h5.shimin.mobile.v0.wuguan.xishan.wuxi.dev.zhi.com`；nginx conf `D:/nginx/conf/env-sites/xishan-owner-h5-local....
...
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: ...当前无实例。
44 | - 401/卡住：带 token 接口曾全 401（会话 key 不在 Redis）；换第三 token `682a876a` 后所有带 token 接口 15s 超时挂住（远程+本地），无 token 秒回。用户已改 nacos redis 配置，待重启后复测。
45 | - 失败原因：删 redis 解析后 redissonClient 无法解析 `redis` 主机名 → 启动失败；用户改 nacos redis 为 192.168.1.12:6379（已验证可达），预期可解。...
...
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: ...55 | - 401 三种形态：无 token=`令牌不能为空`、假 token=500、会话不在 Redis=`无效的Token`；区分卡在哪层用无 token 对照。
56 |
57 | ## 新会话第一步...

<!-- MEMORY_FIELDS
{
  "event_name": "token_session_mismatch",
  "goal": "Diagnose token failures",
  "summary": "On 2026-12-09, token-bearing endpoints returned `{\"code\":401,\"msg\":\"无效的Token\"}` from `SecurityUtils.java:68`; the chain was `HeaderInterceptor.java:34` injecting login state and `TokenService.getLoginInfo()` querying `login_tokens:user:<uuid>` in server-side Redis. New and old tokens had no session key there, no token returned `令牌不能为空`, fake token returned 500, a third token beginning `682a876a` caused 15-second timeouts on remote and local calls, and the diagnosis was a token/session Redis mismatch rather than a business-code problem.",
  "ranges": "10-14,32-33,39",
  "source_extraction_id": "08c45e02e35d45adb5515a6730edba07",
  "version": 1,
  "memory_type": "events"
}
-->