# 双 PE 卖出
双 PE 清仓卖出规则是基金回测策略中的高优先级卖出规则。

## 触发条件
- 当大盘 PE 百分位高于 90% 或指数自身 PE 百分位高于 90% 时，触发清仓卖出。
- 该规则在决定是否清仓时不考虑浮动盈利。
- `DUAL_PE_CLEAR_SELL_PCT` 在 `config/backtest_risk.py` 中默认为 90.0。
- `DUAL_PE_CLEAR_SELL_ENABLED` 在 `config/backtest_risk.py` 中默认为 True。

## 代码使用
- 该规则在 `cn_broad_signal.py` 和 `cyb_signal.py` 中均有引用。
- 在当前代码中，该阈值被视为全局共享。
- 已在 `D:\repository\fund` 中扫描相关代码。

## 评估
- 它比分层极端止盈更激进，因为它使用 OR 条件且没有盈利过滤。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "strategy_rule",
  "name": "dual_pe_sell",
  "source_extraction_id": "6c19059d8ef342cf90dacb29dbe735fd",
  "version": 1,
  "memory_type": "entities"
}
-->