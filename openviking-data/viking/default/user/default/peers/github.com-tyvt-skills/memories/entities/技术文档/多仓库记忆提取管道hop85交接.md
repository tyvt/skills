# 多仓库记忆提取管道 hop85 交接
github.com-tyvt-skills 的逐仓决策记忆全量补提链于 2026-12-11 14:42–14:45（管线本地 22:42–22:45）接续 hop85，counts 由 2858 增至 2883、writer 25360 存活仍未收敛。

## 承接与目标
- 由 hop84 定时接续触发，按 hop84 第9节读第6节、不重跑第3节；hop84 未完成项非空（phase1-wait-prior、counts=2858、writer 25360 存活、未 converged）。
- hop85 已排程 schedule-a6d5b7be-e2ce-4b10-aa08-a6056851dce8 @22:42:33 Shanghai，不设 maxHops；因 hop84 第5–8节同 hop83 契约/未完成/防误判/终止，另读 hop83 交接文档取细节。
- 原始目标为逐仓决策记忆全量补提至 written=0 收敛，每批 agent_recall_rerank 抽查，recall_diagnose 每3–5批。
- 本跳纯判活+抽查：未改仓库代码、未起第二写进程、未提交、构建未执行；禁重跑 hop18–83 判活守候契约，hop67 起 recall_diagnose 已跑、hop84 未达增量门槛不重跑。

## 判活与抽查
- 约22:42：PID 26068（pwsh 19:26:03）/36516（pwsh 19:33:18）/25360（python 21:10:36）存活；单一写进程 25360，cmd=extract_decisions.py --cat bug_fix,bug_root_cause,config,deploy_env --wait --limit 25；extract_state.json 位于 D:\repository\skills\scripts\memory-pipeline。
- hop84 时 done_sha=466、category_done=2392 → counts=2858（22:41:54）；复判 loop lastHeartbeat=2026-12-11 22:44:24、phase1-wait-prior、nextPid=null、counts=2883；guard 22:44:08、next-running、nextPid=25360；loop 日志 22:42:24–22:44:24 每30s phase1 wait。
- 召回抽查：`agent_recall_rerank.py --grep-expand --json zhi2-web-admin` 默认 bug_root_cause scope → find_count=12、uris_top=12；URIs 含 3389f6d9/57a2b5e9/a64d58b6/0fd25ef1；rank 11→9、14→10、15→11、16→12；path_score=0.0、title_score=1.0；agent_hint 用 mcp__openviking__read 读 uris_top。
- 过程噪音：P0-2 explore-outsource 门要求先派 dsh-explore 只读子代理、主控≤30行带 offset/limit、精确 read/pwsh 豁免；agent-guard 拒绝 glob/grep 工作区根（需具体 path + 单一 glob）；read 报缺 file_path；OpenViking 超时；token-guard 截断 skill 正文至2500字。

## 契约与接续
- 守候脚本 $env:TEMP\mempipe-hop15-guard.ps1、mempipe-hop16-loop.ps1；收敛判据 counts=len(done_sha)+len(category_done)，batch 后 after<=before（written=0）即 CONVERGED；phase1 在 writer 存活时仅守候。
- 未完成项：续跑至 converged（禁第二写进程）；每批抽查召回（默认 zhi2-web-admin、bug_root_cause scope）；converged+抽查通过→终止不排程；较 hop67 满3–5批再 recall_diagnose。
- 本跳判定未收敛；红线为不以 counts 单字段判卡死，phase1 在 prior guard(26068) 或 writer 存活时属正常守候，严禁并发第二写进程。

<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "多仓库记忆提取管道hop85交接",
  "source_extraction_id": "cbde6832a4974214977732cfb7df13f4",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->