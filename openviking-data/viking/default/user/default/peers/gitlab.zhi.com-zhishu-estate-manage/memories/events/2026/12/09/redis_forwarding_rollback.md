# Summary
On 2026-12-09, per the user's instruction that local startup needs no local redis changes, the hosts 127.0.0.1 redis line and the portproxy 6379 to 192.168.1.100:16379 rule were removed.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: ...新/旧 token 都无效=会话 key 不在服务端 Redis；无 token=`令牌不能为空`、假 token=500。诊断结论：token 会话与服务端 Redis 不匹配，非业务代码问题。
15 | - redis 改动回滚（本跳，按用户指示）：hosts 的 `127.0.0.1 redis` 行已删（无残留）、portproxy 6379→192.168.1.100:16379 规则已删。用户明确：本地启动不需要改任何本地 redis 相关东西。
16 | - 部署面板定位：`xishan-owner-h5/local`，port 8194，backend_gateway=`http://unlimited....

<!-- MEMORY_FIELDS
{
  "event_name": "redis_forwarding_rollback",
  "goal": "Roll back redis forwarding",
  "summary": "On 2026-12-09, per the user's instruction that local startup needs no local redis changes, the hosts 127.0.0.1 redis line and the portproxy 6379 to 192.168.1.100:16379 rule were removed.",
  "ranges": "18-19",
  "source_extraction_id": "7377997352ab4d3ab84153c91f4d2a10",
  "version": 1,
  "memory_type": "events"
}
-->