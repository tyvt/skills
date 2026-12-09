# HTML Stats Row
The HTML stats row is the client-side metric summary in generated backtest pages that summarizes simulated trades from embedded data.

## Confirmed Definitions
- On 2026-12-09 the user confirmed absolute return NAV as terminal market value ÷ cumulative invested, corresponding to the user's "NAV 1.82" basis.
- On 2026-12-09 the user confirmed capital utilization as average holding market value ÷ cumulative invested; this resolved the earlier ambiguity that an unlimited-budget model had no denominator.
- On 2026-12-09 the user confirmed holding-period maximum loss as maximum(cost − market value) during the holding period, in yuan.

## Computation
- The stats row is built client-side by JS in `simulateTradeStats()` and `buildStatsText()` (`backtest_html.py:1025`); no Python twin produces those exact numbers.
- Matching the backtest therefore requires verifying that embedded trade data equals backtest output and that the JS stats logic matches Python metric definitions.
- `vAmt` is the actual buy amount, including about 50 yuan base × change coefficient × dual-innovation multiplier (2×/3×), so amount metrics can reuse `vAmt`.
- `simulateTradeStats(filtered)` computes `sampleDays` from filtered close days, `buyCount` from buys, and tracks `totalBought`, `costBasis`, `maxFloatLoss`, `cash`, `units`, `navs`, `holdings`, `flows`, and `flowDates`.
- Each qualifying buy adds `amt / c` units, `totalBought`, `costBasis`, and cash flow `amt`; each sell with positive units converts all units to cash and resets `costBasis` to 0; with terminal value `cash + units * lastClose`, `returnPct=(terminal-totalBought)/totalBought*100`, `navMultiple=terminal/totalBought`, `capitalUtilPct=average holdings/totalBought*100`, and `maxFloatLoss` is assigned from tracked float losses.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "metric_concept",
  "name": "html_stats_row",
  "source_extraction_id": "b718d6547ba340e4a87f1e0a5d425824",
  "version": 1,
  "memory_type": "entities"
}
-->