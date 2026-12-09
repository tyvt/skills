# session-handoff 技能
用于在预算触顶等触发条件下把任务状态写入本地交接文档，并排定新会话接续，避免上下文丢失导致任务中断。

## 定位与路径
- 技能基础目录为 `C:\Users\Administrator\.`；相对路径 `dsh\skills\session-handoff` 需先按基础目录解析，并只在需要时加载引用资源。
- 交接文档落盘路径格式为 `D:\plan\<工作区目录名>\HANDOFF-CHAIN-<chain_id>-hop<N>-<yyyyMMdd-HHmm>.md`，用 `write` 新建，不覆盖同名文件，目录不存在先创建。
- `chain_id` 是任务名稳定串，去空格并保留中文、字母和数字；同一任务链各跳共用，首次交接 `hop=1`，之后由新会话读取并加一。
- `maxHops` 默认 10，取 cost-meter 的 `maxHandoffHops`；`hop>=maxHops` 时终止链路，不再排程。

## 触发与护栏
- 触发条件包括 `[cost-meter]` 成本阈值预警或单步未命中超过 10k 的「极高」提示、`[reasoning-watchdog]` 连续纯推理步告警、步数达到或超过 150、每步未命中超过 10k，以及用户明示交接、换会话、成本超了或接不上就开新的。
- 上下文压力不再作为触发条件；1301 个历史会话中压力超过 60% 触发 0 次，最高 51%；每步未命中按 `uncachedInputTokens / steps` 计算，精确判定应使用 `handoff-policy.mjs` 的 `shouldHandoff()`，不凭感觉。
- 只在步骤边界交接；commit、build、测试进行中、前端验证门中截图未出或用户未确认、ask 等待中、工具调用返回前禁止交接。
- 前端验证门仅适用于已进入可验证态的 UI、页面、交互改动或需要出图与用户确认的环节；纯分析、规划、尚无生产产物等阶段可交接，但必须携带当前验证状态与失败原因。
- 命中触发但正处于禁止状态时，先完成当前原子动作，再在下一个步骤边界启动；一个会话只交接待办一次，排程已建则不重复建。

## 交接载荷
- 载荷固定九节且顺序为：`## 交接原因与阈值证据`、`## 原始目标`、`## 已完成`、`## 未完成`、`## 关键决策与约束`、`## 文件锚点`、`## 验证状态`、`## 已知坑与禁止重做`、`## 新会话第一步`；载荷只写事实与证据，不写推理过程，每条带路径、行号或命令。
- 第 5 节首行必须写链式续接元信息：`chain_id=<稳定串>`、`hop=<N>`、`maxHops=<M>`、`原始目标=<第2节逐字>`、`完成判定=<可客观核验的收尾条件>`。
- 第 1 节写触发类型及 cost-meter、压力原文；第 2 节逐字写用户原始目标与验收口径；第 3 节每项带文件行号或命令证据；第 4 节按优先级列未完成待办。
- 第 6 节写已改或待改文件行号、关联计划文件路径及 `approved_sha256`；第 7 节写 build、test、产物证据路径，未执行项写原因，并如实标明通过、失败、未验证或未执行。
- 第 8 节写已试错失败路径和不要重复的宽搜、整读；第 9 节写不超过 3 条可执行动作，首句先回报目标与待办，第一动作必须读第 5 节 chain 元信息。

## 排程与限制
- 写完载荷后调用 `schedule_create`，参数不得缺省；`prompt` 要求读取交接文档第 9 节接续，先回报目标与待办，不要重跑已完成项，冲突时以文档为准并说明。
- 新会话按 chain 续接：未完成项非空且再次触顶时继续按本 skill 交接下一跳；未完成项为空或 `hop>=maxHops` 时回报链路终止且不排程。
- `title` 格式为 `接续 <任务名>（成本交接·hop<N>/<M>）`，`target` 为 `new_once`。
- `rrule` 使用 `DTSTART;TZID=Asia/Shanghai:<当前+10~20秒，Get-Date现算现用，≤30秒>\nRRULE:FREQ=DAILY;COUNT=1` 格式；DTSTART 用 `Get-Date -Format 'yyyyMMddTHHmmss'` 现算现用，总计不超过 30 秒，且必须严格晚于当前时间。
- `[token-guard]` 表示技能正文已截断，只保留前 2500 字，按已给出的步骤执行，不为补全文整篇重读。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-homeland-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited",
  "category": "技能文档",
  "name": "session_handoff",
  "source_extraction_id": "3268c3cafe8043ba8114b10a11e6caff",
  "version": 1,
  "memory_type": "entities"
}
-->