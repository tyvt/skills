# dividend sensitivity report
The unified report `output/ablation/sensitivity_report.md` summarizes parameter sensitivity for dividend low-volatility indices H30269, 000922, and 930955.

## Methodology
- Indices H30269 (Dividend Low Volatility), 000922 (CSI Dividend), 930955 (Dividend Low Volatility 100), all full-window.
- Window 2015-01-01 to present; subsequent-return difference = 20-trading-day return difference after triggered vs non-triggered buy signals.
- B-gate baseline: spread percentile floor=20, PE percentile ceiling=90, price-position floor=10% (production built-in).
- One dimension changed at a time; env injected in isolated subprocess before config import (no production config writes); spread/PE sweeps run on top of the built-in 10% price gate.

## Spread and PE Findings
- Spread floor: H30269 sensitive, the other two nearly insensitive; tightening spread 20 to 50 cut H30269 buys by 28% while max drawdown worsened from -15.9% to -24.1% (breaking the 20% red line); spread=20 is reasonable and must not be raised to 40 or more.
- PE ceiling: low sensitivity, largely non-binding under the 10% price gate; keep as a valuation-top backstop because current PE 98.8% relies on it, not as a main knob.

## Price Floor and Ladder Findings
- Price floor is the strongest real knob: floor 0 to 10% cut buys by 44%/44%/62%; for 000922 floor<=8% gives -35.6% to -37.7% max drawdown and only 10% lowers it to -14.2%, so never loosen below 10%.
- H30269 XIRR stays about 10.05-10.06% for floor 0-10% while trigger spread rises -0.31% to +0.77%; floor 15% halves buys and drops XIRR, so it is too tight.
- 930955 XIRR rises monotonically 9.12 to 9.55 as floor tightens with MDD about -12.8%; baseline 10% balances return and buy count.
- Drawdown averaging ladder is almost completely insensitive (XIRR change at most 0.2pp; buys, MDD, and trigger spread identical); current differentiated ladder (H30269/000922 >20% to 3x and >10% to 2x, 930955 >8% to 2x) needs no change.

## Bottom Line
- Real pivots are the price-position gate and, only for H30269, the spread floor; PE and the ladder are largely redundant or marginal.
- Current config is in a stable zone; lock 000922 price floor at 10% or higher and do not raise the H30269 spread floor.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "project_report",
  "name": "dividend_sensitivity_report",
  "source_extraction_id": "505df8873e514ab4baea1bf8e9eed2bc",
  "version": 1,
  "memory_type": "entities"
}
-->