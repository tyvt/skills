# Summary
On 2026-12-07, the terminal-bias recheck used 8 valid 399006 endpoints and 5 valid 000688 endpoints; no-sell won 6/8 (75%) for 399006 but only 1/5 (20%) for 000688, with 399006 favoring selling only at 2023/2024 endpoints, 000688 favoring selling at the 2025 endpoint by +0.11pp, 2022/2023 unchanged because no sell triggered, and 000688's 2019/2020/2021 NaN endpoints excluded after the first report's `nan%` bug was fixed.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: Presented D:\repository\fund\output\ablation\cyb_dual_sell_sensitivity.md
Presented D:\repository\fund\output\ablation\cyb_dual_index_ablation.md
**assistant [peer=github.com-tyvt-fund]**: 三项全部完成。结论**部分推翻了原建议**。

## 一、终点偏差复核：结论分裂，不能一刀切

换 8 个回测终点重跑「卖出 vs 不卖」：

| 指数 | 有效终点 | 「不卖」更优 | 结论 |
|---|---|---|---|
| 399006 创业板指 | 8 | **6 次（75%）** | 卖出确实多数情况拖后腿 |
| 000688 科创50 | 5 | **1 次（20%）** | 卖出多数情况是正贡献 |

- **399006**：只有 2023/2024 两个终点卖出更优；2020、2021 牛市终点「不卖」领先 **+6.67pp / +7.31pp**。
- **000688**：2025 终点卖出反而 **+0.11pp** 更优；2022/2023 熊市两者完全相同（该区间根本没触发卖出）。
- 000688 于 2020-07-23 才上市，2019/2020/2021 三个终点 XIRR 为 NaN，已排除（首版报告有 `nan%` 缺陷，已修复）。

**所以「关掉双创卖出」只对创业板成立，对科创50 不成立。** 原建议的 `CYB_SELL_ENABLED=False` 一刀切会伤到 000688。

## 二、移动止盈「死代码」结论需要修正

我验证了 trailing 设为 `{}` / 0.15 / 0.25，`sell_count` 与 XIRR 完全不变。但这**不是因为它从不触发，而是因为单笔卖出一次清空全部持仓**（`backtest_trade_signals.py:459` `units = 0.0`）。估值卖点先命中后就没有仓位再触发 trailing。它是**兜底机制**，删掉后若估值卖点失效将完全没有卖出。

## 三、双层止盈 SOP 可行性

数据可得性核查结果：

| 指标 | 状态 | 说明 |
|---|---|---|
| 中证全指 000906 PE 分位 | ✅ 可用 | 3686 天有效，2007 至今 |
| 全市场成交额 60日均额 | ✅ 可用 | `trading_value` 4836 天全非空 |
| 双创自身 PE/PB 分位 | ⚠️ 部分 | 创业板 PE 仅 **204 条月度**数据，日频缺失 |
| BIAS 乖离率（60/120日均线） | ✅ 可用 | 价格序列完整，`price_position.py` 已有 MA 逻辑 |

**结论：SOP 可做，但创业板 PE 分位是月频（204 条），做不到日频精确触发。** 建议先用月频近似做回测验证，确认有效后再考虑接入日频源。

## 四、建议的落地顺序（未执行，等你确认）

1. **399006 关闭估值卖点**（保留 trailing 兜底）—— 有 75% 终点数据支撑。
2. **000688 保持现状** —— 数据不支持关闭。
3. **剔除展示型指标**（`ma_slope_pct`/`below_ma`）—— 仅从展示层，不动快照字段。
4. **不要删 `CYB_BUY_MID_RANGE_*`** —— 它通过 `effective_max_above_low_pct()` 动态修改价格位置闸门，是那个被验证最有效闸门的一部分。
5. **双层止盈 SOP** 先做月频回测验证，再决定是否上线。

**待定**：以上 1-3 属于生产代码改动，需要你确认后我再出计划送审。当前工作区仅新增 2 个分析脚本（`output/` 在 gitignore 内），未改动任何生产文件。要我现在出改动计划吗？

<!-- MEMORY_FIELDS
{
  "event_name": "sell_endpoint_recheck",
  "goal": "Verify endpoint bias",
  "summary": "On 2026-12-07, the terminal-bias recheck used 8 valid 399006 endpoints and 5 valid 000688 endpoints; no-sell won 6/8 (75%) for 399006 but only 1/5 (20%) for 000688, with 399006 favoring selling only at 2023/2024 endpoints, 000688 favoring selling at the 2025 endpoint by +0.11pp, 2022/2023 unchanged because no sell triggered, and 000688's 2019/2020/2021 NaN endpoints excluded after the first report's `nan%` bug was fixed.",
  "ranges": "4-17",
  "source_extraction_id": "8f5cac3b9b344d9db417ecad95d7c934",
  "version": 1,
  "memory_type": "events"
}
-->