# Summary
On 2026-12-09, following the user's instruction that local startup should not require local Redis changes, the `127.0.0.1 redis` hosts line and portproxy rule forwarding `6379` to `192.168.1.100:16379` were deleted with no residue.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: ...新/旧 token 都无效=会话 key 不在服务端 Redis；无 token=`令牌不能为空`、假 token=500。诊断结论：token 会话与服务端 Redis 不匹配，非业务代码问题。
15 | - redis 改动回滚（本跳，按用户指示）：hosts 的 `127.0.0.1 redis` 行已删（无残留）、portproxy 6379→192.168.1.100:16379 规则已删。用户明确：本地启动不需要改任何本地 redis 相关东西。
16 | - 部署面板定位：`xishan-owner-h5/local`，port 8194，backend_gateway=`http://unlimited....
...
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: ...33 | - `bootstrap.yml:18-35`：nacos discovery/config namespace + shared-configs（含 shared-redis.yml）。...
...
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: 我先回报本链接到的目标与待办（以文档为准），再继续执行——按提醒要求不重跑已完成项。

**目标与待办（来自 hop2 交接文档）**
- 目标：本地启动 zhi2-autonomy（9606），以 `zhi2-autonomy` 注册 nacos namespace `wuxi-xishan-benefit`，供用户测 `decisionId=2130548898501509120` 决策记录可见；并诊断「部署还是不对」。
- chain：`本地启动zhi2-autonomy注册nacos`，本跳 hop=3/10。
- 第 4 节未完成项（非空 → 继续，不终止）：
  1. 重启并验证本地服务（PID 5072 已杀、9606 无监听；nacos redis 已改 `192.168.1.12:6379`，已验证 OPEN）
  2. 重启后请用户用网关 curl 复测带 token 接口
  3. 最终验收 `decisionRangeIds` 非空
- 不重跑：代码上线、nacos 凭据/namespace 修正、401 根因定位、redis hosts+portproxy 回滚、部署面板定位——均已完成。
- 冲突核对：文档称「服务当前停止」，与我上下文无相反事实，以文档为准。

先窄读第 6 节拿到确切重启命令，避免凭记忆拼参数。

<!-- MEMORY_FIELDS
{
  "event_name": "redis_workaround_removed",
  "goal": "Remove local Redis workaround",
  "summary": "On 2026-12-09, following the user's instruction that local startup should not require local Redis changes, the `127.0.0.1 redis` hosts line and portproxy rule forwarding `6379` to `192.168.1.100:16379` were deleted with no residue.",
  "ranges": "12-13,25,45",
  "source_extraction_id": "08c45e02e35d45adb5515a6730edba07",
  "version": 1,
  "memory_type": "events"
}
-->