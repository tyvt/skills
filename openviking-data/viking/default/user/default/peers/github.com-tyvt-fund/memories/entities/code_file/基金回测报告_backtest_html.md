# backtest html.py（实体记录）
backtest_html.py 构建基金回测报告，将每日表格转换为图表序列，并计算客户端交易统计。

## Python Series 约定
- `_table_to_series` 返回 `dates`、`closes`、`buys`、`sells`、`buy_amounts`、`ma200` 和 `cond_by_date`；空表会产生空数组和空 dict。
- 当表格包含 `buy_amount` 列时，`has_amount` 为 true；`buy_amounts` 仅在买入行接收金额，否则为 0.0。
- 当 `cond_json` 存在时，`has_cond` 为 true；有效 JSON 会按日期加载到 `cond_by_date`。
- `ma200` 是对 closes 执行 `rolling(200, min_periods=200).mean()`，因此前 199 个值为 null。

## 客户端统计
- `filterSeries` 按开始/结束日期筛选，并将缺失的 `buy_amounts` 默认为 0。
- `simulateTradeStats` 仅保留 `close > 0` 的行，放入并行数组 `vIdx`、`vClose`、`vBuy`、`vAmt` 和 `vSell`。
- `simulateTradeStats` 统计买入次数，累加 `units`、`cash`、`totalBought` 和 `totalUnitsBought`，并跟踪 NAV/flow 数组。
- `RISK_FREE_RATE` 为 0.024，`TRADING_DAYS` 为 252。
- 正的买入金额会被排序后放入 `posAmts`，加仓检测使用基准 `BUY_AMOUNT_BASE`，判断条件为 `isAdd = vAmt[k] > baseline`。

## 渲染
- `render()` 筛选所选序列，计算统计数据，构建图表数据和文本，更新 stats/sample 元素，并渲染图表建议提示。
- `BUY_AMOUNT_BASE` 由 `BUY_AMOUNT_DEFAULT` 注入，建议金额为 `Math.round(BUY_AMOUNT_BASE * data.mult)`。
- `changeMultiplierFromPct` 在 null/NaN 时返回 1，并将 `1 - CHANGE_SENSITIVITY * pct` 限制在 `CHANGE_MIN_MULT` 和 `CHANGE_MAX_MULT` 之间。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_file",
  "name": "backtest_html",
  "source_extraction_id": "43644dd0c2174e5d8fcd1be7b0c457dc",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_file",
  "name": "backtest_html",
  "source_extraction_id": "43644dd0c2174e5d8fcd1be7b0c457dc",
  "version": 1,
  "memory_type": "entities"
}
-->