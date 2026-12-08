# Summary
On 2026-12-07, after running a PE-percentile sell-threshold sensitivity sweep of about 68 backtests, the assistant recommended using a threshold of 90 instead of 85 for the fund backtest sell rule. Threshold 90 was better or near-best at three of four CYB endpoints and highest for KC at the 2025 endpoint; trigger days fell from 787 at threshold 85 to 574 at 90, and adding a 50% gain filter was non-binding. On 2026-12-04 the market PE percentile was 48.55, CYB self PE percentile 13.69 and KC self PE percentile 63.69, all below 90, so no trigger would fire currently. Production code was not changed; the recommendation depends on separate NAV-level drawdown verification.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
started background job bash-41526b97d7824e1c ("Run PE-percentile sell threshold sensitivity sweep")
**assistant [peer=github.com-tyvt-fund]**: Job started. Let me check progress.
**user [peer=github.com-tyvt-fund]**: done baseline
done no_sell
done mkt_80
done mkt_85
done mkt_90
done mkt_95
done self_80
done self_85
done self_90
done self_95
done or_75
done or_80
done or_85
done or_90
done or_95
done or_85_gain50
WROTE C:\Users\ADMINI~1\AppData\Local\Temp\fund_sell_sens_out.json

=== XIRR (%) / MDD / sell-count by case / endpoint ===
case          end          CYB_xirr  CYB_mdd CYB_sell  KC_xirr   KC_mdd  KC_sell
baseline      2021-12-31      20.72   -60.01     0.00       NA       NA     0.00
baseline      2023-12-31       6.93   -60.01     0.00   -11.11   -17.28     0.00
baseline      2025-12-31      13.54   -60.01     0.00    21.98   -17.98     2.00
baseline      latest           7.50   -60.01     0.00    15.72   -46.24     2.00
no_sell       2021-12-31      20.72   -60.01     0.00       NA       NA     0.00
no_sell       2023-12-31       6.93   -60.01     0.00   -11.11   -17.28     0.00
no_sell       2025-12-31      13.54   -60.01     0.00    21.87   -17.98     0.00
no_sell       latest           7.50   -60.01     0.00    16.07   -46.24     0.00
mkt_80        2021-12-31      12.18   -60.01     2.00       NA       NA     0.00
mkt_80        2023-12-31       7.73   -60.01     2.00   -11.11   -17.28     0.00
mkt_80        2025-12-31      10.01   -60.01     3.00    26.79   -17.98     1.00
mkt_80        latest           8.69   -60.01     3.00    19.06   -46.24     1.00
mkt_85        2021-12-31      12.90   -60.01     2.00       NA       NA     0.00
mkt_85        2023-12-31       8.32   -60.01     2.00   -11.11   -17.28     0.00
mkt_85        2025-12-31      10.22   -60.01     2.00    21.87   -17.98     0.00
mkt_85        latest          10.03   -60.01     3.00    19.28   -46.24     1.00
mkt_90        2021-12-31      12.59   -60.01     2.00       NA       NA     0.00
mkt_90        2023-12-31       8.07   -60.01     2.00   -11.11   -17.28     0.00
mkt_90        2025-12-31      10.09   -60.01     2.00    21.87   -17.98     0.00
mkt_90        latest          10.47   -60.01     3.00    24.22   -46.24     1.00
mkt_95        2021-12-31      15.80   -60.01     2.00       NA       NA     0.00
mkt_95        2023-12-31      10.69   -60.01     2.00   -11.11   -17.28     0.00
mkt_95        2025-12-31      11.49   -60.01     2.00    21.87   -17.98     0.00
mkt_95        latest           7.93   -60.01     2.00    16.07   -46.24     0.00
self_80       2021-12-31      13.56   -60.01     2.00       NA       NA     0.00
self_80       2023-12-31       8.85   -60.01     2.00   -11.11   -17.28     0.00
self_80       2025-12-31      10.50   -60.01     2.00    22.61   -17.98     1.00
self_80       latest           6.85   -60.01     2.00    16.16   -46.24     1.00
self_85       2021-12-31      14.46   -60.01     2.00       NA       NA     0.00
self_85       2023-12-31       9.59   -60.01     2.00   -11.11   -17.28     0.00
self_85       2025-12-31      10.89   -60.01     2.00    24.18   -17.98     1.00
self_85       latest           7.28   -60.01     2.00    17.25   -46.24     1.00
self_90       2021-12-31      15.36   -60.01     1.00       NA       NA     0.00
self_90       2023-12-31       5.95   -60.01     1.00   -11.11   -17.28     0.00
self_90       2025-12-31      11.12   -60.01     1.00    25.84   -17.98     1.00
self_90       latest           6.10   -60.01     1.00    18.40   -46.24     1.00
self_95       2021-12-31      16.25   -60.01     1.00       NA       NA     0.00
self_95       2023-12-31       6.95   -60.01     1.00   -11.11   -17.28     0.00
self_95       2025-12-31      11.52   -60.01     1.00    21.87   -17.98     0.00
self_95       latest           6.60   -60.01     1.00    21.05   -46.24     1.00
or_75         2021-12-31      10.81   -60.01     2.00       NA       NA     0.00
or_75         2023-12-31       6.62   -60.01     2.00   -11.11   -17.28     0.00
or_75         2025-12-31       9.54   -60.01     3.00    14.32   -17.98     1.00
or_75         latest           8.27   -60.01     3.00    10.38   -46.24     1.00
or_80         2021-12-31      11.47   -60.01     2.00       NA       NA     0.00
or_80         2023-12-31       7.15   -60.01     2.00   -11.11   -17.28     0.00
or_80         2025-12-31       9.72   -60.01     3.00    22.61   -17.98     1.00
or_80         latest           8.43   -60.01     3.00    16.16   -46.24     1.00
or_85         2021-12-31      12.17   -60.01     2.00       NA       NA     0.00
or_85         2023-12-31       7.73   -60.01     2.00   -11.11   -17.28     0.00
or_85         2025-12-31       9.92   -60.01     2.00    24.18   -17.98     1.00
or_85         latest           9.79   -60.01     3.00    17.25   -46.24     1.00
or_90         2021-12-31      13.45   -60.01     2.00       NA       NA     0.00
or_90         2023-12-31       8.76   -60.01     2.00   -11.11   -17.28     0.00
or_90         2025-12-31      10.45   -60.01     2.00    25.84   -17.98     1.00
or_90         latest          10.75   -60.01     3.00    18.40   -46.24     1.00
or_95         2021-12-31      14.86   -60.01     2.00       NA       NA     0.00
or_95         2023-12-31       9.92   -60.01     2.00   -11.11   -17.28     0.00
or_95         2025-12-31      11.07   -60.01     2.00    21.87   -17.98     0.00
or_95         latest           7.47   -60.01     2.00    21.05   -46.24     1.00
or_85_gain50  2021-12-31      12.17   -60.01     2.00       NA       NA     0.00
or_85_gain50  2023-12-31       7.73   -60.01     2.00   -11.11   -17.28     0.00
or_85_gain50  2025-12-31       9.92   -60.01     2.00    24.18   -17.98     1.00
or_85_gain50  latest           9.79   -60.01     3.00    17.25   -46.24     1.00
[status: completed, exit code: 0]
...
**assistant [peer=github.com-tyvt-fund]**: 敏感性测试已完成（纯分析，未改生产代码）。核心结论：**建议阈值用 90，不要用 85**——90 在多数终点更优且稳健，85 过早、95 在最新终点崩。

