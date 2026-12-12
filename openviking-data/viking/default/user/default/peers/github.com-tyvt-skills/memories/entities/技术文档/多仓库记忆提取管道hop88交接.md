# 多仓库记忆提取管道 hop88 交接
github.com-tyvt-skills 的多仓库记忆提取管道链于 2026-12-11 22:49–22:52（管线本地）接续 hop87 第9节执行 hop88 判活与召回抽查，仍处 phase1 守候未收敛，未起第二写进程。

## 承接与目标
- 由 hop87 交接第9节定时接续触发；hop87 未完成项非空（phase1-wait-prior、writer 25360 存活、counts=2909 未收敛）转 hop88；不设 maxHops。
- hop87 交接已落盘并排程 hop88：schedule-eefe375d-58ce-44bb-a9c2-e441a1c926d8 @2026-12-11 22:49:56 Shanghai target=new。
- 原始目标：逐仓决策记忆全量补提至 written=0 收敛；每批 agent_recall_rerank 抽查；recall_diagnose 每3–5批。
- 本跳纯判活+抽查：未改仓库代码、未起第二写进程、未提交、构建未执行；禁重跑 hop18–86 判活与守候契约、hop67 recall_diagnose（hop87 未达增量门槛不重跑）。

## 判活状态
- 约22:49–22:52：PID 26068/36516/25360 存活，单一写进程 25360（`extract_decisions.py --cat bug_fix,bug_root_cause,config,deploy_env --wait --limit 25`）。
- loop=phase1-wait-prior、counts=2909、hb=2026-12-11 22:49:55（交接时约22:52 末次 hb=22:51:25）、nextPid=null；guard=next-running、nextPid=25360、hb=22:50:08。
- extract_state：done_sha=466、category_done=2443、counts=2909、mtime=2026-12-11 22:48:47；顶层键 done_sha/decisions/category_done/category_keys，pending 三项均 None。
- 收敛判据 counts=len(done_sha)+len(category_done)；phase1 在 prior guard(26068) 或 writer 存活时属正常守候，不以 counts 单字段判卡死。

## 抽查与写入
- 已完成项抽查（禁重跑）：hop86 `estate-manage bug_root_cause` find_count=12/uris_top=12（证据 `$env:TEMP\mempipe-hop86-recall.txt`）；hop87 `common-framework bug_root_cause` find_count=11/grep_expand_count=7/uris_top=12（证据 `$env:TEMP\mempipe-hop87-recall.txt`）。
- 召回抽查 query `common-utils bug_root_cause`（scope=entities/bug_root_cause/）→ find_count=11、grep_expand_count=13、uris_top=12；首条 rerank rank_baseline1→rank_rerank1、path_score=0.6667、title_score=0.0；证据 `$env:TEMP\mempipe-hop88-recall.txt`。
- 误用 `--query` 参数报 unrecognized arguments；正确用法为位置参数 query；token-guard 截断结果需 p0_log_read 窄读；agent-guard 拒绝未指定/工作区根 grep。
- 两次 `ov write .../common-utils-048defb2-bug_fix.md --wait` 报 OpenViking Request Timeout，`.write-wait.log` 末行 `estate-manage/common-utils-048defb2-bug_fix` Request Timeout；extract_state mtime 22:48:47 本跳观测期内未再涨，疑单条 `ov write --wait` 超时后重试/挂起中，OV 单次 timeout ≠ 管道死亡。
- 随后健康检查显示 OpenViking healthy（storage: VikingFS）；writer 25360 自 2026-12-11 21:10:36 存活、CPU=4.3。

## 契约与接续
- 守候 `$env:TEMP\mempipe-hop15-guard.ps1`、`$env:TEMP\mempipe-hop16-loop.ps1`；pipeline `D:\repository\skills\scripts\memory-pipeline`；priorGuard=26068。
- loop 脚本：guard/writer 存活时 phase1 每30s 守候，清空后 phase2 启动 extract_decisions.py（--wait --limit 25），after<=before 即 converged。
- 未完成：续跑至 converged（禁第二写进程）；若 extract_state mtime 长时间不涨且 writer CPU≈0，只记录并续 hop、勿 kill 写进程除非用户明确要求；每批抽查召回（轮换仓 query，默认 bug_root_cause scope）；converged+抽查通过→终止不排程；较 hop67 满3–5 loop round 再 recall_diagnose（当前仍在 phase1、未新起 batch）。
- hop89 已排程 schedule-e7e6ad6e-9d34-4dc0-92f0-6e459496d6bb @2026-12-11 22:52:50 Shanghai target=new；防误判以 extract_state mtime 与 done+category 总数为准。

<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "多仓库记忆提取管道hop88交接",
  "source_extraction_id": "775c6f2d5b26455cb77bb77117c79513",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->