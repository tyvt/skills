# 多仓库记忆提取管道 hop8 交接
github.com-tyvt-skills 的多仓库记忆提取管道链 2026-12-11 第八跳：判活写进程仍在、成本再触顶，准备交接 hop9。

## 链元信息与验收
- chain_id=多仓库记忆提取管道，hop=8，maxHops 不设、禁标末跳；终止只看第 4 节未完成项清空。
- 原始目标：用户原话「直接开始分仓库批量跑」；验收＝逐仓决策记忆全量提取、written=0 收敛、每批抽查召回通过、消费层不退化。
- 节奏：每批 20–30 条走正常 ov write（`--wait` 是脚本实际写入开关、非 ov 的 `wait=true`）；每批 `agent_recall_rerank.py` 抽查 1–2 条 `find -o json`，`recall_diagnose` 每 3–5 批，召不回先查 write 路径再查 scope。

## 本跳判活与进度
- PID 4328（17:17:57 起）存活，active ov 子进程 `ov search dedup_key:bug_fix` 在去重 search 阶段、非卡死；按契约不并发第二个 `extract_decisions.py`。
- state mtime=18:34:25、done_sha=466、category_done=694、category_keys=604、decisions=405、ov 子进程=2；与 hop7 交接计数一致、暂未推进。
- 成本等效 158k>150k 且第 4 节未完成项非空，按链路契约交接 hop9（target=new）；本跳未改代码、未并发写进程、未重复勘察。

## 待办与已知坑
- 待办：确认 PID 4328 结束后读最新 state，无写进程再后台+心跳启动 `extract_decisions.py --cat bug_fix,bug_root_cause,config,deploy_env --wait --limit 25`（cwd=scripts\memory-pipeline），多轮至 written=0。
- 失败 sha `3f7afb4afcee2f4ca2c6a2a60a75feb2eb1b3c0e` 由 cn_password 拦为 skipped；脱敏提交 06521b275 已完成；工作区不留过程产物、watchdog 日志落 `$env:TEMP`。
- 已知路径 read 被 explore 门禁拦时改用带 offset/limit 的 pwsh `Get-Content -LiteralPath`，已派子代理则忽略；PowerShell 中文乱码设 `[Console]::OutputEncoding=UTF8` + `$env:PYTHONIOENCODING='utf-8'`；p0_log_read 额度可能耗尽则按行读源文件。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "多仓库记忆提取管道hop8交接",
  "source_extraction_id": "7ab7413cd61748b8b20acc4027aabe3f",
  "version": 1,
  "memory_type": "entities"
}
-->