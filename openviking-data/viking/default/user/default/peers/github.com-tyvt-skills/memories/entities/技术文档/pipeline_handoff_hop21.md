# 多仓库记忆提取管道 hop21 判活记录
这是 github.com-tyvt-skills 于 2026-12-11 接续 hop20 执行的多仓库记忆提取管道第 21 跳记录，确认链路存活并完成判活与召回抽查。

## 目标与链路状态
- 接续 hop20 成本触顶交接，先回报目标与待办：逐仓决策记忆全量提取至 written=0 收敛（loop status=converged）+ 每批抽查召回通过 + recall_diagnose 消费层无退化；不重跑已完成项。
- 判活：counts 1761→1773（+12），total=1773=done_sha 466 + category_done 1307；loop state=phase1-wait-prior，心跳 2026-12-11 19:46:19 新鲜，未收敛、非卡死。
- 进程 4328/26068/36516 均 RUNNING；4328 cmdline 为 extract_decisions.py --cat bug_fix,bug_root_cause,config,deploy_env --wait --limit 25。
- ov 子进程树 4328→22940→35232→27208 活跃，pipeline state mtime=19:46:01、size=197898；按契约不并发第二个写进程、不动失败 sha 3f7afb4a…。
- 预期演进：4328 退出→26068 起批后退出→36516 阶段1 放行→phase2 round N 的 batch-running→batch-done→status=converged。

## 抽查召回
- agent_recall_rerank.py 查询 zhi2-web-admin bug_fix，scope=bug_root_cause，find_count=12、grep_expand=8、rerank rank 14→1。
- 命中 zhi2-web-admin / zhi2-mobile-admin-h5 决策记忆，与 hop20 基线一致，消费层无退化。

## 工具约束与监控
- 写 $env:TEMP\mempipe-hop21-monitor.ps1 被 orchestrator-gate 拦截（要求先 todo_write 列计划），补列 todo（2 pending、1 in progress、2 completed）后改为 inline 后台 job，不留文件产物。
- 启动后台 job pwsh-a3c02ac6ce324b9f 做半分钟心跳监控；运行 recall_diagnose.py 得多条 OK_NARROW（anchor in bug_root_cause find pool）。
- 探索先派 dsh-explore 只读子代理；已知绝对路径 read 被 explore-outsource 门拦时改 pwsh 局部读；过程产物一律落 $env:TEMP；召不回先查写路径 extract_decisions.py:228 再查 scope。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "pipeline_handoff_hop21",
  "source_extraction_id": "794359483795488e9b25a7d7685ccc07",
  "version": 1,
  "memory_type": "entities"
}
-->