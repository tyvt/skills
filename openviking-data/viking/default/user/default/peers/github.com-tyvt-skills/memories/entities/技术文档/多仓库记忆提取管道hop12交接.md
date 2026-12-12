# 多仓库记忆提取管道 hop12 交接
github.com-tyvt-skills 的多仓库记忆提取管道链 2026-12-11 第十二跳，因 hop11 成本 157k>150k 触顶（hop10 连续 cost-meter/reasoning-watchdog 告警）续接；文档在 `D:\plan\skills\HANDOFF-CHAIN-多仓库记忆提取管道-hop12-20261211-1844.md`。

## 链元信息与验收
- chain_id=多仓库记忆提取管道，hop=12，maxHops 不设、禁标末跳；未完成项非空且再次触顶则交接，终止只看第 4 节清空；验收＝逐仓决策记忆全量提取、written=0 收敛、每批抽查召回通过、消费层不退化。
- 原始目标用户原话「直接开始分仓库批量跑」；节奏每批 20–30 条走正常 write、脚本 `--wait` 才是写入开关（非 ov `wait=true`），每批 `agent_recall_rerank.py` 抽查 1–2 条 `find -o json`、`recall_diagnose` 每 3–5 批，召不回先查 write 路径再查 scope。
- 工作目录 `D:\repository\skills\scripts\memory-pipeline`、写入走 ov CLI（timeout=120）；本链仅续跑数据写入、不改代码无需再问提交，代码改动才 commit（不 push）；不留过程产物、watchdog 日志/state 落 `$env:TEMP`。

## 未完成项
- 判活 PID 4328，在跑就等结束、读最新 state，切勿并发第二个写进程；无写进程后后台+心跳启动 `python extract_decisions.py --cat bug_fix,bug_root_cause,config,deploy_env --wait --limit 25`，多轮至 written=0。
- 每批抽查召回；失败 sha `3f7afb4afcee2f4ca2c6a2a60a75feb2eb1b3c0e` 由 cn_password 拦为 skipped，除非显式要入库才另议脱敏改写。
- written=0 且抽查通过则清第 4 节、链路终止、不排程；再触顶且未完成项非空则交接 hop=13（新会话 target=new）。

## 本跳判活与动作（2026-12-11 18:45）
- 回报目标与待办、不重跑 hop1–11，说明排程「第 9 节」与文档「新会话第一步」冲突、以文档为准；hop11 交接时（18:44）PID 4328 仍跑、state mtime=18:42:57、done_sha=466、category_done=754。
- 18:45:52 判活：PID 4328 ALIVE（python，PPID 10808 watchdog，17:17:57 起）、watchdog `mempipe-hop4-r1` lastHeartbeat=18:45:40 status=running 新鲜、state mtime=18:45:38、category_done 754→773（+19）、done_sha=466 未变——健康推进非卡死，绝不并发第二个写进程。
- 按新会话第一步第 2 步起后台守候 job `pwsh-24c6b99d8493499d` 等 PID 4328 退出、不 busy-poll；首轮 pwsh 计算属性 here-string 引号导致 ParserError，简化后取到进程/心跳/state。

## 锚点与计数
- `extract_state.json`：done_sha/category_done 为 list，category_keys/decisions 为 dict；hop11 读数 done_sha=466、category_done=754、decisions=405，按 cat bug_fix 536/bug_root_cause 26/config 132/deploy_env 60；计划 `D:\plan\skills\session-53720a89-a1e4-4009-87a3-1be6ba2e8d0f.md`（approved，commit 06521b275）。
- 文件锚点：`extract_decisions.py:223-246` _write_with_retry 三态、`:285-374` process_repo（`:301` sha done skip/`:344` marker/`:355/365` check failed skipped/`:372` written≥limit）、`:502-549` main（`:509` --limit）；`write_memory.py:21` SENSITIVE/`:26` cn_password/`:29` bare_mixed_secret/`:49-62` check()。
- 已完成不重跑：写路径+中文口令脱敏/三态容错 commit 06521b275（2 files 43+/13-）、首批 estate-manage/common-flowable 写 15 条 find 命中 87%、改前改后 py_compile + selftest exit=0、hop3–11 判活。
- 判活口径：watchdog `$env:TEMP\mempipe-hop4-r1.state.json`（lastHeartbeat/status）、日志 `$env:TEMP\mempipe-hop4-r1.log`；写进程 PID 4328 python、wrapper PID 10808 task-watchdog.ps1。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "多仓库记忆提取管道hop12交接",
  "source_extraction_id": "a918a1f8756346d2951d76bdd5802581",
  "version": 1,
  "memory_type": "entities"
}
-->