# skill A/B 评测重构项目
github.com-tyvt-skills 在 DSH 工作区的 skill A/B 评测重构任务；交接链 chain_id=skill-ab-redesign，按 AGENTS.md P0 不设最大跳数，旧 maxHops=10 已否决，只看第 4 节是否清空与第 9 节目标是否达成。

## 目标与判据
- 原始目标：把 A/B 判据从文本命中改为任务成败（可 verify）+行为轨迹；禁用 expected_skill_behavior 子串正则与 outcome_check 单通用词。
- 四臂对照：A全文/B空/C瘦身/D错误版（每 skill 一类：脚本名错/约束反/触发过宽）；判据对象=产物/结构化值/轨迹，委托 verify.py。
- 每 skill 用 bespoke 差异化场景、多种子 seed=[11,22,33]、报 Wilson 95% CI；四选一结论挂数据（保留全文/瘦身为 C/需修描述指出句/建议删除），报告须诚实标注环境局限。

## 已确认决策与硬约束
- 三项确认（不得推翻）：env=最小 agentic harness（真连网关，tool_calls 已证可行）、scope=先跑 5 skill pilot、commit=仅提交本地不推送。
- 硬约束：不改在用 23 个 SKILL.md/junction/preset；「需修描述」要改 SKILL.md 须单独确认；不重启 DSH。
- 完成判定：REPORT-v2（四臂成功率+CI+每 skill 结论挂数据）+仅本地提交完成，或用户明示叫停。

## 产物与技术事实
- 代码位于 `D:/repository/skills/skill-ab-bench/`：cards-v2.json（5 skill×6 卡=30 卡，正例三档+3 近邻负例）、arms-v2.json（四臂）、verify/verify.py、golden.json、score_v2.py、harness_v2.py、rubric_score.py。
- verify.py 已修 json_type bug：期望类型键用 `want`（`type` 被判别式占用）；selftest 14/14、golden 16/16 通过；harness/rubric/scorer dryrun 与 smoke 跑通聚合。
- harness 用确定性 mock 工具，报告须标注「任务产物可验证性受控对照」，不冒充真实环境成功率；网关 spent=0、按 token 计费且无金额熔断。

## 已知坑与禁止重做
- 不要重跑旧 276 全量 / 旧 `cards-pilot.json` / `cards-full.json`（判据失真）；不要退回文本子串判据。
- 全量 360 调用勿前台静默直跑：后台+watchdog 半分钟读状态；网关限流用 `-Pilot -Limit N` 分批，注意分批 dump 覆盖，优先单进程跑完。
- PowerShell 复合 `@{...}` 管道给 ConvertTo-Json 易报错，复杂请求体写临时 .ps1（harness 已改 Python 规避）。
- 探索先派只读子代理；文件集中在 skill-ab-bench 单目录用窄 pwsh/glob，主会话裸 grep/glob 工作区根会被 agent-guard 拦。

<!-- MEMORY_FIELDS
{
  "category": "项目",
  "name": "skill_ab_bench",
  "source_extraction_id": "77fed3c00fbf4dc693e93b9217b75c68",
  "peer_id": "github.com-tyvt-skills",
  "version": 4,
  "memory_type": "entities"
}
-->