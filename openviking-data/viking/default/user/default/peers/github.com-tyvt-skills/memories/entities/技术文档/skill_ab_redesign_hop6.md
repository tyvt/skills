# skill A/B 评测重构 hop6 接续
这是 github.com-tyvt-skills 在 skill-ab-redesign 链接收 hop5 交接、核查 pilot 与结果文件、成本触顶后准备交接 hop7 的记录。

## 接续与文档
- chain_id=skill-ab-redesign，本跳 hop6；hop6 文档 `D:\plan\skills\HANDOFF-CHAIN-skill-ab-redesign-hop6-20261211-171630.md`，后续写 hop7 时间戳文档；已完整读 hop5 文档（54 行，第 9 节＝新会话第一步），回报目标与五项待办并确认三项选择（agentic harness/5 skill pilot/仅提交不推送）。
- 会话开始 P0-2 explore-outsource 门控再次触发；精确绝对路径已知，用 pwsh（Get-Content）读交接文档属豁免；读计划文件 `D:\plan\skills\session-5b962bbf-be0c-42f2-a4cf-3d5a9314ef43.md` 被 ORCHESTRATION_REQUIRED 拦，需 orchestrate op:full。
- 待办顺序/新会话第一步：回报目标待办、读第5节 chain meta 与第4节未完成项、确认三项选择、不重跑第3节；确认/收敛 pilot → score 聚合(ab-v2-score.json) → rubric(rubric-v2.json) → edit 定稿 REPORT-v2 第五节/标题状态 → 清产物+仅本地 commit；用 Get-CimInstance Win32_Process 查 PID 17052 并解析 ab-v2.json 的 .rows.Count，进程在则等、死且<360才重启后台。

## pilot 与验证
- 2026-12-11 复核：PID 17052 存活，命令行 python ...verify\harness_v2.py --pilot；pilot 约 17:05:06 启动。
- ab-v2.json mtime 仍为 2026-12-11 17:01:04、未落盘全量；pretty-print 共48行，文件行数不等于 ROWS，须解析 JSON 数组取实际 ROWS；harness 跑完才一次性 dump、中途不更新、勿重启，判活用 Win32_Process 不用 job_list，后台 Python stdout 缓冲导致 job_output 无中间输出不等于卡死。
- 监控作业 pwsh-42860dceaedb4f5a（tracked）每20s心跳、pilot完成后自动跑 score+rubric；17:15:39/17:15:59/17:16:19 iter1-3 均 alive=true、rows=2、running；pilot CPU约172s/8.5min wall、I/O-bound在网关、进度约24%。
- 验证状态：verify selftest14/14、golden16/16、py_compile、ParseFile=0 已通过（hop3）；harness/rubric dryrun 组合计数、smoke2调用+score聚合已通过（hop3）；网关健康（hop5 17:12）OK；score全量聚合/rubric/REPORT定稿/git commit 未执行。

## 约束、坑与待产出
- 工作目录 `D:\repository\skills\skill-ab-bench\`；完成判定：REPORT-v2 四臂成功率+CI+每 skill 四选一结论挂数据+仅本地提交；未完成项清空才回报链路终止、不排程；不重跑30卡/verify.py/golden16/harness/rubric/scorer。
- 三项确认不推翻；不改在用23个 SKILL.md/junction/preset，「需修描述」改 SKILL.md须单独确认，不重启 DSH；判据对象=产物/结构化值/轨迹（verify.py）、禁 expected_skill_behavior 子串正则/outcome_check 单通用词；json_type期望值用 `want`、`type`是判别式（已修勿回退）；交接只按 AGENTS.md P0（禁 maxHops、只看第4节清空与第9节达成，旧「上限10/hop≥10终止」作废）。
- 待产出/刷新 `results/ab-v2.json`（目标360行）、`results/ab-v2-score.json`、`results/rubric-v2.json`、`REPORT-v2.md`第五节；全量360勿前台静默直跑，后台+watchdog，限流用 `-Limit` 分批且注意分批 dump 覆盖，优先单进程跑完；不重跑旧276全量/旧 `cards-pilot.json`/`cards-full.json`。
- 复杂 PowerShell `@{...}` 管道给 ConvertTo-Json 易报错，复杂请求体写临时 .ps1（harness已改Python规避）；网关 spent=0、无 pricing、按 token 计费无金额熔断；harness工具为确定性 mock，报告须标注「任务产物可验证性受控对照」。

## hop6 末段交接 hop7
- 成本上限触发（>150k）、第4节仍非空，按 handoff P0 交接 hop7 而非继续轮询；此时 pilot 距完成约30分钟；交接时间戳 20261211-171630 / 20261211T171630；hop7 须先杀本会话监控作业避免竞态。
- 若再次触顶且第4节非空：写 `HANDOFF-CHAIN-skill-ab-redesign-hop7-<时间>.md` 并 `schedule_create`，DTSTART当前本地+10~20秒（Asia/Shanghai，Get-Date现算现用，≤30秒），RRULE:FREQ=DAILY;COUNT=1，target=new_once；hop7 prompt四项：文档路径、读第9节、chain meta（chain_id=skill-ab-redesign/hop=7/一句目标）、禁带 maxHops；排完确认新会话在列表最顶部再停手。

<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "skill_ab_redesign_hop6",
  "source_extraction_id": "1faf164258894a14afb6643894abd7eb",
  "peer_id": "github.com-tyvt-skills",
  "version": 6,
  "memory_type": "entities"
}
-->