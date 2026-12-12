# 多仓库记忆提取管道 hop24 交接
github.com-tyvt-skills 的多仓库记忆提取管道链 2026-12-11 hop24 接续交接文档与待办状态。

## 文档与约束
- 文档 `D:\plan\skills\HANDOFF-CHAIN-多仓库记忆提取管道-hop24-20261211-2000.md`；chain_id=多仓库记忆提取管道，hop=24→25；不设 maxHops、禁标最后一跳；因 hop23 判活+抽查后成本触顶（单步 14k 未命中、另一步输出 6k）且未完成项非空按契约转 hop24。
- 判定=written=0/loop converged + 每批抽查通过 + recall_diagnose 无退化；原目标分仓库批量跑、每批 20–30 条正常 write；`--wait` 为脚本写入开关非 ov `wait=true`；`--limit 25` 每仓上限（hop18 `main()` :502-549、`process_repo` :325 break）。
- 本跳纯判活/抽查/交接，未改代码、未起写进程、未提交，项目目录无过程文件；hop19–23 判活/抽查口径已验证，后续仅增量执行。
- 失败 sha `3f7afb4afcee2f4ca2c6a2a60a75feb2eb1b3c0e` 被 cn_password 拦为 skipped，除非显式要求入库才脱敏改写；召不回先查 `extract_decisions.py:228` write 路径、再查 `--scope`/NARROW_SCOPE，不先怀疑索引；`recall_diagnose` 每 3–5 批。

## hop23 结论
- pipeline total=done_sha+category_done：1825（hop22 19:54）→1833（19:57:49）→1858（19:59:19），+33；done_sha=466/category_done=1367。
- loop 36516=phase1-wait-prior，counts 同步、心跳到 19:59:19；writer 4328 跑 `extract_decisions.py --cat bug_fix,bug_root_cause,config,deploy_env --wait --limit 25`，父链 37664→10808→4328，start 17:17:57；guard 26068 存活。
- 判活只认 total 增长+writer/ov 子进程存活，不认瞬时 mtime/stdout；`.write-wait.log` 尾部 OpenViking `Request Timeout` 可恢复；严禁并发第二写进程。
- `python agent_recall_rerank.py "zhi2-web-admin bug_fix 决策" --json`：find_count=12、grep_expand=8、rerank 14→1，命中 zhi2-web-admin / zhi2-mobile-admin-h5、无退化；本跳未跑 recall_diagnose（距 hop22 四探针 OK_NARROW 约 1 批），累计 3–5 批再跑。

## 接续任务与锚点
- 续跑至 written=0：看 `$env:TEMP\mempipe-hop16-loop.state.json` status/lastHeartbeat/counts、4328 退出、pipeline state mtime 和 total；预期 4328 退→26068 起批退→36516 phase1 放行→phase2 round/batch-done→converged。
- 每批跑 `agent_recall_rerank.py "<repo> <cat> 决策" --json` 查 find_count/rank，基线见上条抽查。
- 工作目录 `D:\repository\skills\scripts\memory-pipeline`、state `D:\repository\skills\scripts\memory-pipeline\extract_state.json`、guard `$env:TEMP\mempipe-hop15-guard.state.json`；写入走 ov CLI(timeout=120)，仅续数据、不改代码、无需提交。
- 探索先派 dsh-explore 只读子代理、同形态失败改道；OpenViking 失败改 session_search/grep（profile 固定 404 例外跳过）；过程产物不入工作区，watchdog/state/日志落 `$env:TEMP`。

<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "多仓库记忆提取管道hop24交接",
  "source_extraction_id": "bdef2d5a394148679013ce930a5ef144",
  "peer_id": "github.com-tyvt-skills",
  "source_extraction_ids": [
    "7da9794d49024a93bb3d0ba1f335d117",
    "7dec36c74ca146e580b8cbab42014b58"
  ],
  "version": 4,
  "memory_type": "entities"
}
-->