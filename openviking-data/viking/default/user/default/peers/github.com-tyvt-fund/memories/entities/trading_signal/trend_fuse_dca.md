# Trend Fuse DCA (US Indices)（记录）
Trend fuse DCA is the US-index dollar-cost-averaging signal implemented in `us_index_signal.py` and tested in `tests/test_us_trend_fuse_dca.py`, driven by drawdown from a recent 252-day high.

## Configuration
- `config.US_TREND_STOP_NEAR_HIGH_PCT == 05` (5% near-high drawdown threshold).
- `config.US_DAILY_DCA_AMOUNT == 50` (50 yuan default DCA amount).
- Recovery price is the reference high multiplied by 0.95 (for example, 21000.0 * 0.95).
- Simulated DCA amount is 50 for NDX and SPX, and 777 for index 000922.

## Signal Behavior
- For NDX, a 3% snapshot gives `is_buy is False`, while 5% and 6% snapshots give `is_buy is True`.
- Stopped-state detail includes "当前停投", "3.0%", "恢复定投", and "距恢复需跌"; buying-state detail includes "当前定投".
- `signal_short` is "买入" when buying and "观望" when stopped; "冷却期" is absent from buy text.
- Buy text includes "定投 50 元" and "买入金额: **50 元**"; stopped text omits "买入金额".

## Display Cards
- Each criterion renders three card conditions: "趋势熔断" (tip "距近252日高点"), "近252日高点", and "买入上限".
- The "买入上限" detail includes "收盘≤此价方可定投"; no condition is named "收盘" or "定投状态".
- The judgment structure and original detail text were kept unchanged while display rows were expanded.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "trading_signal",
  "name": "trend_fuse_dca",
  "source_extraction_id": "67b088e4337a47cf996b3feb44e96a55",
  "version": 1,
  "memory_type": "entities"
}
-->