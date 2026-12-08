# Monthly Moving-Average Timing
The backtest rule switches between full index exposure and cash based on month-end moving-average ordering.

## Rule
- At each month end, the strategy checks whether the 10-month simple moving average is above the 10-year simple moving average.
- If the 10-month SMA is above the 10-year SMA, the strategy holds a full position in the index.
- If the 10-month SMA is below the 10-year SMA, the strategy holds cash and accrues interest at the government bond yield.
- Signals are generated at month end and executed on the next trading day.

## Backtest Setup
- Each tested index starts with 10,000 yuan and is evaluated independently.
- The 2026-12-07 run tested H30269, 000922, 930955, 000688, 000906, and 399006.
- The same run covered bond-yield history from 2002-01-31 to 2026-12-31 and reported a latest 10-year yield of 1.56%.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "investment_strategy",
  "name": "monthly_ma_timing",
  "source_extraction_id": "47e06898525749eab2311e0ad2bfa28e",
  "version": 1,
  "memory_type": "entities"
}
-->