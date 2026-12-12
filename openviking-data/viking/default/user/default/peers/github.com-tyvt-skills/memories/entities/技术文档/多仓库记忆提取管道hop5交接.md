# 多仓库记忆提取管道 hop5 交接
github.com-tyvt-skills 于 2026-12-11 因 hop4 会话成本触顶 153k 续接第五跳；交接文档 `D:\plan\skills\HANDOFF-CHAIN-多仓库记忆提取管道-hop5-20261211-1724.md`（58 行），目标「直接开始分仓库批量跑」，逐仓决策记忆全量提取且消费层不退化。

## 链元信息与节奏
- chain_id=多仓库记忆提取管道；hop=5；maxHops 不设、禁末跳标记；完成判定 written=0 收敛、每批抽查召回通过、recall_diagnose 消费层无退化；written=0 且抽查通过则清第4节、链路终止、不排程；再触顶且未完成项非空则交接 hop=6（target=new）。
- 每批 20–30 条走正常 ov write，不加 ov `wait=true`（脚本 `--wait` 才是写入开关）。
- `agent_recall_rerank.py` 每批抽查 1-2 条 `find -o json`；`recall_diagnose` 每 3-5 批；召不回先查 write 路径再查 scope，不先怀疑索引。

## 未完成项与执行方式
- 待办：确认上一轮 `extract_decisions.py` 后台写入结束并读最新 state，切勿并发第二个写进程覆盖 `extract_state.json`。
- 后台+心跳启动 `python extract_decisions.py --cat bug_fix,bug_root_cause,config,deploy_env --wait --limit 25`（cwd=`scripts\memory-pipeline`），多轮至 written=0。
- 成本已触顶禁宽搜/整读/重复勘察，下一跳直接开跑；`--check` 须在 cwd=`scripts\memory-pipeline` 跑。

## 判活与写入结论
- 2026-12-11 判活：hop4 写进程 PID 4328（17:17:57 起，`--wait --limit 25`）仍在跑，active `ov.exe` 做 `ov search dedup_key:...` 去重；state mtime 17:23:46→17:51:53 持续推进、健康非卡死；done_sha=466，category_done 45→332，category_keys 43→275。
- stdout 被 Python 缓冲时 watchdog STALL 是假阳性，以 state mtime/进程/ov 子进程判活。
- 失败 sha `3f7afb4afcee2f4ca2c6a2a60a75feb2eb1b3c0e` 由 cn_password 拦为 skipped，除非显式要入库才另议脱敏改写。
- 本跳未改代码、未并发第二个写进程；py_compile + selftest exit=0；代码改动已 commit `06521b275`（未 push）。

## 约束与已知坑
- Python 中文乱码设 `[Console]::OutputEncoding=UTF8` + `$env:PYTHONIOENCODING='utf-8'`。
- watchdog 日志/state 落 `$env:TEMP`，不在项目目录；失败写入临时 md 被 finally 删除，看完整 stderr 用 monkeypatch `extract_decisions.ov` 捕获。
- `extract_state.json`/`changed_files_ab_report.json` 为 modified、若干 `_*.py`/`ov_*.py` 为 untracked，非本会话产物不要清理；仅 `__pycache__` 由 py_compile 生成。
- 锚点：`extract_decisions.py:223-246` _write_with_retry 三态、`:285-374` process_repo、`:502-549` main（`:509` --limit）；`write_memory.py:21/26/29/49-62` check 脱敏。

<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "多仓库记忆提取管道hop5交接",
  "source_extraction_id": "b48a4a78912e4562b141a5bef171ca93",
  "peer_id": "github.com-tyvt-skills",
  "source_extraction_ids": [
    "7da9794d49024a93bb3d0ba1f335d117",
    "7dec36c74ca146e580b8cbab42014b58"
  ],
  "version": 8,
  "memory_type": "entities"
}
-->