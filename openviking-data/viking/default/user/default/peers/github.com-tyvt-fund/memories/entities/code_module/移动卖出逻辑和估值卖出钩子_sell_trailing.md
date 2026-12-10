# sell trailing.py（实体记录）
该模块为基金回测引擎实现移动卖出逻辑和估值卖出钩子。

## 描述
- 该脚本位于 D:\repository\fund\sell_trailing.py。
- `simulate_trades_trailing` 遍历样本行，将每行转换为 dict，并从配置的值列读取价格、从 `_dt` 读取日期。
- 它支持买入函数、估值卖出函数、分批部分卖出和移动止损退出。

## 卖出钩子输入
- 当存在 `valuation_sell_fn` 时，引擎会将 `recent_signal_buy_avg`、`peak_since_last_buy`、`cost_basis` 和 `peak_price` 注入 `val_row`。
- 空仓位传入成本 0，以便 extreme tracker 在下一个仓位之前清除过期的阶段状态。
- 引擎将卖出函数结果规范化为 `val_is_sell` 和 `val_fraction`。

## 交易行为
- 估值卖出的比例大于或等于 1.0 会触发全部卖出；比例大于 0 且小于 1.0 会触发部分卖出。
- 如果没有 `valuation_sell_fn`，则使用分批卖出和移动回撤逻辑。
- 止盈后的重新买入可以通过 `rebuy_allowed_after_take_profit` 根据收益和阶段触发状态进行阻止。
- 返回的指标包括 buy_count、sell_count、total_bought、total_sold、final_units、final_price、final_date、final_value、profit 和 return_pct。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_module",
  "name": "sell_trailing",
  "source_extraction_id": "869d37ae4c644e6f87c8216ddaac6190",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_module",
  "name": "sell_trailing",
  "source_extraction_id": "869d37ae4c644e6f87c8216ddaac6190",
  "version": 1,
  "memory_type": "entities"
}
-->