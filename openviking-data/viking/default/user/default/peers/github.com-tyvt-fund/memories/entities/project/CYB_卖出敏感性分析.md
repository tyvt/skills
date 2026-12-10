# CYB 卖出敏感性分析
2026-12-07，CYB 卖出敏感性分析检验了 399006（ChiNext）和 000688（STAR 50）的单端点卖出结论是否在多个回测端点上成立。

## 设置与产物
- 脚本 `D:\repository\fund\scripts\ablation_cyb_sell_sensitivity.py` 于 2026-12-07 创建；纯分析，未改动生产代码。
- 输出 `output/ablation/cyb_dual_sell_sensitivity.md`；最初由后台任务 "Run sell sensitivity across 8 endpoints"（约 3m43s）生成，随后以 "Re-run sensitivity with NaN handling" 重新运行。
- 回测起点 = 各指数基准日；端点为 2019-12-31 至 2025-12-31，以及最新端点（数据截至 2026-12-04）。
- 比较当前卖出（valuation-extreme sell + trailing take-profit）与禁用所有卖出的 buy-only；delta XIRR = buy-only - current sell，正值表示 buy-only 更好。

## 发现
- 399006：buy-only XIRR 在 8 个有效端点中的 6 个更高（75%），支持 current sell 拖累表现这一判断。
- 000688：buy-only XIRR 仅在 5 个有效端点中的 1 个更高（20%），因此此前的单端点结论属于端点偏差，不能为关闭卖出提供依据。
- 无效的 000688 端点（数据不足，XIRR NaN）：2019-12-31、2020-12-31、2021-12-31；`cache/cn/index_perf_000688.csv` 从 2020-07-23 开始，共 1546 行。
- 记录的判断规则：如果 buy-only 仅在少数端点领先，则结论属于端点偏差；只有多数端点领先才足以支持关闭卖出。
- 敏感性结论已于 2026-12-07 写入主报告 `output/ablation/cyb_dual_index_ablation.md`。

## 双层止盈 SOP 的数据可用性
- `cyb_price.csv`：date、close、high、low、open、volume；4010 行，2010-06-01 至 2026-12-04；CYB PE 204 行，2010-06-30 至 2026-12-04。
- 000688 和 000906 的列：date、change_pct、close、high、low、open、rolling_pe、trading_value、trading_vol；000906 在 2007-01-15 至 2026-12-04 期间有 4836 行（PE non-null 为 3686），trading_value non-null 为 4836。
- 找到的辅助函数：`attach_pct_above_low(panel, lookback_days=60, close_col="close")` 和 `attach_ma_trend(panel, ma_days=200, slope_lookback=60, close_col="close")`.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "project",
  "name": "cyb_sell_sensitivity",
  "source_extraction_id": "9f7f904deb7640d399096043be6e0e11",
  "version": 1,
  "memory_type": "entities"
}
-->