- During the opening phase, buy recommendations should account for real-time opening prices.
- For dividend three-index signals, real-time prices should trigger an intraday price-gate warning only, not a final buy signal.
- Final confirmation should use the close, and intraday simulation should stay separate from `is_buy_signal` and close-price backtest calculations.

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-fund",
  "topic": "opening_buy_recommendation",
  "source_extraction_id": "1a24952965b349dd8636e9bdc91525a1",
  "peer_id": "github.com-tyvt-fund",
  "version": 2,
  "memory_type": "preferences"
}
-->