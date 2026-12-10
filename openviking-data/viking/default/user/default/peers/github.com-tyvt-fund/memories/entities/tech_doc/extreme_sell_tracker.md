# Extreme Sell Tracker（记录）
ExtremeSellTracker in sell_trailing.py implements staged take-profit for dual-innovation indexes using valuation, floating gain, and post-A drawdown.

## Implementation
- Constructor accepts enabled, pe_split_pct, pe_clear_pct, gain_min_pct, trail_drawdown_pct; disabled trackers return no sell.
- evaluate reads code, close, recent_signal_buy_avg or cost_basis, pe_percentile, and peak_since_last_buy or peak_price; it caches by (close, cost, pe, peak) so repeated identical rows do not advance state twice.
- Negative gain or nonpositive close/cost clears code state and returns no sell; NaN pe_percentile is treated as None.
- Extreme valuation clears the position with fraction 1.0 and reason "极端估值清仓" when pe_percentile >= pe_clear_pct and gain >= gain_min_pct.
- Stage 0 sells fraction 0.5 with reason "估值分层止盈50%" when pe_percentile >= pe_split_pct and gain >= gain_min_pct, then sets stage 1 and peak_after_a=close.

## State And Output
- In stage 1, peak_after_a is updated to max(peak_after_a, close); drawdown >= trail_drawdown_pct clears with fraction 1.0 and reason "A后高点回撤15%清仓".
- Return shape is {"is_sell": bool, "fraction": float, "reason": str|None}; _extreme_field supports dict and pandas Series rows.
- __call__ uses _extreme_field(row, "code") or "" for code; reset() clears all states or one code.

## ChiNext Integration
- cyb_signal.py constructs _CYB_EXTREME_TRACKER with CYB_SELL_EXTREME_GAIN_MIN_PCT and CYB_SELL_EXTREME_TRAIL_DRAWDOWN_PCT.
- cyb_valuation_sell_decision returns no sell when CYB_SELL_ENABLED is false, then uses the tracker result first and returns its reason when sell triggers.
- If CYB_SELL_EXTREME_ENABLED is false, cyb fallback trailing_sell_hit uses min_unrealized_gain_pct=0.50, trailing_drawdown_pct=0.15, min_hold_days=90, and days_since_buy from days_since_buy or days_since_last_buy; a hit returns reason "移动止盈触发".
- cyb_valuation_sell_fn returns no sell when CYB_SELL_ENABLED is false and otherwise returns the tracker dict for simulate_trades_trailing(valuation_sell_fn=...).

## CN Broad Integration
- cn_broad_valuation_sell_fn returns no sell unless cfg.sell_extreme_enabled, then calls the per-index tracker with snapshot code set to index_code.
- evaluate_cn_broad_sell first checks cn_broad_sell_enabled, uses criterion "分层止盈卖出" when sell_extreme_enabled, and defaults the sell reason to "自身PE分位+浮盈分层止盈"; fallback uses 50% gain and peak_since_last_buy.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "tech_doc",
  "name": "extreme_sell_tracker",
  "source_extraction_id": "3169296636774314af49395abbf76b63",
  "version": 1,
  "memory_type": "entities"
}
-->