# 多仓库记忆提取管道 hop83 判活交接
github.com-tyvt-skills 的多仓库记忆提取管道链于 2026-12-11 14:39–14:41（管线本地 22:38–22:41）执行 hop83 接续：读 hop82 第9节回报目标与待办，判活与抽查后仍未收敛，生成交接文档并排程 hop84。

## 承接与目标
- 由 hop82 第9节定时接续触发；未完成项非空（phase1-wait-prior counts=2833、writer 25360 存活、未 converged）→交接 hop84；不设 maxHops；本跳纯判活+抽查，未改仓库代码/未起第二写进程/未提交/未构建。
- 原始目标（不变）：逐仓决策记忆全量补提至 written=0 收敛；每批 agent_recall_rerank 抽查；recall_diagnose 每3–5批。
- 禁止重跑：hop18–82 判活与守候契约；hop67 起 recall_diagnose 已跑，hop83 未达增量门槛不重跑。
- 终止条件：converged（batch 后 after<=before、written=0）+抽查通过；未收敛→hop83 schedule +15s Shanghai COUNT=1 target=new。

## 判活与抽查
- 22:38–22:39 判活：PID 26068/36516（pwsh）、25360（python）存活，单一 extract_decisions 写进程 25360；cmd=`extract_decisions.py --cat bug_fix,bug_root_cause,config,deploy_env --wait --limit 25`。
- loop phase1-wait-prior、counts=2833、heartbeat 22:37:54→22:39:08（较 hop81 2829 +4）；guard next-running、nextPid=25360、heartbeat 22:37:07。
- extract_state.json mtime=22:36:15、done_sha=466、category_done=2367 → counts=2833；收敛判据 counts=len(done_sha)+len(category_done)。
- 抽查 `agent_recall_rerank.py --grep-expand --json zhi2-web-admin` 默认 bug_root_cause scope → find_count=12、uris_top=12；命中 zhi2-web-admin URI（3389f6d9、57a2b5e9、a64d58b6、0fd25ef1），rerank baseline 11→9/14→10/15→11/16→12、path_score=0、title_score=1.0。
- agent_hint 提示用 `mcp__openviking__read` 读 uris_top；勿将 `bug_fix` 作第二 positional、勿用 `-u zhi2-web-admin` 代替默认 scope。

## 门禁与写入契约
- P0-2 explore-outsource gate：找东西探索先派 dsh-explore 只读子代理、主控只收≤30行带 offset/limit 局部读、精确 read/pwsh 豁免；orchestrator-gate：全仓 grep 走 orchestrate op:full 禁宿主直跑。
- 编码/样式改动须先 todo_write 列计划再落盘；agent-guard 拒绝未指定/工作区根 glob（须具体子目录 path + 扩展名 pattern）。
- hop81 文档 read 报 not found；一条 rrule 因 not_future 报错；长结果被 token-guard 截断需 p0_log_read 约2000字符/40行窄读。
- 守候脚本 `$env:TEMP\mempipe-hop15-guard.ps1`、`mempipe-hop16-loop.ps1`；pipeline `D:\repository\skills\scripts\memory-pipeline`；防误判不据 counts 单字段判卡死、phase1 在 prior guard(26068) 或 writer 存活属正常守候、严禁并发第二写进程。

## 交接与排程
- 未完成：续跑至 converged 且禁第二写进程；每批抽查召回（默认 query zhi2-web-admin、bug_root_cause scope）；较 hop67 满3–5批再 recall_diagnose。
- todo_write 登记交接项（最终 0 pending/1 in progress/1 completed）后写交接文档 `D:\plan\skills\HANDOFF-CHAIN-多仓库记忆提取管道-hop83-20261211-2240.md`。
- 已排 hop84：DTSTART;TZID=Asia/Shanghai:20261211T224130、RRULE:FREQ:DAILY;COUNT=1、target=new、cwd=D:\repository\skills、schedule-d8a75e86-1b1f-4937-b4a0-6b0112d25868、status=active；先回报目标与待办、不重跑已完成项、文档与上下文冲突以文档为准。
- 历史交接文件路径列表（hop1–41 等）被 token-guard 截断，未形成新链路事实。


<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "多仓库记忆提取管道hop83判活交接",
  "source_extraction_id": "2e713d76ae6c4e4aa561ed95c1e3641b",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->