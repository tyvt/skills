# 多仓库记忆提取管道 hop80 交接
github.com-tyvt-skills 的多仓库记忆提取管道链于 2026-12-11 14:31–14:32（管线本地 22:31–22:32）接续 hop80：承接 hop79 的未收敛判活与抽查，仍以 `written=0` 收敛为目标，链路存活但未收敛。

## 交接来源与目标
- 交接原因：hop79 定时接续读取 hop78 第9节后，未完成项非空（status=phase1-wait-prior、counts 递增、未收敛 written=0），因此转 hop80；不设 maxHops。
- 原始目标不变：逐仓决策记忆全量补提至 `written=0` 收敛；每批 `agent_recall_rerank` 抽查；`recall_diagnose` 每3–5批。
- 本跳性质：纯判活+抽查，未改仓库代码、未起第二写进程、未提交；构建未执行（无代码改动）。
- 禁止重跑：hop18–78 判活与守候契约；hop67 起 recall_diagnose 已跑，hop79 未达增量门槛不重跑。
- 已完成抽查口径：hop79 交接称默认 scope 查询 `zhi2-web-admin bug_fix`（`--grep-expand --json`）→ find_count=14、grep_expand=8；勿用 `-u zhi2-web-admin`。

## 本跳判活与抽查
- 约定：守候 `$env:TEMP\mempipe-hop15-guard.ps1`、循环 `$env:TEMP\mempipe-hop16-loop.ps1`；pipeline 为 `D:\repository\skills\scripts\memory-pipeline`。
- 约22:30交接判活：PID 26068/36516/25360 存活，单一 `extract_decisions` 写进程 25360；loop=phase1-wait-prior、counts=2804，guard=next-running、nextPid=25360；`extract_state.json` mtime=22:26:03、bytes=321132。
- 当前会话复判：PID 26068/36516（pwsh，启动 19:26:03/19:33:18）与 25360（python，启动 21:10:36）存活；一次 `extract_state` 探测 mtime=12/11/2026 22:30:40、bytes=323951（exit code 1）；顶层键为 `done_sha`/`decisions`/`category_done`/`category_keys`，无 `written`/`phase`/`counts`；计数 decisions=405、done_sha=466、category_done=2338、sum_counts=2804。
- 召回命令纠偏：`agent_recall_rerank.py` 只有一个位置参数 query，未加引号把 `zhi2-web-admin bug_fix` 拆开会报 unrecognized arguments；脚本默认 narrow scope，`--wide` 才切 entities scope。
- 纠偏后抽查：`agent_recall_rerank.py "zhi2-web-admin"` 默认 `viking://user/default/memories/entities/bug_root_cause/` → find_count=12、grep_expand_count=9，top URI 为 bug_root_cause 记忆，消费层可用。

## 接续与红线
- 未完成项：续跑至 converged（禁第二写进程）；每批抽查召回（默认 bug_root_cause scope）；converged+抽查通过→终止不排程；未收敛触顶→hop80 target=new ≤30s。
- 接续指令：读交接文档第6节；不重跑第3节；未完成则排 hop80 schedule +15s Shanghai、COUNT=1、target=new。
- `recall_diagnose`：较 hop67 诊断后再写满3–5批时补跑（4锚点 OK_NARROW 口径）；hop79 未达增量门槛不重跑。
- 已知坑：agent-guard 拒绝未指定/工作区根 grep，需具体 path + 单一 glob；未知根先用 `mcp__openviking__search(mode=context, detail=abstract)`；不以 counts 单字段判卡死。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "多仓库记忆提取管道hop80交接",
  "source_extraction_id": "86ff838a32b9487e970c87829016672e",
  "version": 1,
  "memory_type": "entities"
}
-->