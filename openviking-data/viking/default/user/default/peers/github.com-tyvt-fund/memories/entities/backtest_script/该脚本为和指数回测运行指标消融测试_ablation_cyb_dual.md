# ablation cyb dual.py（实体记录）
该脚本为 CYB (399006) 和 STAR 50 (000688) 指数回测运行指标消融测试。

## 描述
- 该脚本位于 D:\repository\fund\scripts\ablation_cyb_dual.py。
- 它为每个 case 使用独立的 worker subprocess。
- 每个 case 在导入 backtest modules 并运行 `backtest_all` 之前，会设置环境变量或通过 monkey-patch 修改模块常量。
- 该脚本的设计目标是不修改 production code 或默认值。

## 回测范围
- 目标指数代码为 399006 和 000688。
- 将 LOOKAHEAD 设置为 20。
- Sentinel 值包括 HUGE_PCT=1e9、HUGE_POSITIVE=1e9 和 HUGE_NEGATIVE=-1e9。

## 消融测试 case
- Baseline 使用所有默认参数，并标记为 quick。
- Buy-gate case 包括 no_peg、no_price 和 no_market。
- Price-location 子参数 case 包括 no_year_range、no_drawdown、no_trend 和 no_mid_range；no_drawdown 仅适用于 000688。
- no_sell 通过 sell env flags 禁用所有卖出，并使用 no_trailing patch。
- no_extreme_sell 仅禁用 valuation extreme selling，并保留 trailing take-profit。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "backtest_script",
  "name": "ablation_cyb_dual",
  "source_extraction_id": "869d37ae4c644e6f87c8216ddaac6190",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "backtest_script",
  "name": "ablation_cyb_dual",
  "source_extraction_id": "869d37ae4c644e6f87c8216ddaac6190",
  "version": 1,
  "memory_type": "entities"
}
-->