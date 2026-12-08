# CYB Sell Sensitivity Analysis
On 2026-12-07 the CYB sell sensitivity analysis tested whether the single-endpoint sell conclusion for 399006 (ChiNext) and 000688 (STAR 50) holds across multiple backtest endpoints.

## Setup and Artifacts
- Script `D:\repository\fund\scripts\ablation_cyb_sell_sensitivity.py` was created on 2026-12-07; pure analysis, no production-code changes.
- Output `output/ablation/cyb_dual_sell_sensitivity.md`; first produced by background job "Run sell sensitivity across 8 endpoints" (~3m43s), then re-run as "Re-run sensitivity with NaN handling".
- Backtest start = each index base date; endpoints 2019-12-31 through 2025-12-31 plus latest (data through 2026-12-04).
- Compares current sell (valuation-extreme sell + trailing take-profit) vs buy-only with all sells disabled; delta XIRR = buy-only - current sell, positive means buy-only better.

## Findings
- 399006: buy-only XIRR higher in 6 of 8 valid endpoints (75%), supporting that current sell drags performance.
- 000688: buy-only XIRR higher in only 1 of 5 valid endpoints (20%), so the earlier single-endpoint conclusion was endpoint bias and cannot justify closing sells.
- Invalid 000688 endpoints (insufficient data, XIRR NaN): 2019-12-31, 2020-12-31, 2021-12-31; `cache/cn/index_perf_000688.csv` starts 2020-07-23 with 1546 rows.
- Judgment rule recorded: if buy-only leads at only a few endpoints the conclusion is endpoint bias; only majority leadership justifies closing sells.
- Sensitivity conclusions were written into the main report `output/ablation/cyb_dual_index_ablation.md` on 2026-12-07.

## Data Availability for Dual-Layer Take-Profit SOP
- `cyb_price.csv`: date, close, high, low, open, volume; 4010 rows, 2010-06-01 to 2026-12-04; CYB PE 204 rows, 2010-06-30 to 2026-12-04.
- 000688 and 000906 columns: date, change_pct, close, high, low, open, rolling_pe, trading_value, trading_vol; 000906 has 4836 rows (PE non-null 3686) from 2007-01-15 to 2026-12-04, trading_value non-null 4836.
- Helpers found: `attach_pct_above_low(panel, lookback_days=60, close_col="close")` and `attach_ma_trend(panel, ma_days=200, slope_lookback=60, close_col="close")`.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "project",
  "name": "cyb_sell_sensitivity",
  "source_extraction_id": "9f7f904deb7640d399096043be6e0e11",
  "version": 1,
  "memory_type": "entities"
}
-->