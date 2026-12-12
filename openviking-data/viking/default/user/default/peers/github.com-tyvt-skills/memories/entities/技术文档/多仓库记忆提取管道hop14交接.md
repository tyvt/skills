# 多仓库记忆提取管道 hop14 交接
github.com-tyvt-skills 的多仓库记忆提取管道链在 2026-12-11 第十三跳会话因成本触顶 157k（>150k）且未完成项非空，按契约交接第十四跳（新会话 target=new）。

## 链元信息与完成判定
- chain_id=多仓库记忆提取管道，hop=14，maxHops 不设（AGENTS.md P0：禁设 maxHops、禁标「最后一跳」），终止只看第 4 节清空。
- 完成判定：全批次 written=0 + 每批抽查召回通过 + recall_diagnose 消费层无退化 → 清第 4 节、链路终止、不排程。
- 原始目标用户原话「直接开始分仓库批量跑」；节奏每批 20–30 条走正常 ov write（`--wait` 是脚本写入开关、非 ov 的 wait=true），每批 `agent_recall_rerank.py` 抽查 1–2 条 find -o json，`recall_diagnose` 每 3–5 批，召不回先查 write 路径再查 scope。

## hop13 会话判活与进度（2026-12-11）
- 接手 hop13 交接文档 `D:\plan\skills\HANDOFF-CHAIN-多仓库记忆提取管道-hop13-20261211-1904.md`，先回报目标与待办、不重跑 hop1–12 已完成项。
- 写进程 PID 4328（17:17:57 起）与 watchdog PID 10808 全程存活；本会话起守候 job `pwsh-1bf017cbf6b4414a`，未并发第二个写进程、未改代码。
- category_done 893→922→1016 持续推进，done_sha=466 未变，state mtime 19:05:20→19:15:36；有 ov.exe 子进程 pid=9924，非卡死。
- stdout 被 Python 缓冲时 watchdog STALL 为假阳性，以 state mtime/进程/ov 子进程判活；>10min mtime 不推进且无 ov 子进程才判疑似卡死、勿轻易重跑。

## 待办与已知坑
- 待办：确认 PID 4328 结束后读最新 state，无写进程再后台+心跳启动 `extract_decisions.py --cat bug_fix,bug_root_cause,config,deploy_env --wait --limit 25`（cwd=scripts\memory-pipeline），多轮至 written=0。
- 失败 sha `3f7afb4afcee2f4ca2c6a2a60a75feb2eb1b3c0e` 由 cn_password 拦为 skipped，除非显式要入库才另议脱敏改写；成功写入走 ov CLI（timeout=120）。
- watchdog 日志/state 落 `$env:TEMP`、不在工作区留过程产物；锚点 `extract_decisions.py:223-246` 三态、`:285-374` process_repo、`:502-549` main。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "多仓库记忆提取管道hop14交接",
  "source_extraction_id": "191506f54d374579bc9b68ad3fa6a121",
  "version": 1,
  "memory_type": "entities"
}
-->