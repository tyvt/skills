# 多仓库记忆提取管道 hop25 交接
github.com-tyvt-skills 在 2026-12-11 接续第二十五跳，目标为逐仓决策记忆全量补提至 written=0 收敛；交接文档为 `D:\plan\skills\HANDOFF-CHAIN-多仓库记忆提取管道-hop25-20261211-2003.md`。

## 交接与判定
- hop24 判活+抽查后成本触顶（等效 152k>150k，含 cache 重读），未完成项非空，按契约交接 hop25；chain_id=多仓库记忆提取管道，hop=25，下一跳 26，maxHops 不设，禁标最后一跳。
- 完成判定＝status=converged/written=0 且抽查通过 → 清第 6 节、链路终止、不排程；再触顶且未完成项非空 → 交接 hop26（target=new，30s 内启动）。

## 本跳进展与抽查
- hop24 total 1858（hop23 末 19:59:19 / hop24 起 20:02:19）→1884（20:02:49），本跳 +26；done_sha=466、category_done=1418，pipeline mtime 20:02:32；loop 36516 counts 同步、心跳到 20:02:49。
- 写进程 4328（python，17:17:57 起）、guard 26068、loop 36516 存活；20:04:25 复查 ov.exe 子进程 5804/35716 于 20:04:17 新起，证明真实写入；phase1-wait-prior 等 4328/26068 退出符合预期，严禁并发第二写进程。
- total 3 分钟停在 1858（19:59→20:02）加 writer/ov 子进程存活被判慢批次抖动，随后增长至 1884 证实；只认 total 增长 + writer/ov 子进程存活，不认瞬时 mtime/stdout。
- 召回抽查：`python agent_recall_rerank.py "zhi2-web-admin bug_fix 决策" --json` 返回 find_count=12、grep_expand=8、rerank rank 14→1，与 hop16/18/20/21/22/23 基线一致，输出落 `$env:TEMP\mempipe-hop24-recall.txt`。
- recall_diagnose 本跳未跑：hop22 上次 4 探针全 OK_NARROW，hop23/hop24 累计约 2 批，下一跳到 3–5 批再跑。

## 历史日志与产物
- loop state `$env:TEMP\mempipe-hop16-loop.state.json`、guard state `$env:TEMP\mempipe-hop15-guard.state.json`、writer 4328；`.write-wait.log` 中 OpenViking Request Timeout 属 13:35 历史抖动，可恢复不作卡死依据。

<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "多仓库记忆提取管道hop25交接",
  "source_extraction_id": "2cf81787e771441bb71ccd19928178d7",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->