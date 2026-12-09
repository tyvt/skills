# Summary
On 2026-12-09, the user requested local startup of the zhi2-autonomy service and registration to Nacos so they could test decision record visibility; they later reported that deployment was still not correct.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: ...当前处于步骤边界（用户刚改完 nacos redis 配置、待重启验证），非 build/commit 进行中，可交接。
5 |
6 | ## 原始目标
7 | 用户原话：「本地启动zhi2-autonomy服务，注册到nacos，我要测试一下」→「我部署了还是不对」。验收口径：本地 zhi2-autonomy 9606 启动、以 `zhi2-autonomy` 注册 nacos namespace `wuxi-xishan-benefit`，用户可测 `decisionId=2130548898501509120` 决策记录可见；...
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
  "event_name": "local_startup_requested",
  "goal": "Start autonomy locally",
  "summary": "On 2026-12-09, the user requested local startup of the zhi2-autonomy service and registration to Nacos so they could test decision record visibility; they later reported that deployment was still not correct.",
  "ranges": "4-5,45",
  "source_extraction_id": "08c45e02e35d45adb5515a6730edba07",
  "version": 1,
  "memory_type": "events"
}
-->