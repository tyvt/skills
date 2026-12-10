# US C3 Trend Fuse DCA（记录）
The US C3 trend-fuse DCA strategy is a fixed-amount buy filter for NDX and SPX in the fund investment push project.

## Decision Rules
- config.US_TREND_STOP_NEAR_HIGH_PCT is 0.05: buying requires being at least 5% below the 252-day high.
- evaluate_signal produces one criterion; trend_fuse_recover_price equals lookback_high_price × 0.95.
- At 3% below the high the result stops (is_buy False); at 5% or 6% below it buys.
- Missing, NaN, or non-numeric pct_below_high defaults to stop, with details containing 数据不足 and 暂缓定投.
- Cooldown flags and low signal strength do not flip the buy decision or amount; US C3 bypasses enrich_signal_eval and enrich_signal_buy_amount.

## Amount And Display
- Backtest uses a fixed 50 yuan for NDX and SPX in both _index_simulate_amount and _chart_simulate_amount, ignoring change_scale and tier_scheme.
- Non-US codes keep the original amount branch (000922 with by_code 777 still returns 777).
- format_section shows 定投 50 元 and 买入金额: **50 元**; signal_short is 买入 when buying and 观望 when stopping; stale Forward PE, 10Y 利率, and 年区间 gates are absent.
- The single criterion exposes 5 display_rows rendered as 5 advice-card conditions: C3 趋势熔断（距近252日高点）, 收盘, 近252日高点, 买入上限, 定投状态.
- The 买入上限 detail says 收盘≤此价方可定投; stop text includes 当前停投, 恢复定投, and 距恢复需跌.

## Tests And Status
- tests/test_us_trend_fuse_dca.py (134 lines) covers thresholds, missing-data stop, single-criterion details, display rows, fixed amount, and non-US isolation.
- Generated advice JSON at 2026-12-06 17:26:40 shows NDX and SPX as 买入 with 5 conditions each.
- As of the 2026-12-07 session the git log has 683be53 (style: C3 趋势熔断建议卡片分行展示) above 23eed85, and 15fd283 corrected the 买入上限 wording direction.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "project",
  "name": "c3_trend_fuse",
  "source_extraction_id": "b4fd838a25874273b741cff4bf817671",
  "version": 1,
  "memory_type": "entities"
}
-->