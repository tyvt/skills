# daily sync and regen.py（实体记录）
`D:\repository\fund\daily_sync_and_regen.py` 是投资推送项目中同步交易数据并按条件重生成回测 HTML 的脚本。
## 执行逻辑
- 同步命令：`python sync_market_duckdb.py --skip-stockdb`；第二阶段 StockDB 因缺少 `stock_sdk` 被跳过，保留第一阶段公开抓取和第三阶段 CSV 到 DuckDB。
- 新数据判断：比较同步前后 `SELECT max(trade_date) FROM ts_point`；仅当同步后日期大于同步前日期时重生成。
- 重生成命令：`python backtest.py --mode trade`；退出码为 0 时自动刷新面板生成 HTML。
- 决策逻辑已提取为纯函数 `should_regenerate`。
- 实现复用 `sync_meta.max_date` / `ts_point.trade_date`。
## 运行方式
- 脚本支持 `--dry-run`。
- 日志追加到 `output/daily_sync_and_regen.log`。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "脚本",
  "name": "daily_sync_and_regen.py",
  "source_extraction_id": "ebe2f5af3ff047a8866db7553652210e",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "脚本",
  "name": "daily_sync_and_regen.py",
  "source_extraction_id": "ebe2f5af3ff047a8866db7553652210e",
  "version": 1,
  "memory_type": "entities"
}
-->