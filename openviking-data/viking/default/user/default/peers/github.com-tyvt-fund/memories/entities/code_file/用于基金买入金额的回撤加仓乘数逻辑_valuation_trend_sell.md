# valuation trend sell.py（实体记录）
valuation_trend_sell.py 包含用于基金买入金额的回撤加仓乘数逻辑。

## 回撤加仓乘数
- `drawdown_amount_multiplier(pct_below_high, index_code=None)` 返回相对 252 日高点的回撤加仓乘数。
- 红利指数 H30269、000922 和 930955 始终返回 1.0，因为其回撤加仓已移除。
- 双创指数 399006 和 000688 使用 `get_addon_ladder`，采用 20%/30% 阶梯和严格 `>` 阈值，`pct_below_high` 以 0-1 小数表示。
- 其他指数或 `index_code=None` 保留旧的 25%/35% 阶梯，并使用 `>=` 阈值。
- 旧阶梯在 drawdown >= 0.35 时返回 2.0，在 drawdown >= 0.25 时返回 1.5，否则返回 1.0；drawdown 为 None 时返回 1.0。

## 配置
- 该函数从 `config` 导入 `DIVIDEND_B_GATE_INDEX_CODES` 和 `get_addon_ladder`。
- 附近的格式化辅助函数对 None、非有限值、负值或大于 1 的值返回 `—`，否则将 `value * 100` 格式化为一位小数并附加百分号。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_file",
  "name": "valuation_trend_sell",
  "source_extraction_id": "43644dd0c2174e5d8fcd1be7b0c457dc",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_file",
  "name": "valuation_trend_sell",
  "source_extraction_id": "43644dd0c2174e5d8fcd1be7b0c457dc",
  "version": 1,
  "memory_type": "entities"
}
-->