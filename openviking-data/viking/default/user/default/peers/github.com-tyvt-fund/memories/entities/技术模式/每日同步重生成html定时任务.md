# 每日同步重生成HTML定时任务
投资推送项目在每天 00:00（Asia/Shanghai）自动同步交易数据、仅在数据推进时重生成回测 HTML 的 DSH 定时任务。

## 任务配置
- 调度载体：DSH `dsh-schedule-task`，`new` 模式每天新会话，每天 00:00（Asia/Shanghai）触发
- 任务 ID：`schedule-5d62b849-f834-4898-bd0c-36a2a585a6bc`；首触发 2026-12-01 00:00 +08:00；`FREQ=DAILY`；Web 列表可见
- 脚本：`D:\repository\fund\daily_sync_and_regen.py`，含 `--dry-run`，日志追加到 `output/daily_sync_and_regen.log`
- “12点”含义：拉取刚结束的这一天（00:00 拉前一日），实现上不硬编码日期

## 执行逻辑
- 同步：`python sync_market_duckdb.py --skip-stockdb`；阶段2 StockDB 缺 `stock_sdk` 故跳过，保留阶段1公网拉数+阶段3 CSV→DuckDB
- 新数据判定：同步前后对比 `SELECT max(trade_date) FROM ts_point`，仅 `after > before` 才重生成，复用 `sync_meta.max_date` / `ts_point.trade_date`
- 重生成：`python backtest.py --mode trade`（rc==0 自动 refresh_panel 出 HTML）
- 判定抽成纯函数 `should_regenerate`，5 分支单测通过

## 验证与状态
- `py_compile` 通过；端到端实跑 rc=0，正确判定“无新数据→跳过重生成”
- 计划 `D:\plan\fund\session-fe236c75-48f3-4f77-a29d-2dc5933c0c16.md` 经 plan_review PASS（84/100），用户确认后落地
- 本地提交 `c0810e5`；`git push origin master` 两次因 `Connection was reset` 失败，需网络恢复后手动推送
- DB(11-28) 与 HTML(11-27) 不一致是验证副作用，产物在 `output/` 被 gitignore


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "技术模式",
  "name": "每日同步重生成HTML定时任务",
  "source_extraction_id": "116cb2eba32443418499921de2525959",
  "version": 1,
  "memory_type": "entities"
}
-->