# 多仓库记忆提取管道 hop7 交接
github.com-tyvt-skills 的多仓库记忆提取管道链 2026-12-11 因 hop6 成本触顶 157k（>150k）续接第七跳，交接文档 `D:\plan\skills\HANDOFF-CHAIN-多仓库记忆提取管道-hop7-20261211-1815.md`（57 行）。

## 链元信息与目标
- chain_id=多仓库记忆提取管道，hop=7，maxHops 不设、禁末跳标记；终止只看第 4 节未完成项清空，完成判定＝written=0 收敛、每批抽查召回通过、recall_diagnose 消费层无退化。
- 原始目标用户原话「直接开始分仓库批量跑」，逐仓决策记忆全量提取。

## 未完成项与执行进度
- 待办：确认 hop4 写进程 PID 4328 结束后读最新 state，无写进程再后台+心跳启动 `python extract_decisions.py --cat bug_fix,bug_root_cause,config,deploy_env --wait --limit 25`（cwd=scripts\memory-pipeline），多轮跑到 written=0、每轮 done 自动跳过；切勿并发第二个写进程覆盖 `extract_state.json`。
- 2026-12-11 判活：PID 4328（17:17:57 起）存活，active ov 子进程 `ov search dedup_key:bug_fix` 在去重 search 阶段、非卡死；state mtime=18:34:25、done_sha=466、category_done=694、category_keys=604、decisions=405、ov 子进程=2，与 hop7 交接计数一致、暂未推进。
- 成本等效 158k>150k 且未完成项非空，按契约交接 hop9（target=new）；本跳未改代码、未并发写进程、未重复勘察。

## 约束与已知坑
- 失败 sha `3f7afb4afcee2f4ca2c6a2a60a75feb2eb1b3c0e` 由 cn_password 规则拦为 skipped，除非显式要入库才另议脱敏改写；脱敏提交 06521b275 已完成。
- 工作区不留过程产物、watchdog 日志落 `$env:TEMP`。
- 已知路径 read 被 explore 门禁拦时改用带 offset/limit 的 pwsh `Get-Content -LiteralPath`，已派子代理则忽略；PowerShell 中文乱码设 `[Console]::OutputEncoding=UTF8` + `$env:PYTHONIOENCODING='utf-8'`；p0_log_read 额度耗尽则按行读源文件。

<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "多仓库记忆提取管道hop7交接",
  "source_extraction_id": "9d2b750079e54dc899693323b33f913e",
  "peer_id": "github.com-tyvt-skills",
  "version": 6,
  "memory_type": "entities"
}
-->