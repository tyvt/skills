# CYB 信号配置
基金仓库中 ChiNext Index 信号阈值的配置。

## 描述
- 预期增长为 0.3906；历史增长回退值为 0.1663。
- 自动历史增长已启用，使用 5 年窗口、最少 756 天和 0.1663 下限；它优先采用基于 close/PE 的 panel rolling 5-year earnings CAGR，如果希望采用更严格的低增长行为，下限可降至 0.10。
- ROE 平均值为 0.1229；历史 PEG 买入最大值为 2.2。
- 2016-2025 年 ChiNext Index 的 Sharpe ratio 仅为 0.41，且 drawdown 较大，因此买入规则被收紧。

## 买入阈值
- 市场 PE 分位数门槛使用 000906 CSI All Share Index，上限为 60.0；值 <=0 时会禁用该门槛。
- 分位数设置使用 2520 天窗口、1260 天 dividend percentile 窗口和 120 天最小值。
- 买入价格规则使用高于低点上限 0.06、30 天低点回看、252 天高点回看、0.45 mid-range position、mid-range 高于低点上限 0.06，以及导入的 near-year-low range。
- 趋势规则使用导入的 MA days 和 slope lookback、最小 MA slope -0.015，以及最大 downtrend range 0.08。

## 卖出阈值
- CYB_SELL_ENABLED 默认为 True；单个粗粒度 trailing take-profit plan A 在 cyb_signal.py:87 中使用硬编码的 0.15/0.50/90，并且整个 sell path 不得被禁用。
- 对于 399006，Extreme sell 默认禁用；恢复旧行为需要 CYB_SELL_EXTREME_ENABLED=1。
- Extreme sell 参数为 PE split percentile 85.0、PE clear percentile 95.0、minimum gain 0.50、trailing drawdown 0.15 和 cost lookback 252 天。
- CYB_SELL_STAGES 有两个阶段：0.50 gain 和 1.00 gain，每个阶段卖出初始持仓的三分之一。
- 000688 遵循 cn_broad branch，不受 CYB_SELL_EXTREME_ENABLED 影响；在 8 次 endpoint sensitivity backtests 中，不卖出在 6/8 个案例（75%）中表现更好。

## 全局价格位置默认值
- `config/price_position.py` 默认值：`BUY_RANGE_LOOKBACK_DAYS=252`、`BUY_MAX_YEAR_RANGE_PCT=0.58`、`BUY_NEAR_YEAR_LOW_RANGE_PCT=0.20`、`BUY_NEAR_YEAR_LOW_SPREAD_RELAX=10`、`BUY_NEAR_YEAR_LOW_PE_RELAX=12`、`BUY_NEAR_YEAR_LOW_ABOVE_LOW_RELAX=0.04`、`BUY_NEAR_YEAR_LOW_DRAWDOWN_WAIVE_PCT=0.12`、`BUY_TREND_MIN_MA_SLOPE_PCT=-0.02` 和 `BUY_TREND_DOWNTREND_MAX_RANGE_PCT=0.10`。
- `effective_max_above_low_pct` 默认值为 `near_threshold=0.15`、`near_low_relax=0.0`、`mid_range_threshold=0.35` 和 `mid_range_cap=0.02`；near-year-low 会加上 `near_low_relax`，mid/high range 以 `mid_range_cap` 为上限，否则使用 base cap。
- take-profit rebuy gate 使用 `SELL_REBUY_MAX_GAIN_PCT` 和 `SELL_REBUY_GATE_ENABLED`。
- 在 2026-12-09 的复审中，代码显示 `CYB_BUY_LOW_LOOKBACK_DAYS=30`，而 2026-12-05 的备忘录使用的是 90；12-05 和 12-06 的回测基线分别记录了 556 次和 786 次买入。

<!-- MEMORY_FIELDS
{
  "category": "trading_strategy",
  "name": "cyb_signal_config",
  "source_extraction_id": "ec7b5bf8a3f74607b2e5c24901dfd72b",
  "peer_id": "github.com-tyvt-fund",
  "version": 2,
  "memory_type": "entities"
}
-->