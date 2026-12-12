# session-handoff 技能
session-handoff 是成本/步数超预算时把状态落成本地文档并排定新会话接续的技能，只交接，不替新会话干活。

## 触发条件
- 命中任一即启动：cost-meter 等效成本超阈值或单步未命中 >10k 的「极高」提示。
- reasoning-watchdog 连续纯推理步告警；步数 >=150 或每步未命中 uncachedInputTokens/steps >10k。
- 用户明示交接、换会话、成本超了、接不上就开新的。
- 精确判定用 handoff-policy.mjs 的 shouldHandoff()，勿凭感觉；上下文压力不再作为触发条件（1301 个历史会话中压力>60%触发0次，最高51%，属死阈值）。

## 护栏
- 只在步骤边界执行；commit/build/测试进行中、前端验证门（截图未出、用户未确认）、ask 等待中、工具调用返回前禁止交接。
- 前端验证门仅限已进入可验证态（UI/页面/交互改动、需出图与用户确认）；未进入可验证态可交接，但载荷第7节须携带验证状态与失败原因。
- 命中触发但处于禁止状态时先完成当前原子动作，再在下一步边界启动。
- 一会话只交接待办进行一次；排程已建则不重复建。

## 交接载荷
- 落盘路径 `D:\plan\<工作区目录名>\HANDOFF-CHAIN-<chain_id>-hop<N>-<yyyyMMdd-HHmm>.md`，用 write 新建、不覆盖同名、目录不存在先建。
- chain_id 为任务名稳定串（去空格、保留中文与字母数字），同一链各跳共用；首次 hop=1，此后由新会话从文档读取并+1；maxHops 默认10，hop>=maxHops 终止链路。
- 九节固定标题依次为：交接原因与阈值证据、原始目标、已完成、未完成、关键决策与约束、文件锚点、验证状态、已知坑与禁止重做、新会话第一步；只写事实与证据，每条带路径/行号/命令。
- 第5节首行必填 chain_id、hop、maxHops、原始目标（第2节逐字）、完成判定；第7节必须携带已通过/失败/未验证/未执行及失败原因，验证门不阻止如实交接。
- 第9节≤3条可执行动作，首句先回报目标与待办；第一动作必须读第5节 chain 元信息，若第4节为空或 hop>=maxHops 则链路终止且不排下一跳。

## 排定新会话
- 写载荷后调用 schedule_create，参数不得缺省；prompt 指定读取 HANDOFF 绝对路径按第9节接续，先回报目标与待办、不重跑已完成项、文档冲突以文档为准并说明。
- prompt 还需给出 chain_id、hop=N、上限 M；未完成非空且再次触顶则交接 hop=N+1，未完成为空或 hop>=M 则终止不排程。
- title 形如「接续 <任务名>（成本交接·hopN/M）」；rrule 用 `DTSTART;TZID=Asia/Shanghai:<当前+10~20秒，Get-Date现算现用，≤30秒>\nRRULE:FREQ=DAILY;COUNT=1`，target=new_once。
- DTSTART 取当前本地时刻+约10–20秒，必须严格晚于当前；具体例子：20261211T224233 对应 2026-12-11T22:42:33+08:00。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "session_handoff",
  "source_extraction_id": "1634821a7a2b415bb4bf06e7d143e021",
  "version": 1,
  "memory_type": "entities"
}
-->