# 多仓库记忆提取管道 hop30 交接
github.com-tyvt-skills 的多仓库记忆提取管道链于 2026-12-11 进入 hop30，接续 hop29 成本触顶后的增量判活、抽查与交接；本跳未改仓库代码、未起新写进程、未提交、未新建过程文件。

## 链元信息
- chain_id=多仓库记忆提取管道，hop=30（下一跳31），maxHops=不设；P0 禁标最后一跳，终止只看未完成项清空。
- 完成判定=逐仓决策记忆全量提取完成（written=0、loop status=converged），每批抽查召回通过且 recall_diagnose 消费层无退化。
- 原始目标为「直接开始分仓库批量跑」；每批 20–30 条走正常 write、不加 ov wait=true（脚本 --wait 是实际写入开关），每批 agent_recall_rerank.py 抽查 1–2 条 find -o json，recall_diagnose 每 3–5 批。
- 本跳只做增量判活与抽查，不重跑 hop18–29 已完成项；严禁并发起第二个写进程。

## 基线与已完成项
- hop18–29 判活口径、抽查方法、每仓 `--limit 25` 语义与失败 sha 定性均已验证；4328 长时运行属正常大批量；失败 sha `3f7afb4afcee2f4ca2c6a2a60a75feb2eb1b3c0e` 被 cn_password 规则拦为 skipped，当前不动。
- hop29 召回抽查基线：`python agent_recall_rerank.py "zhi2-web-admin bug_fix 决策" --json` 得 find_count=12、grep_expand=8、rerank rank 14→1，与多个历史 hop 一致。
- recall_diagnose 本跳未跑：hop27 四探针 data-property/delete-id/zs-table/decision-range 全 OK_NARROW（narrow#1）；本跳仍处 phase1-wait-prior 且无新批次完成，未达再触发阈值。
- 本会话增量判活：20:21:50 loop status=phase1-wait-prior、counts=1995，20:21:34 guard status=waiting-4328；writer 4328、guard 26068、loop 36516 存活，20:22:03 ov.exe 执行 `ov search dedup_key:bug_fix:a2e3323f9fb5fc73 --limit 3`，链路持续写入、非卡死非收敛。

## 接续任务
- 判活看 loop/guard 的 status、lastHeartbeat、counts，4328 是否退出、ov.exe 子进程、pipeline state mtime 与计数增长；stdout 缓冲导致 STALL 是假阳性，不据 stdout 或瞬时 mtime 判卡死。
- 预期演进：4328 退出 → 26068 起一批后退出 → 36516 phase1 放行 → phase2 round/batch-done 且 counts 递增 → status=converged；每批查 find_count/rank，召不回先查 `extract_decisions.py:228` write 路径再查 `--scope`/NARROW_SCOPE。
- status=converged 且抽查通过后清空未完成项、回报链路终止、不排程；再次触顶且未完成项非空则交接 hop31，并用 schedule_create 在约 15 秒后一次性投递（RRULE:FREQ=DAILY;COUNT=1、target=new、无 maxHops），prompt 仅含交接文档路径、读第9节、chain 元信息和一句目标。

## 文件与锚点
- 工作目录 `D:\repository\skills\scripts\memory-pipeline`；续跑命令 `python extract_decisions.py --cat bug_fix,bug_root_cause,config,deploy_env --wait --limit 25`；成功写入走 ov CLI（timeout=120）。
- 过程产物与守候脚本落 `$env:TEMP`：`mempipe-hop16-loop.state.json`、`mempipe-hop15-guard.state.json`、`mempipe-hop16-loop.ps1`；hop29 末 done_sha_count=466、category_done_count=1504、loop counts=1970。
- 文件锚点：`extract_decisions.py:228` write 路径、`main()` :502-549 与 `process_repo` :325 limit 语义；`.write-wait.log` 偶发 OpenViking Request Timeout 属可恢复抖动。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "多仓库记忆提取管道hop30交接",
  "source_extraction_id": "983ee06823c84a17b33b1dc93452faf7",
  "version": 1,
  "memory_type": "entities"
}
-->