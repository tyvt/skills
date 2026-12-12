# session-handoff 成本超预算自动交接
github.com-tyvt-skills 的 DSH 技能：成本或步数触顶前落盘九节 HANDOFF-CHAIN 交接文档并排定新会话接续，只交接状态、不替新会话干活。

## 触发与边界
- 精确判定用 `handoff-policy.mjs` 的 `shouldHandoff()`；触发覆盖成本预警、推理/步数告警和用户明示换会话，上下文压力属死阈值不触发（1301 会话压力>60%触发0次，最高51%）。
- 仅在步骤边界交接；commit/build/测试进行中、可验证态前端验证门（UI/页面/交互；截图未出或用户未确认）、ask 等待中、工具返回前禁止；命中禁止态先完成当前原子动作。
- 纯分析/规划/无生产产物可交接，但须记录验证状态与失败原因；验证门只管提交/回写，不因未验证通过拒绝如实交接。
- 一会话只交接一次，排程已建不重复建；P0/实操约束覆盖默认 maxHops：链式续接禁设 hop 上限、禁标末跳，终止只看未完成项清空。

## 载荷与续接
- 落盘 `D:\plan\<工作区目录名>\HANDOFF-CHAIN-<chain_id>-hop<N>-<yyyyMMdd-HHmm>.md`：write 新建不覆盖、目录不存在先建；chain_id 为任务名稳定串（去空格、保留中文与字母数字）同链共用，首次 hop=1、新会话读后+1。
- maxHops 默认10（cost-meter `maxHandoffHops`），hop≥maxHops 终止不排程；九节逐字固定：交接原因与阈值证据、原始目标、已完成、未完成、关键决策与约束、文件锚点、验证状态、已知坑与禁止重做、新会话第一步。
- 载荷只写事实/证据且每条带路径/行号/命令；第5节首行必填 `chain_id=<稳定串>`、`hop=<N>`、`maxHops=<M>`、`原始目标=<第2节逐字>`、`完成判定=<可客观核验的收尾条件>`；新会话先读第5节，第4节未完成为空或 hop≥maxHops 则终止不排下一跳，否则排 hop+1。

## 排程与资源
- `schedule_create` 参数不得缺省：prompt 含交接文档绝对路径、按第9节接续、先回报目标与待办、不重跑已完成、冲突以文档为准并说明、chain 元信息；title 为「接续 <任务名>（成本交接·hop<N>/<M>）」，target=new_once，`RRULE:FREQ=DAILY;COUNT=1`。
- DTSTART 用 `Get-Date -Format 'yyyyMMddTHHmmss'` 现算当前+10~20秒，配 `TZID=Asia/Shanghai`，总计≤30秒且严格晚于现在；`not_future` 报错表示 DTSTART 未严格晚于当前，用 Get-Date 重算后再排程。
- 基目录 `C:\Users\Administrator\.`；`dsh\skills\session-handoff` 解析为 `C:\Users\Administrator\.dsh\skills\session-handoff`，引用资源按需加载；token-guard 截断正文到前2500字时按已给步骤执行、不整篇重读。

<!-- MEMORY_FIELDS
{
  "category": "技能规则",
  "name": "session_handoff",
  "source_extraction_id": "fe9f8e34d84d47f3a50e32758cd09f8c",
  "peer_id": "github.com-tyvt-skills",
  "version": 6,
  "memory_type": "entities"
}
-->