# session-handoff（实体记录）
该技能用于成本超预算自动交接：在预算触顶前把状态落成本地文档，并排定新会话接续，避免上下文丢失导致任务中断；只交接，不替新会话干活。
## 用途与产物
- 落盘路径为 `D:\plan\<工作区目录名>\HANDOFF-CHAIN-<chain_id>-hop<N>-<yyyyMMdd-HHmm>.md`，新建文件不覆盖同名人，目录不存在先建。
- `chain_id` 是任务名稳定串（去空格、保留中文与字母数字），同一任务链各跳共用；首次交接 `hop=1`，之后由新会话读取并加一。
- `maxHops` 默认 10（取 cost-meter `maxHandoffHops`）；`hop>=maxHops` 即终止链路、不再排程。
## 触发条件
- `[cost-meter]` 等效成本超阈值预警，或单步未命中超过 10k 的「极高」提示会触发。
- `[reasoning-watchdog]` 连续纯推理步告警，或步数达到 150、每步未命中超过 10k 会触发。
- 上下文压力不作为触发条件：1301 个历史会话中压力超过 60% 触发 0 次，最高 51%；精确判定用 `handoff-policy.mjs` 的 `shouldHandoff()`。
- 用户明示交接、换会话、成本超了或接不上就开新的也会触发。
## 交接载荷
- 载荷固定九节：交接原因与阈值证据、原始目标、已完成、未完成、关键决策与约束、文件锚点、验证状态、已知坑与禁止重做、新会话第一步。
- 第 5 节首行必填链式元信息：`chain_id=<稳定串>`、`hop=<N>`、`maxHops=<M>`、`原始目标=<第2节逐字>`、`完成判定=<可客观核验的收尾条件>`。
- 第 7 节必须携带已通过、失败、未验证或未执行等验证状态及失败原因；验证门只管是否允许提交或回写，不阻止如实交接。
- 第 9 节第一动作必须读第 5 节 chain 元信息；若未完成为空或 `hop>=maxHops`，回报链路终止且不排下一跳，否则才排 `hop+1`。
## 护栏与排程
- 只在步骤边界交接；commit、build、测试进行中，前端验证门，ask 等待中和工具调用返回前禁止交接。
- 未进入可验证态的阶段可正常交接，但须在第 7 节携带当前验证状态与失败原因；已进入可验证态时前端验证门禁止交接。
- 一会话只交接待办进行一次，排程已建则不重复建。
- 写完载荷后调用 `schedule_create` 排定 `new_once`：prompt 要求读取 HANDOFF 绝对路径、先回报目标与待办、冲突以文档为准，并按未完成项和 hop 上限决定是否继续；DTSTART 用 `TZID=Asia/Shanghai` 且取本地当前时刻后约 10–20 秒，RRULE 为 `FREQ=DAILY;COUNT=1`。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited",
  "category": "会话交接技能",
  "name": "session_handoff",
  "source_extraction_id": "9cf498f9874a4959a390798605ce5b74",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited",
  "category": "会话交接技能",
  "name": "session_handoff",
  "source_extraction_id": "9cf498f9874a4959a390798605ce5b74",
  "version": 1,
  "memory_type": "entities"
}
-->