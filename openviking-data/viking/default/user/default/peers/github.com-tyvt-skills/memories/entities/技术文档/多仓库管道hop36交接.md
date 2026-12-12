# 多仓库管道hop36交接
多仓库记忆提取管道 hop36 的交接文档要点、判活证据与接续待办，当前仍在 phase1 等待期且未收敛。

## 交接与元信息
- chain_id=多仓库记忆提取管道；hop=36（下一跳 37）；maxHops=不设（P0：禁设、禁标最后一跳；终止只看未完成项清空）。
- 交接原因：hop35 完成判活+抽查+交接；未完成项非空 → 交接 hop36；本跳纯判活+抽查+交接，未改仓库代码、未起新写进程、未提交、未新建过程文件（state/summary 仍在 $env:TEMP）。
- 工作目录 D:\repository\skills\scripts\memory-pipeline；pipeline state extract_state.json。
- hop35 末 done_sha=466 / cat_done=1621（hop34 末 1592，+29）/ decisions=405 / category_keys=1415、loop counts=2058、mtime=20:34:26。

## 判活与采样
- 2026-12-11 20:37-20:38 判活：PROC 4328 ALIVE python start=17:17:57、26068 ALIVE pwsh start=19:26:03、36516 ALIVE pwsh start=19:33:18；OV pid=5428/16932 start=20:37:23。
- loop state $env:TEMP\mempipe-hop16-loop.state.json mtime=20:37:20，lastHeartbeat=2026-12-11 20:37:20，status=phase1-wait-prior，nextPid=null，counts=2087；guard state $env:TEMP\mempipe-hop15-guard.state.json mtime=20:37:05，lastHeartbeat=20:37:05，status=waiting-4328，nextPid=null。
- pipeline STATE mtime=20:34:26 size=236445；顶层键 done_sha/decisions/category_done/category_keys；正确采样 done_sha=466、decisions=1、category_done=1621、category_keys=1，mtime=20:34:26；decisions/category_keys 显示为 1 是取法所致，不代表真实总数（交接文档另记 decisions=405/category_keys=1415）。
- .write-wait.log LastWriteTime 2026/12/11 13:35:47、Length 775；尾部为针对 estate-manage/common-utils-048defb2 bug_fix 的 ov write --from-file，OpenViking Request Timeout 属旧可恢复抖动。
- 25 秒采样 T0 20:37:39 与 T1 20:38:04：cat_done=1621、done_sha=466、mtime=20:34:26、wCPU=6.5、loopStatus=phase1-wait-prior、loopCounts=2087 均持平；但 writer 派生 OV pid=38068 ppid=4328 执行 `ov search dedup_key:bug_fix:ef110822e780bfbb --limit 3`，另一 OV pid=30932 ppid=37476。

## 召回准备与续跑
- writer 4328 命令为 `python.exe extract_decisions.py --cat bug_fix,bug_root_cause,config,deploy_env --wait --limit 25`；最新心跳 loop hb=2026-12-11 20:37:50 status=phase1-wait-prior counts=2087，guard hb=2026-12-11 20:38:05 status=waiting-4328；结论为链路健康、phase1 等待、未收敛、严禁并发第二个写进程。
- 本跳确认 agent_recall_rerank.py 位于 D:\repository\skills\scripts\memory-pipeline\agent_recall_rerank.py（Length 2896），recall_diagnose.py 存在，准备做每批召回抽查。
- 第 6 节未完成项：判活 + 续跑至 written=0；以 loop/guard state 心跳/status/counts + 4328 是否退出 + ov.exe 存活 + pipeline state mtime/cat_done 增长判活；stdout 缓冲致 STALL 假阳性，勿据此判卡死。
- 预期演进：4328 退出 → 26068 起一批后退出 → 36516 phase1 放行 → phase2 `round N / batch-running → batch-done`、counts 递增 → status=converged；每批抽查召回 `agent_recall_rerank.py "<repo> <cat> 决策" --json` 查 find_count/rank，基线 find_count=12、rerank 14→1；recall_diagnose 每 3–5 批一次（hop27 已清零后再计，有批次完成且到阈值再跑）。
- 召不回先查 write 路径（extract_decisions.py:228）再查 scope（--scope/NARROW_SCOPE），不先怀疑索引；失败 sha `3f7afb4afcee2f4ca2c6a2a60a75feb2eb1b3c0e` 当前不动，除非显式要入库才另议脱敏改写。

## 终止与排程
- 终止判定：status=converged（written=0）+ 抽查通过 → 未完成项清空、回报链路终止、不排程。
- 未完成项非空且再次触顶 → 照模板交接 hop37（target=new，无 maxHops，30s 内启动）。
- 下一跳排程用 schedule_create，DTSTART 取当前本地时刻 + 约 15s（Asia/Shanghai，Get-Date -Format 'yyyyMMddTHHmmss' 现算现用，≤30s），`RRULE:FREQ=DAILY;COUNT=1`，target=new，一次性投递，无 maxHops。
- schedule prompt 仅四项：交接文档路径 + 读第 9 节 + chain 元信息（chain_id/hop，禁带 maxHops）+ 一句目标。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "多仓库管道hop36交接",
  "source_extraction_id": "6f199277f1164dcaa3e80cbd77a4db83",
  "version": 1,
  "memory_type": "entities"
}
-->