# 多仓库记忆提取管道 hop80 判活交接
github.com-tyvt-skills 的多仓库记忆提取管道链于 2026-12-11 14:34–14:35（管线本地 22:34–22:35）执行 hop80 接续：读 hop79 第9节并回报目标与待办，判活与抽查后仍未收敛，生成 hop81 交接并排程。

## 承接与目标
- 由 hop79 第9节定时接续；hop80 未完成项非空（phase1-wait-prior counts=2833、写进程25360存活、未converged）→交接hop81；不设 maxHops。
- 本跳纯判活+抽查：未改仓库代码、未起第二写进程、未提交、未构建。
- 原始目标：逐仓决策记忆全量补提至 written=0；每批 agent_recall_rerank 抽查；recall_diagnose 每3–5批。
- 禁重跑：hop18–79 判活与守候契约；hop67 起 recall_diagnose 已跑，hop80 未达增量门槛不重跑。
- 终止：converged+抽查通过；未收敛触顶→hop81 schedule ≤30s target=new，指令为 +15s Shanghai COUNT=1 target=new。

## 判活与抽查
- 22:33：PID 26068/36516/25360 存活，单一 writer 25360；loop phase1-wait-prior counts=2804 heartbeat=22:32:24；guard next-running nextPid=25360 heartbeat=22:32:37。
- extract_state.json：decisions=405、done_sha=466、category_done=2338、sum=2804，mtime 持续推进；pipeline 根下 mtime=2026/12/11 22:30:40。
- 实跑日志：loop wait 22:27:54–22:34:54，guard next batch pid=25360 22:27:37–22:34:37；22:34:50 瞬时 done_sha=8/category_done=8/sum=16，heartbeat 22:34:54 counts=2829（+25），22:35 writer 存活。
- 抽查：`agent_recall_rerank.py --grep-expand --json zhi2-web-admin` 默认 bug_root_cause scope → find_count=12、grep_expand=9；勿把 `bug_fix` 作第二 positional、勿用 `-u zhi2-web-admin` 代默认 scope。
- 命中 URIs 含 3389f6d9、57a2b5e9、a64d58b6、0fd25ef1；rerank baseline11→9/14→10/15→11/16→12、path_score=0、title_score=1.0；agent_hint 用 `mcp__openviking__read` 读 uris_top。

## 契约门禁
- 守候脚本 `$env:TEMP\mempipe-hop15-guard.ps1`、`mempipe-hop16-loop.ps1`；pipeline `D:\repository\skills\scripts\memory-pipeline`。
- `extract_decisions.py main()` 参数：--check/--selftest/--only/--dry-run/--wait/--limit（默认 MAX_PER_REPO）/--cat；grep 命中 17 处 verify_written 相关行。
- 写路径：`ov write` 去 `--wait`（提交即返回）；`verify_written(retries=3,delay=2)` 校验，日志 `[verify] pending_uris/verify_failed`。
- 防误判：不以 counts 单字段判卡死；phase1 在 prior guard(26068) 或 writer 存活时正常守候；严禁并发第二个写进程。
- 门禁噪音：pwsh `Unexpected token '}'` ParserError；agent-guard 拒绝未指定/工作区根 grep 与 glob（需具体 path、单 glob）；长结果 token-guard 截断需 p0_log_read 约2000字符/40行窄读。

## 未完成与排程
- 续跑至 converged 且禁第二写进程；每批抽查召回（默认 query zhi2-web-admin、bug_root_cause scope）；较 hop67 满3–5批再 recall_diagnose。
- 收敛+抽查通过→终止不排程；未收敛触顶→hop81 schedule ≤30s（+15s Shanghai COUNT=1）target=new。
- assistant 完成判活与抽查、判定未收敛，生成 hop81 交接并排程（≤30s）。

<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "多仓库记忆提取管道hop80判活交接",
  "source_extraction_id": "1634821a7a2b415bb4bf06e7d143e021",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->