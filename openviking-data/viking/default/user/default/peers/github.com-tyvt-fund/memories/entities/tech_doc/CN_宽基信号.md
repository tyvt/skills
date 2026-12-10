# CN 宽基信号
fund 仓库中的 cn_broad_signal.py 模块用于 investment push 项目中评估 CN 宽基指数的买入和卖出信号。

## 移动止盈卖出
- CN 宽基卖出路径调用 trailing_sell_hit，传入 close、来自 recent_signal_buy_avg 的 cost_basis、来自 peak_since_last_buy 的 peak_price，以及来自 days_since_last_buy 的 days_since_buy。
- 移动卖出阈值在脚本中硬编码为：min_unrealized_gain_pct=0.50、trailing_drawdown_pct=0.15 和 min_hold_days=90。
- 卖出原因称，在浮盈至少 50% 后，又从峰值回撤至少 15% 时触发 trailing take-profit。
- 该标准标记为“trailing take-profit sell”；函数返回 is_sell、sell_criteria 和 sell_summary。

## 买入评估
- evaluate_cn_broad_buy(snapshot, *, buy_only=False) 结合股债利差和价格位置；其 docstring 表示 PE/PB 阈值已被移除。
- 买入逻辑读取 spread_percentile 和 year_range_position，并在指数接近年内低点时降低最低 spread percentile。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "tech_doc",
  "name": "cn_broad_signal",
  "source_extraction_id": "a7685c016a28446fbee3ca3eba0109e2",
  "version": 1,
  "memory_type": "entities"
}
-->