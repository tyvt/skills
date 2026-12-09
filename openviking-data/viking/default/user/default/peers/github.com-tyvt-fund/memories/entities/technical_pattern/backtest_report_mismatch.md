# Backtest Report Mismatch
On 2026-12-09, validation found that the backtest HTML embedded chart data and the Python report match trade counts but differ in US total investment and dividend max drawdown because they use different amount and price calibers.

## Validation Results
- Buy/sell counts matched for all seven indices between HTML `ALL_DATA` and report trade statistics; examples include 000688 with 320 buys/1 sell and 399006 with 764 buys/2 sells.
- NDX total investment differed: HTML 50,300 (=50×1006), report 54,935, difference -4,635.
- SPX total investment differed: HTML 41,200 (=50×824), report 42,121, difference -921.
- The other five indices had identical total investment.
- Dividend MDD differed: H30269 HTML -30.1% vs report -27.8%; 000922 HTML -29.7% vs report -27.1%; 930955 HTML -24.2% vs report -21.2%.
- MDD matched for 000688 -48.5%, 399006 -35.8%, NDX -35.6%, and SPX -33.9%.
- XIRR, average cost/discount, absolute-return NAV, capital utilization, and max float loss are computed in JS from embedded data and have no report counterpart for row-by-row validation.

## Root Causes
- US total investment mismatch: `backtest_buy_signals.py:710` `_chart_simulate_amount` hardcodes `US_DAILY_DCA_AMOUNT` (50), bypassing change scaling; the main report uses `backtest_trade_signals.py:725` `_resolve_trade_amount` -> `resolve_simulate_amount`, which applies change coefficients.
- Dividend MDD mismatch: the report risk table passes `valuation_price_col="total_return_close"` at `backtest_trade_signals.py:561`, while the HTML chart uses `close`; this follows the 2026-12-07 requirement to use the price index for realtime quote alignment, so it is a caliber difference rather than a calculation error.
- NDX/SPX derived JS values, including NAV and float loss, are based on fixed 50 amounts rather than actual backtest debits.

## Scaling Code Locations
- US change-scaling code was located in `buy_amount_config.py`: `_change_scale_enabled`, `resolve_simulate_amount`, `make_change_amount_fn`, `resolve_change_scaled_amount`, `row_daily_change_pct`, and NDX/SPX handling around lines 18-19 and 120-128.
- `buy_amount_config.py` imports `format_change_amount_line`, `make_change_amount_fn`, `resolve_change_scaled_amount`, and `row_daily_change_pct` from `buy_amount_change`.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "technical_pattern",
  "name": "backtest_report_mismatch",
  "source_extraction_id": "f1029b169e7f405f92951bd8c37d0825",
  "version": 1,
  "memory_type": "entities"
}
-->