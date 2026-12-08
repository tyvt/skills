# CN Broad Signal
The cn_broad_signal.py module in the fund repository evaluates buy and sell signals for CN broad-market indices in the investment push project.

## Trailing Take-Profit Sell
- The CN broad sell path calls trailing_sell_hit with close, cost_basis from recent_signal_buy_avg, peak_price from peak_since_last_buy, and days_since_buy from days_since_last_buy.
- The trailing sell thresholds are hardcoded in the script: min_unrealized_gain_pct=0.50, trailing_drawdown_pct=0.15, and min_hold_days=90.
- The sell reason says a trailing take-profit triggers after a floating gain of at least 50% followed by a drawdown of at least 15% from the peak.
- The criterion is labeled "trailing take-profit sell"; the function returns is_sell, sell_criteria, and sell_summary.

## Buy Evaluation
- evaluate_cn_broad_buy(snapshot, *, buy_only=False) combines stock-bond spread and price position; its docstring says PE/PB thresholds have been removed.
- The buy logic reads spread_percentile and year_range_position, and lowers the minimum spread percentile when the index is near the year low.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "tech_doc",
  "name": "cn_broad_signal",
  "source_extraction_id": "a7685c016a28446fbee3ca3eba0109e2",
  "version": 1,
  "memory_type": "entities"
}
-->