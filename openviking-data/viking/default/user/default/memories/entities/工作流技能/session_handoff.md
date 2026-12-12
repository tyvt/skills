# session-handoff
session-handoff 是成本超预算前把状态落成本地交接文档、排定新会话接续的技能，只交接、不替新会话干活。

## 触发与边界
- 触发任一：cost-meter 等效成本超阈值或单步未命中>10k「极高」、reasoning-watchdog 连续纯推理、步数≥150、每步未命中>10k、用户明示交接/换会话/成本超了/接不上就开新的；精确判定用 handoff-policy.mjs 的 shouldHandoff()。上下文压力不作触发（1301 会话中压力>60%触发 0 次、最高 51%，死阈值）。
- 只在步骤边界交接；commit/build/测试进行中、前端验证门（截图未出或用户未确认）、ask 等待中、工具调用返回前禁止；未进入可验证态阶段不受前端验证门限制，但须在第 7 节写验证状态与失败原因；命中触发但处于禁止态时先完成当前原子动作，下个边界再启动。
- 每次会话只交接一次，排程已建不重复建；第 9 节仅为下一跳起始建议——若其项刚完成、成本约 200k 远低于 1.00M 且用户明确「确认接续」，不提前交接，继续当前会话剩余 P0 项。

## 载荷与文件
- 资源根 `C:/Users/Administrator/.dsh/skills/session-handoff`，相对路径按此解析、按需加载；token-guard 仅留前 2500 字时按给定步骤执行、不整篇重读；截断正文/日志用 p0_log_read 窄读（2000 字符/40 行）；`.md` 文本读取，read_image 仅 PNG/JPEG/WebP/GIF。
- 交接文档写 `D:/plan/<workspace>/HANDOFF-CHAIN-<chain_id>-hop<N>-<yyyyMMdd-HHmm>.md`（等价 `D:\plan\<工作区目录名>\...`），write 新建不覆盖、目录缺失先建；下一跳计划门前设 frontmatter `approved_sha256`、`status:approved`、`human_confirmed:true`。
- chain_id 为任务名稳定串（去空格、留中文与字母数字），同链共用、首次 hop=1、新会话 +1；skill 默认 maxHops 取 cost-meter `maxHandoffHops`=10、hop≥maxHops 终止。
- 九节标题：交接原因与阈值证据、原始目标、已完成、未完成、关键决策与约束、文件锚点、验证状态、已知坑与禁止重做、新会话第一步；只写事实证据、每条带路径/行号/命令；第 5 节首行填 chain_id、hop、maxHops、原始目标（第 2 节逐字）、完成判定；第 9 节首句先回报目标与待办。

## 排程与接续
- 写完载荷调 schedule_create（参数不缺省）：prompt 写明读交接文档绝对路径、按第 9 节接续、先回报目标待办、不重跑已完成项、文档与上下文冲突以文档为准；title「接续 <任务名>（成本交接·hop<N>/<M>）」；rrule `DTSTART;TZID=Asia/Shanghai:<当前+10~20秒>`（skill 亦记 yyyyMMddTHHmmss 本地时刻，Get-Date 现算、≤30 秒）+ `RRULE:FREQ=DAILY;COUNT=1`；target new_once。
- skill 默认第 9 节首动作读第 5 节 chain 元信息、第 4 节空或 hop≥maxHops 即回报终止且不排下一跳；2026-12-11 确认 AGENTS.md P0 下不设 maxHops、禁标「最后一跳」，prompt 仅四项，终止只看第 4 节空或第 9 节达成。
- schedule_create 拒绝非严格未来 DTSTART（not_future）；调用前 Get-Date 现算留缓冲（2026-12-10 见 174428 失败、174527 成功）。

## 已知坑
- `git-ab.mjs --fetch` 无网络失败，本地 ahead/behind 省略 `--fetch`；绝不 `git add -A`。
- `ALL_DATA` 非 window 全局；`agent-browser select @e3` 对 930955 无效、用完整标签。
- 抽查召回不回先查 write 路径（`extract_decisions.py:228`）再查 scope（`--scope`/NARROW_SCOPE），不先疑索引；基线 find_count=12、rerank 14→1。

<!-- MEMORY_FIELDS
{
  "category": "工作流技能",
  "name": "session_handoff",
  "source_extraction_id": "7025b825e4d04d40a006ef44571171b2",
  "version": 3,
  "memory_type": "entities"
}
-->