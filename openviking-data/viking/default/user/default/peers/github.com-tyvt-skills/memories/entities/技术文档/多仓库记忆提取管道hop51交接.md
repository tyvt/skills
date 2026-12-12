# 多仓库记忆提取管道hop51交接
hop51→hop52 交接中的判活、召回抽查与续跑状态（2026-12-11）。

## 交接状态
- hop51 完成判活+抽查+交接，未完成项非空（status=phase1-wait-prior、未收敛 written=0）→交接 hop51→hop52；不设 maxHops、禁标最后一跳。
- 本跳纯判活+抽查+交接，未改仓库代码、未起新写进程、未提交、未在仓库目录新建过程文件。
- 触发来源：定时 reminder schedule-0b62559c-977b-4182-9965-92ad630637a1（2026-12-11T13:11:16Z）。
- 目标：逐仓决策记忆全量补提至 written=0（status=converged + 抽查通过）；终止后不排程，否则 30s 内 target=new 交接 hop53。
- 下一跳排程 schedule_create：DTSTART 取当前本地时刻+约15s（Asia/Shanghai，Get-Date 现算现用，≤30s），RRULE:FREQ=DAILY;COUNT=1，一次性投递，无 maxHops。

## 判活证据
- hop51 时点 21:12:17：hop50 writer 4328 与 watchdog 10808 已退出；guard 26068（mempipe-hop15-guard.ps1，ppid=30296 包装）与 loop 36516（mempipe-hop16-loop.ps1）存活；新 writer 25360（python，ppid=26068，由 guard 起批）跑 `extract_decisions.py --cat bug_fix,bug_root_cause,config,deploy_env --wait --limit 25`，属预期演进非并发第二写进程。
- hop52 时点 21:14:21：loop state status=phase1-wait-prior、lastHeartbeat=21:14:21、counts=2315（与 hop49–51 持平）；pipeline `extract_state.json` mtime=21:10:52、bytes=262545，与 hop51 持平未变。
- writer 25360 存活且 ov dedup 子进程 25460→1200→17280 正跑 `dedup_key:bug_fix:a2d73fabfd63a80e --limit 3`（hop51 为 pid 37076 跑 dedup search）；dedup key 与 hop51 不同，证明活跃推进非挂起。
- 判健康、持续等待、非卡死、未收敛；禁止据 stdout/瞬时 mtime 误判卡死，禁止并发起第二个写进程；父 watchdog/guard 属本链。

## 抽查与待办
- 召回基线：`python agent_recall_rerank.py "zhi2-web-admin bug_fix 决策" --json`（脚本在 `D:\repository\skills\scripts\memory-pipeline\`）→find_count=12、grep_expand=8、rerank rank 14→1，与 hop16–51 一致，消费层未退化。
- 每批抽查 find_count/rank；召不回先查 write 路径（`extract_decisions.py:228`）再查 scope（`--scope`/NARROW_SCOPE），不先怀疑索引；recall_diagnose 每 3–5 批一次（hop27 清零后再计，有新批次且到阈值再跑），本跳处 phase1 等待期未跑。
- 失败 sha `3f7afb4afcee2f4ca2c6a2a60a75feb2eb1b3c0e` 由 check() 的 cn_password 规则拦为 skipped，当前不动，除非显式要入库才另议脱敏改写。


<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "多仓库记忆提取管道hop51交接",
  "source_extraction_id": "2e713d76ae6c4e4aa561ed95c1e3641b",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->