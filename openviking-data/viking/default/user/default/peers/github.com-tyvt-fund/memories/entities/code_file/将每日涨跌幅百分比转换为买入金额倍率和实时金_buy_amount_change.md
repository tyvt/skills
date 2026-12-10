# buy amount change.py（实体记录）
buy_amount_change.py 是基金仓库中的辅助模块，用于将每日涨跌幅百分比转换为买入金额倍率和实时金额显示行。

## 函数
- `change_multiplier(daily_change_pct, *, sensitivity=None, min_mult=None, max_mult=None)` 已存在，应复用，而不是从 JS `changeMultiplierFromPct` 中提取新函数。
- `backtest_html.py` 导入 `buy_amount_change.change_multiplier`。
- `buy_amount_config.py` 从该模块导入 `format_change_amount_line`、`make_change_amount_fn`、`resolve_change_scaled_amount` 和 `row_daily_change_pct`。
- 当 `daily_change_pct` 为 None 或 NaN 时，该函数返回 1.0；否则 raw = 1.0 - sensitivity * daily_change_pct，并限制在 [min_mult, max_mult] 范围内。
- `daily_change_pct` 是小数，因此 0.03 表示 +3%。

## 计算
- 它使用 `BUY_AMOUNT_CHANGE_*` 配置常量计算 `amount = base * clamp(1 - sensitivity * daily_change, min, max)`。
- 当 sensitivity=10 时，下跌 3% 对应 1.30x，上涨 3% 对应 0.70x。
- `sensitivity`、`min_mult` 和 `max_mult` 可按调用进行覆盖。
- 默认值来自 `BUY_AMOUNT_CHANGE_SENSITIVITY`、`BUY_AMOUNT_CHANGE_MIN_MULT` 和 `BUY_AMOUNT_CHANGE_MAX_MULT`。

## 复用指引
- 该函数是 backtest HTML 中基于日期的倍率生成的预期共享实现。
- `make_change_amount_fn` 和 `format_change_amount_line` 通过 `buy_amount_config.py` 支持模拟和实时买入金额显示。

<!-- MEMORY_FIELDS
{
  "category": "code_file",
  "name": "buy_amount_change",
  "source_extraction_id": "43644dd0c2174e5d8fcd1be7b0c457dc",
  "peer_id": "github.com-tyvt-fund",
  "version": 2,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "code_file",
  "name": "buy_amount_change",
  "source_extraction_id": "43644dd0c2174e5d8fcd1be7b0c457dc",
  "peer_id": "github.com-tyvt-fund",
  "version": 2,
  "memory_type": "entities"
}
-->