# SQLite 前端移植
在 2026-12-07 的 pipeline 映射之后，fund 仓库的移植工作使用 SQLite 数据/历史记录以及前端买入/卖出计算。

## 数据契约
- 为实现 SQLite 可移植性，`backtest_html.py:406` 将 `payload` 序列化为 `data_json`，`backtest_html.py:480` 注入 `const ALL_DATA = {data_json};`。
- JavaScript 在 `backtest_html.py:941`、`:1181`、`:1190`、`:1194`、`:1200` 和 `:1204` 处使用 `ALL_DATA`。
- 生成的 HTML 显示该 `payload` 中有一个日期列表和一个 `closes` 数组。

## 要求方向
- 2026-12-07，用户删除了交易时段 5 分钟 `push.py` 任务，并要求进行纯前端移植：使用 SQLite 存储数据/历史记录，并在前端进行买入/卖出计算。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "project",
  "name": "sqlite_frontend_port",
  "source_extraction_id": "54a512b53e8b4877933a468176d71384",
  "version": 1,
  "memory_type": "entities"
}
-->