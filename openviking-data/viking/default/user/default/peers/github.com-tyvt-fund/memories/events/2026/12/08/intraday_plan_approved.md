# Summary
On 2026-12-08, the user agreed to follow the assistant's recommended approach for dividend three-index buy alerts: run only the price-gate simulation intraday from real-time index levels while using the latest published T-1 values for the spread and PE gates, issue an intraday warning rather than a final buy, and require close confirmation. The user also accepted keeping `is_buy_signal` semantics and the close-price backtest definition unchanged, with the intraday check handled as a separate report-layer bypass.
# 2026-12-08 (Tuesday) ChatLog:
**assistant [peer=github.com-tyvt-fund]**: # 结论：基本是的。对红利三指数来说，仅靠盘中价格基本做不出当日买入提示

现在的买入判定是**三重确认**（[dividend_data.py:224-320](dividend_data.py#L224-L320)）：

| 条件 | 依赖的数据 | 盘中能否得到真实值 |
|---|---|---|
| ① 股息-国债利差分位 ≥ 20% | 股息率 + 10Y 国债收益率 | ❌ 见下 |
| ② PE 分位 ≤ 90% | PE（官方指标优先） | ❌ |
| ③ 距 252 日高点回撤 ≥ 10% | 指数收盘价 | ✅ **仅有这一项** |

## 三项中只有第三项是纯价格

- ③ 计算 `pct_below_high = 1 - close/近252日最高收盘`（[price_position.py:90-96](price_position.py#L90-L96)），用的是**日线收盘价**序列。盘中只能推演：拿实时点位代入，先算出“如果今天收在这个位置”的回撤值（[price_position.py:256-266](price_position.py#L256-L266) 已有 `pct_below_high_for_simulated_close` 这类推演函数）。但数值会随盘中点位上下变动，因此只有接近收盘时才稳定。

- ① 股息率是**指数公司按成分股分红 TTM 计算的日频指标**，`read_indicator_history` 读的就是已经发布的历史行（[dividend_data.py:52-58](dividend_data.py#L52-L58)），当日或盘中根本没有值。代码里虽然有 `div_pe_ratio / pe` 的估算兜底，但 PE 同样来自发布数据，所以盘中估算值也是基于昨日 PE 的近似值。

- ② PE 分位同样取自官方或滚动 PE 的日频序列，加上滚动分位窗口（`rolling_percentile_series`），所以盘中无法计算。

## 因此，实际可做的做法有：

1. **“盘中预警 + 收盘确认”的两段式**：盘中只运行第③项，用实时点位推演回撤，一旦触发就推送“盘中已满足价格闸门”的预警；①和②用最新已发布日频值（T-1）预先核验。前两项在开盘前就已知，因此盘中能否买入，实际取决于“①和②早已通过、只有③待定”这种情形。在这种情形下，盘中价格确实能**提前几小时**给出提示，但**不能替代收盘确认**，因为回撤值在盘中可能被拉回。

2. **不要用盘中价直接固定买入信号**：闸门判定用的是收盘序列，如果用盘中价算出 `is_buy`，会和回测口径不一致，回测的 8.15%~12% 折价收益都是按收盘价计算的。

3. **真正缺失的是盘中数据源处理，并非逻辑问题**：目前判定链路只读取日频历史（`get_index_perf_history` 和 `read_indicator_history`），没有接实时行情输入口。要做盘中提示，需要新增一个“实时点位 → 推演 `pct_below_high`”的只读旁路，并且**不修改** `is_buy_signal` 的语义。

如果你愿意，我可以按“盘中预警（仅③+①和②取T-1）+ 收盘确认”的方案出个计划，把盘中旁路单独做在报告层，不改回测口径。
**user [peer=github.com-tyvt-fund]**: 按你的建议来

<!-- MEMORY_FIELDS
{
  "event_name": "intraday_plan_approved",
  "goal": "Approve intraday warning approach",
  "summary": "On 2026-12-08, the user agreed to follow the assistant's recommended approach for dividend three-index buy alerts: run only the price-gate simulation intraday from real-time index levels while using the latest published T-1 values for the spread and PE gates, issue an intraday warning rather than a final buy, and require close confirmation. The user also accepted keeping `is_buy_signal` semantics and the close-price backtest definition unchanged, with the intraday check handled as a separate report-layer bypass.",
  "ranges": "152-163",
  "source_extraction_id": "1a24952965b349dd8636e9bdc91525a1",
  "version": 1,
  "memory_type": "events"
}
-->