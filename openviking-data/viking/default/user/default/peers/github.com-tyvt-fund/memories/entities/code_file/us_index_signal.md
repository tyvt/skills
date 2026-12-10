# us index signal.py（实体记录）


# us_index_signal.py
us_index_signal.py 是 fund 仓库的信号模块，在信号评估时渲染 US 指数 DCA 买入金额字段。

## 上下文
- 于 2026-12-09 在 `D:\repository\fund\us_index_signal.py` 中观察到。

## 买入金额字段
- 在第 138 行，模块设置 `amount = config.US_DAILY_DCA_AMOUNT`。
- 在第 143 行，用字面模板 `当前定投：每交易日买入 {amount:.0f} 元` 构建 `buy_line`。
- 在第 169-171 行，把 `amount` 赋给 `signal_eval["buy_amount"]`、`signal_eval["buy_amount_base"]` 和 `signal_eval["buy_amount_effective"]`。
- 在第 172 行，用字面模板 `买入金额: **{amount:.0f} 元**` 构建 `signal_eval["buy_amount_line"]`。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_file",
  "name": "us_index_signal",
  "source_extraction_id": "118a0bb571aa42f8b55f5205966291e0",
  "version": 1,
  "memory_type": "entities"
}
-->