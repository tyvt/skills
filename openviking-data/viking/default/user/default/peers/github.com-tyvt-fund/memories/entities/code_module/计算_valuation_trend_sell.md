# valuation trend sell.py（实体记录）
一个基金仓库模块，用于计算 252-day-high drawdown addon multipliers。

## 描述
- 位于 D:\repository\fund\valuation_trend_sell.py；提供的摘录覆盖 46 行中的第 20-46 行。
- 定义了 drawdown_amount_multiplier(pct_below_high, index_code=None)，用于 252-day-high drawdown addon multipliers。
- 使用 _num 转换 pct_below_high，当值为 None 时返回 1.0。

## 阶梯规则
- 从 config 导入 get_addon_ladder，并在可用时使用 index_code-specific ladders。
- 分红指数 H30269、000922 和 930955 使用 index-specific B ladder。
- 399006 和 000688 指数使用 20%/30% ladder，采用严格 > 阈值和 0-1 小数输入。
- 其他指数，或 index_code=None，保留 legacy 25%/35% >= ladder，以保持向后兼容。

## 旧版乘数
- 使用 custom ladder 时，该函数返回第一个满足 drawdown > threshold 的 threshold 对应的 multiplier，否则返回 1.0。
- 使用 legacy ladder 时，drawdown >= 0.35 返回 2.0。
- 使用 legacy ladder 时，drawdown >= 0.25 返回 1.5。
- 否则该函数返回 1.0。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_module",
  "name": "valuation_trend_sell",
  "source_extraction_id": "93018c9fbd23497597532f05ae5bc891",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_module",
  "name": "valuation_trend_sell",
  "source_extraction_id": "93018c9fbd23497597532f05ae5bc891",
  "version": 1,
  "memory_type": "entities"
}
-->