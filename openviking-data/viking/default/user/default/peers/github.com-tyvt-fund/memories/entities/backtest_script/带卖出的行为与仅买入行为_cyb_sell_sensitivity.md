# ablation cyb sell sensitivity.py（实体记录）
该脚本在多个回测终点上比较带卖出的行为与仅买入行为，以检验卖出结论是否受到终点偏差影响。

## 描述
- 该脚本位于 D:\repository\fund\scripts\ablation_cyb_sell_sensitivity.py。
- 它针对指数代码 399006 和 000688。
- 它比较 `with_sell` 和 `no_sell` 两种情况。
- 其说明的动机是，终点为 latest 的单终点回测发现不卖出的 XIRR 更高，而双创市场在 2026-12 处于高位，因此怀疑存在终点偏差。

## 回测设置
- 默认终点为 2019-12-31、2020-12-31、2021-12-31、2022-12-31、2023-12-31、2024-12-31、2025-12-31 和 latest。
- `with_sell` 情况保持启用估值极端卖出和移动止盈。
- `no_sell` 情况通过将 CYB_SELL_ENABLED、CYB_SELL_EXTREME_ENABLED 和 CN_BROAD_000688_SELL_EXTREME_ENABLED 设置为 0 来禁用所有卖出。
- 每种情况在单独的 worker 子进程中运行，并写入一个 JSON payload。

## 输出
- 指标包括 buy_count、sell_count、xirr_pct、max_drawdown_pct、annualized_return_pct 和 return_pct。
- 报告写入 output/ablation/cyb_dual_sell_sensitivity.md。
- 报告统计在有效终点中不卖出的 XIRR 更高的次数，并将 XIRR 为 NaN 的终点列为无效。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "backtest_script",
  "name": "cyb_sell_sensitivity",
  "source_extraction_id": "869d37ae4c644e6f87c8216ddaac6190",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "backtest_script",
  "name": "cyb_sell_sensitivity",
  "source_extraction_id": "869d37ae4c644e6f87c8216ddaac6190",
  "version": 1,
  "memory_type": "entities"
}
-->