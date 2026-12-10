# 每日同步并重新生成 HTML 任务
investment-push 项目有一个 DSH 定时任务，每天在 00:00 Asia/Shanghai 同步交易数据，并且仅在数据推进时重新生成 backtest HTML。

## 任务配置
- 调度器：DSH `dsh-schedule-task`，采用 `new` 模式，每天使用新会话，触发时间为 00:00 Asia/Shanghai。
- 任务 ID：`schedule-5d62b849-f834-4898-bd0c-36a2a585a6bc`；首次触发时间为 2026-12-01 00:00 +08:00；`FREQ=DAILY`；在 Web 列表中可见。
- 脚本：`D:\repository\fund\daily_sync_and_regen.py`；支持 `--dry-run`；日志追加写入 `output/daily_sync_and_regen.log`。
- “12:00”表示获取刚刚结束的那一天的数据（在 00:00 获取前一天）；实现不硬编码日期。
- 截至 2026-12-07，状态为 `active`，下一次本地运行时间为 2026-12-08 00:00 +08:00，最后一次投递时间为 2026-12-06 16:00:15.847 UTC；提示词要求报告同步前后的 `max(trade_date)`、是否获取到新数据、是否重新生成 HTML，以及日志路径；若退出码非零，则报告失败原因，且不要重新运行已完成步骤。

## 执行逻辑
- 同步：`python sync_market_duckdb.py --skip-stockdb`；由于缺少 `stock_sdk`，跳过阶段 2 StockDB，保留阶段 1 公开数据抓取以及阶段 3 CSV-to-DuckDB。
- 新数据检查：比较同步前后的 `SELECT max(trade_date) FROM ts_point`；仅当 `after > before` 时重新生成，复用 `sync_meta.max_date` / `ts_point.trade_date`。
- 重新生成：`python backtest.py --mode trade`；rc==0 时自动刷新面板以生成 HTML。
- 决策逻辑被提取为纯函数 `should_regenerate`，覆盖五个分支的单元测试均通过。

## 验证与状态
- `py_compile` 通过；端到端运行返回 rc=0，并在“无新数据”时正确跳过重新生成。
- 计划 `D:\plan\fund\session-fe236c75-48f3-4f77-a29d-2dc5933c0c16.md` 通过 plan_review（84/100），经用户确认，并已实施。
- 本地提交 `c0810e5`；`git push origin master` 两次因 `Connection was reset` 失败，因此网络恢复后需要手动推送。
- DB(11-28) 与 HTML(11-27) 不一致是验证产生的副作用；产物在 `output/` 下已被 gitignored。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "每日同步重生成HTML定时任务",
  "source_extraction_id": "2cc94bbe46c74f3798472ace074812e9",
  "peer_id": "github.com-tyvt-fund",
  "version": 2,
  "memory_type": "entities"
}
-->