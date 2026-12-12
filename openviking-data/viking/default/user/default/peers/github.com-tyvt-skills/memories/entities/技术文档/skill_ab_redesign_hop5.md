# skill A/B 评测重构 hop5 交接
这是 github.com-tyvt-skills 在 skill-ab-redesign 链 hop5 接续 hop4、确认全量 pilot 进程仍存活后因成本触顶准备交接 hop6 的记录；hop5 交接文档路径为 `D:\plan\skills\HANDOFF-CHAIN-skill-ab-redesign-hop5-20261211-171219.md`，hop1/hop2/hop3/hop4 同目录。

## 目标与确认
- chain_id=skill-ab-redesign；hop4 交接文档为 HANDOFF-CHAIN-skill-ab-redesign-hop4-20261211-1707.md，第 9 节＝新会话第一步。
- 原始目标：把 A/B 评测判据从文本命中改为任务成败+行为轨迹，四臂对照（A全文/B空/C瘦身/D错误版），每 skill bespoke 场景+多种子+报 CI，每 skill 四选一结论挂数据，报告诚实标注环境局限。
- 三项已确认不推翻：搭 agentic harness 真连网关；先跑 5 skill pilot；仅本地 git commit 不推送。
- 完成判定：5 skill pilot 的 REPORT-v2 产出（四臂成功率+CI+每 skill 四选一结论挂数据）+ 仅提交完成。
- 硬约束：不改在用 23 个 SKILL.md/junction/preset；「需修描述」要改 SKILL.md 须单独确认；不重启 DSH；禁用子串正则/单通用词判据，json_type 期望值用 want。

## pilot 状态确认
- ab-v2.json mtime=17:01:04、size=5853、ROWS=2，仍是 smoke，未落盘全量 360 行。
- 本会话 job_list 显示 no background jobs，但 OS 进程存活：PID 17052，命令行 python ...verify\harness_v2.py --pilot，创建于 2026-12-11 17:05:06；网关 GET http://127.0.0.1:3425/v1/models = OK。
- harness_v2.py 只在全部调用完成后一次性 dump ab-v2.json（:153-157），中途行数不更新；2 行不等于进程死亡，不要重跑。
- 结论：进程存活，不重启；会话切换只丢 job 跟踪、不杀 OS 进程，判活须查 OS 进程与结果文件行数。

## 未完成与交接
- hop4 第 4 节 5 项未完成：确认/收敛 pilot、score 聚合（ab-v2-score.json）、rubric（rubric-v2.json）、edit 定稿 REPORT-v2 第五节、清产物+仅本地 commit。
- 本会话等效成本达 157k（>150k）触顶，需写 hop5 交接并用 schedule_create 排 hop6：DTSTART 当前本地+10~20 秒（Asia/Shanghai，≤30 秒），RRULE:FREQ=DAILY;COUNT=1，target=new_once。
- 工作目录 D:\repository\skills\skill-ab-bench\；计划 `D:\plan\skills\session-5b962bbf-be0c-42f2-a4cf-3d5a9314ef43.md`（approved_sha256=6f6d9c3603cf6bddde85a0af3619d33561a5169ebe92a5872823bccdae91dd70）。

<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "skill_ab_redesign_hop5",
  "source_extraction_id": "77fed3c00fbf4dc693e93b9217b75c68",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->