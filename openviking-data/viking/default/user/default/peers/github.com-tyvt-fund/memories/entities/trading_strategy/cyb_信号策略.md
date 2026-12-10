# cyb 信号策略
基金仓库中的创业板指（399006）信号策略，买入端结合 PEG、价格位置和 MA 趋势，卖出端采用移动止盈。

## 范围
- 阈值在 `config/cyb.py` 中通过 `_env_float`/`_env_int`/`_env_bool` 定义，因此环境变量可以覆盖它们。
- 买入使用 PEG（近 5 年增长）+ 价格位置 + MA 趋势；卖出逻辑位于 `cyb_signal.py`。

## 买入估值与增长
- `CYB_EXPECTED_GROWTH` 默认 0.3906；启用 auto CAGR 时（`CYB_HISTORICAL_GROWTH_AUTO=True`），`CYB_HISTORICAL_GROWTH` 回退值为 0.1663，周期为 `CYB_HISTORICAL_GROWTH_YEARS=5`，要求 `CYB_HISTORICAL_GROWTH_MIN_DAYS=756`，下限为 `CYB_HISTORICAL_GROWTH_FLOOR=0.1663`。
- auto CAGR 优先采用 panel 滚动 5 年 earnings CAGR（close/PE）；下限默认采用回退值，以避免将 PEG 收紧到低于原策略。
- `CYB_ROE_AVG` 默认 0.1229；`CYB_BUY_PEG_HIST_MAX` 默认 2.2，之所以收紧，是因为 2016-2025 年创业板指 Sharpe 较低（0.41）且回撤较大。
- 市场估值门槛 `CYB_BUY_MARKET_PE_PCT_MAX` 默认 60.0，使用全市场 000906 CSI All Share PE 分位数；<=0 时禁用该门槛。
- 分位数设置：`CYB_PERCENTILE_WINDOW=2520`、`CYB_DIV_PERCENTILE_WINDOW=1260`、`CYB_PERCENTILE_MIN_DAYS=120`。

## 买入价格与趋势
- 价格/位置：`CYB_BUY_MAX_ABOVE_LOW_PCT=0.06`、`CYB_BUY_LOW_LOOKBACK_DAYS=30`、`CYB_BUY_HIGH_LOOKBACK_DAYS=252`、`CYB_BUY_MID_RANGE_POSITION_PCT=0.45`、`CYB_BUY_MID_RANGE_MAX_ABOVE_LOW_PCT=0.06`。
- 趋势：`CYB_BUY_TREND_MA_DAYS` 和 `CYB_BUY_TREND_SLOPE_LOOKBACK_DAYS` 继承 `config/price_position.py` 中的值；`CYB_BUY_TREND_MIN_MA_SLOPE_PCT=-0.015`、`CYB_BUY_TREND_DOWNTREND_MAX_RANGE_PCT=0.08`、`CYB_BUY_NEAR_YEAR_LOW_RANGE_PCT` 继承 price_position 的值。

## 卖出规则
- 卖出采用单一粗粒度移动止盈（A 方案，硬编码 0.15/0.50/90，见 `cyb_signal.py`）；`CYB_SELL_ENABLED=True`。
- 双层极端止盈已禁用（`CYB_SELL_EXTREME_ENABLED=False`），因为在 8 个端点敏感性回测中 "no sell" 在 6/8 个案例中更好（75%）；估值极端卖出点会损害收益，因此保留移动止盈回退，且不得完全禁用 `CYB_SELL_ENABLED`。
- 启用时的极端参数：`CYB_SELL_EXTREME_PE_SPLIT_PCT=85.0`、`CYB_SELL_EXTREME_PE_CLEAR_PCT=95.0`、`CYB_SELL_EXTREME_GAIN_MIN_PCT=0.50`、`CYB_SELL_EXTREME_TRAIL_DRAWDOWN_PCT=0.15`、`CYB_SELL_COST_LOOKBACK_DAYS=252`。
- `CYB_SELL_STAGES` = [{"gain_pct": 0.50, "fraction_of_initial": 1/3}, {"gain_pct": 1.00, "fraction_of_initial": 1/3}]。
- 000688（STAR 50）走 `cn_broad` 分支，不受这些键影响；要恢复旧行为，请设置 `CYB_SELL_EXTREME_ENABLED=1`。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "trading_strategy",
  "name": "cyb_signal_strategy",
  "source_extraction_id": "505df8873e514ab4baea1bf8e9eed2bc",
  "version": 1,
  "memory_type": "entities"
}
-->