**方法**：monkeypatch 两个指数的卖出函数，按「全指 PE 分位 > T **或** 自身 PE 分位 > T → 全仓卖出」扫 T∈{75,80,85,90,95}，叠加基线/只买不卖/单腿/带浮盈门槛，各跑 4 个回测终点（2021/2023/2025/最新），用缓存面板。临时脚本已删。

**XIRR 对比（%）**

| 阈值 | CYB 21末 | CYB 23末 | CYB 25末 | CYB 最新 | KC 23末 | KC 25末 | KC 最新 |
|---|---|---|---|---|---|---|---|
| 基线(现规则) | 20.72 | 6.93 | 13.54 | 7.50 | −11.11 | 21.98 | 15.72 |
| 85 | 12.17 | 7.73 | 9.92 | 9.79 | −11.11 | 24.18 | 17.25 |
| **90** | **13.45** | **8.76** | **10.45** | **10.75** | −11.11 | **25.84** | **18.40** |
| 95 | 14.86 | 9.92 | 11.07 | 7.47 | −11.11 | 21.87 | 21.05 |

**为什么是 90**
- CYB：90 在 3/4 终点最优或次优，最新终点 10.75 > 基线 7.50；95 最新崩到 7.47（连基线都不如），属对早期顶部的过拟合。
- KC：90 在 2025 终点最高（25.84），最新 18.40 稳居第二；95 只在最新领先、2025 反而掉到 21.87。
- 触发天数从 85 的 787 降到 90 的 574，触发时平均浮盈从 0.69 升到 0.75——少卖、卖得更值钱，契合「不轻易交出筹码」。
- 当前读数（2026-12-04）：全指 48.55、CYB 自身 13.69、KC 自身 63.69，全部远低于 90，今天不会触发——是纯顶部保险，不扰动常规运作。
- 加「浮盈≥50%」门槛结果与不加完全相同（该门槛在高分位下恒真），不必加。

**四个必须说清的限制**
1. 回测里 `max_drawdown_pct` 走 `sell_fn` 而非 `valuation_sell_fn`，所有 Case 都恒为 −60.01/−46.24，**无法验证你「回撤收窄到 −15%」的目标**；要验证得另用 NAV 级回撤（CapitalTracker 口径）。
2. 每指数全程只有 1–3 次真实卖出，XIRR 差异由极少数交易驱动，统计上偏脆。
3. 买入端已有闸门（全指分位 >60/50 停买），PE>90 时通常已空仓，这条规则实际是「极端顶部清掉残余老仓」，不是常规止盈。
4. 95 在 CYB 最新终点的塌陷说明阈值对终点敏感，90 是取稳健而非取极值。

<!-- MEMORY_FIELDS
{
  "event_name": "sell_threshold_recommendation",
  "goal": "Recommend PE sell threshold",
  "summary": "On 2026-12-07, after running a PE-percentile sell-threshold sensitivity sweep of about 68 backtests, the assistant recommended using a threshold of 90 instead of 85 for the fund backtest sell rule. Threshold 90 was better or near-best at three of four CYB endpoints and highest for KC at the 2025 endpoint; trigger days fell from 787 at threshold 85 to 574 at 90, and adding a 50% gain filter was non-binding. On 2026-12-04 the market PE percentile was 48.55, CYB self PE percentile 13.69 and KC self PE percentile 63.69, all below 90, so no trigger would fire currently. Production code was not changed; the recommendation depends on separate NAV-level drawdown verification.",
  "ranges": "5-41,77",
  "source_extraction_id": "8ef57f90f62447fab1e85c722a4f7edd",
  "version": 1,
  "memory_type": "events"
}
-->