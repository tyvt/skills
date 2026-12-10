# session-handoff（实体记录）
session-handoff 是“成本超预算自动交接”技能：预算触顶前落盘状态并排定新会话接续，只交接，不替新会话干活。

## 描述与资源
- 资源基础目录 `C:\Users\Administrator\.`；`dsh\skills\session-handoff` 按该目录解析，引用资源按需加载。
- token-guard 截断正文时只保留前 2500 字，按已给步骤执行，不为补全文整篇重读。

## 触发条件
- `[cost-meter]` 等效成本超阈值预警、单步未命中 >10k 的「极高」提示触发交接。
- `[reasoning-watchdog]` 连续纯推理步告警触发交接。
- 步数 >=150 或每步未命中（uncachedInputTokens / steps）>10k 触发；上下文压力不再作为触发条件。
- 压力死阈值依据：1301 个历史会话中压力 >60% 触发 0 次、最高 51%；精确判定用 `handoff-policy.mjs` 的 `shouldHandoff()`，勿凭感觉。
- 用户明示交接、换会话、成本超了、接不上就开新的也触发。

## 执行护栏
- 仅步骤边界执行；commit/build/测试进行中、前端验证门（截图未出、用户未确认）、ask 等待中、工具调用返回前禁止交接。
- 前端验证门仅限可验证态；纯分析、规划、尚无生产产物等非可验证阶段可正常交接。载荷第 7 节须写 build/test/产物证据路径、验证状态（已通过/失败/未验证/未执行）及失败原因、未执行项原因；验证门只管提交/回写，不因未验证通过拒绝交接。
- 命中触发但处于禁止状态时，先完成当前原子动作，再到下一边界启动。
- 一会话仅交接待办一次；排程已建不重复建；载荷只写事实与证据、不写推理，每条带路径、行号或命令。

## 载荷与排程
- 载荷路径 `D:\plan\<工作区目录名>\HANDOFF-CHAIN-<chain_id>-hop<N>-<yyyyMMdd-HHmm>.md`；用 `write` 新建、不覆盖同名，目录不存在先建。
- 九节固定标题：交接原因与阈值证据、原始目标、已完成、未完成、关键决策与约束、文件锚点、验证状态、已知坑与禁止重做、新会话第一步；`chain_id` 为任务名稳定串（去空格、保留中文与字母数字、同链各跳共用，首次 hop=1、之后读取并 +1），`maxHops` 默认 10（取 cost-meter `maxHandoffHops`）。
- 第 5 节首行必填 `chain_id=<稳定串>`、`hop=<N>`、`maxHops=<M>`、原始目标逐字和完成判定（可客观核验的收尾条件）；新会话第一步 ≤3 条可执行动作且先回报目标与待办，首动作读第 5 节 chain 元信息；第 4 节为空或 hop≥maxHops 则报链路终止且不排下一跳。
- 写完载荷调用 `schedule_create`：prompt、title、rrule、target="new_once" 不得缺省；prompt 要按第 9 节接续、读 HANDOFF 绝对路径、先报目标与待办、不重跑已完成、冲突以文档为准并说明、含 chain_id/第 N 跳/上限 M、按未完成项与跳数决定 hop+1 或终止；title 为 `接续 <任务名>（成本交接·hop<N>/<M>）`；`DTSTART` 用 `Get-Date -Format 'yyyyMMddTHHmmss'` 现算本地时刻加约 10–20 秒（`TZID=Asia/Shanghai`，总计 ≤30 秒），并设 `RRULE:FREQ=DAILY;COUNT=1`。

<!-- MEMORY_FIELDS
{
  "category": "技能",
  "name": "session_handoff",
  "source_extraction_id": "b3538503255141b890627072a37f9726",
  "peer_id": "github.com-tyvt-fund",
  "version": 2,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "技能",
  "name": "session_handoff",
  "source_extraction_id": "b3538503255141b890627072a37f9726",
  "peer_id": "github.com-tyvt-fund",
  "version": 2,
  "memory_type": "entities"
}
-->