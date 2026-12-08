# 买入金额变动模块
fund 仓库中把每日涨跌幅转换为越跌越买规则下买入金额倍数的模块。

## 描述
- 位于 fund 仓库，被 `backtest_html.py` 以 `buy_amount_change.change_multiplier` 导入。
- 提供 `change_multiplier(daily_change_pct: float | None, *, sensitivity: float | None = None, min_mult: float | None = None, max_mult: float | None = None) -> float`。

## 计算
- 实现 `amount = base * clamp(1 - sensitivity * daily_change, min, max)`；`daily_change_pct` 为小数，例如 0.03 表示 +3%。
- sensitivity=10 时，下跌 3% 得 1.30x，上涨 3% 得 0.70x。
- `daily_change_pct` 为 None 或 NaN 时返回 1.0；否则 raw = 1.0 - sensitivity * daily_change_pct，并钳制到 [min_mult, max_mult]。
- 支持每次调用覆盖 `sensitivity`、`min_mult` 和 `max_mult`。

## 配置默认值
- 默认值来自配置常量 `BUY_AMOUNT_CHANGE_SENSITIVITY`、`BUY_AMOUNT_CHANGE_MIN_MULT` 和 `BUY_AMOUNT_CHANGE_MAX_MULT`。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "代码模块",
  "name": "buy_amount_change",
  "source_extraction_ids": [
    "28ceb5f2f9814ffd9b65f9d5dc14b6b5",
    "90ffe048f64b46a4bbbc85987c2f543f"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->