# 多仓库记忆提取管道 hop16 交接
这是 github.com-tyvt-skills 在多仓库记忆提取管道链 hop16 接续 hop15 的交接与执行记录；hop15 因成本触顶（151k>150k）交接，chain_id=多仓库记忆提取管道，当前 hop=16、不设 maxHops、禁标最后一跳。

## 目标与判据
- 原始目标：直接分仓库批量跑，每批 20-30 条走正常 write 接口，不加 ov 的 --wait（脚本 --wait 仅指实际执行写入）。
- 每批后用 agent_recall_rerank.py 抽查 1-2 条 find -o json 召回，recall_diagnose 每 3-5 批一次；召不回先查 write 路径再查 scope。
- 验收：逐仓决策记忆全量提取、每批抽查召回通过、消费层不退化；完成判定＝交接文档第 4 节未完成项清空（written=0 收敛）。

## 交接待办（第4节5项）
- 确认守候 job 存活/心跳推进；已自动起批则判活 nextPid，随会话失效则手动起批，严禁并发第二个写进程。
- 后台+心跳续跑 `extract_decisions.py --cat bug_fix,bug_root_cause,config,deploy_env --wait --limit 25` 至 written=0（每轮 done 自动跳过，written=0 即全量完成）。
- 每批后召回抽查 1-2 条，recall_diagnose 每 3-5 批一次。
- 失败 sha `3f7afb4afcee2f4ca2c6a2a60a75feb2eb1b3c0e` 由 check() 的 cn_password 规则拦为 skipped，非显式要求不改写。
- written=0 + 抽查通过 → 清第 4 节停链；再触顶且未完成非空 → 交接 hop17（target=new）。

## 本会话进展（2026-12-11）
- 判活：守候脚本 PID 26068 ALIVE、心跳 19:27:03、status=waiting-4328、nextPid=null；写进程 PID 4328 ALIVE（17:17:57 起）、ov 子进程 PID 39892 仍 search dedup_key；category_done=1105（hop15 交接时 1092，+13）、mtime 19:25:09，链路健康、严禁并发起批。
- 召回抽查通过：find_count=12、grep_expand=8，命中 zhi2-web-admin 决策记忆，rerank 有效（rank 14→1），消费层无退化。
- 关键发现：守候脚本 `$env:TEMP\mempipe-hop15-guard.ps1` 为单批接力（等 4328 退出→起一批→守到 batch-done 退出），跑完即断、无法自行判断 written=0 收敛，需升级为循环守候。
- 已完成不重跑：hop1/2 写入路径修复（`extract_decisions.py:228` ov write 不带 --wait）、首批 15 条、commit `06521b275`（中文口令脱敏+硬失败三态容错，2 files 43+/13-）、hop3–15 各跳判活。

## 约束与锚点
- 工作目录 `D:\repository\skills\scripts\memory-pipeline`；成功写入走 ov CLI（timeout=120）；本链仅续跑数据、不改代码，无需提交。
- 不在工作区残留过程产物；watchdog/state/守候脚本落 `$env:TEMP`；stdout 缓冲致 STALL 假阳性，以 state mtime/进程/ov 子进程判活。
- 判活口径：pipeline state `scripts\memory-pipeline\extract_state.json`（done_sha/category_done/category_keys，后两者数组用 .Count，勿整篇 read）；守候 state `$env:TEMP\mempipe-hop15-guard.state.json`；守候日志 `$env:TEMP\mempipe-hop15-guard.log`。
- 文件锚点：`extract_decisions.py:223-246` _write_with_retry 三态、`:285-374` process_repo、`:502-549` main；新守候脚本用 write 落 .ps1 + `pwsh -NoProfile -File`，勿用 -Command 内联 here-string（ParserError）。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "多仓库记忆提取管道hop16交接",
  "source_extraction_id": "dae1d7501f2e4e068cfc91732f25836c",
  "version": 1,
  "memory_type": "entities"
}
-->