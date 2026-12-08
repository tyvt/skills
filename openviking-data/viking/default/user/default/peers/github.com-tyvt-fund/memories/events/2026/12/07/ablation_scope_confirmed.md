# Summary
On 2026-12-07, the user selected all three ablation scopes: buy-side gates by disabling PEG, price position, and market PE percentile one at a time; sell-side parameters including trailing take-profit drawdown 12%, minimum unrealized gain 50%, holding at least 120 days, valuation sell PE/PB >=78%, and PEG >=3.0; and price-position subparameters including the 42% maximum distance above low, one-year range, mid-range relaxation, and MA trend.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: {"answers":[{"id":"which_indices","selected":["399006 创业板指 + 000688 科创50（口径上「双创」同源判定）"]},{"id":"ablation_scope","selected":["买入侧三闸门（PEG / 价格位置 / 大盘PE分位）逐项关闭对比","卖出侧参数（移动止盈回撤 12%、最低浮盈 50%、持有≥120天、估值卖点 PE/PB≥78%、PEG≥3.0）","价格位置子参数（距低点上限 42%、近1年区间、区间中段放宽、MA趋势）"]}]}
**assistant [peer=github.com-tyvt-fund]**: 已确认：**399006 + 000688**，三项消融范围都做。接下来我会定位 000688 的买入判定路径，以及可注入的环境变量。

<!-- MEMORY_FIELDS
{
  "event_name": "ablation_scope_confirmed",
  "goal": "Confirm ablation scope",
  "summary": "On 2026-12-07, the user selected all three ablation scopes: buy-side gates by disabling PEG, price position, and market PE percentile one at a time; sell-side parameters including trailing take-profit drawdown 12%, minimum unrealized gain 50%, holding at least 120 days, valuation sell PE/PB >=78%, and PEG >=3.0; and price-position subparameters including the 42% maximum distance above low, one-year range, mid-range relaxation, and MA trend.",
  "ranges": "155-156",
  "source_extraction_id": "24bb7a2aae2d443fa0fb78d3ba9e6823",
  "version": 1,
  "memory_type": "events"
}
-->