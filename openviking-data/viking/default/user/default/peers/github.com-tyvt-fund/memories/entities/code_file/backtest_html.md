# backtest_html.py
backtest_html.py builds the fund backtest report, converting daily tables into chart series and computing client-side trade statistics.

## Python Series Contract
- `_table_to_series` returns `dates`, `closes`, `buys`, `sells`, `buy_amounts`, `ma200`, and `cond_by_date`; empty tables produce empty arrays and dict.
- `has_amount` is true when the table has a `buy_amount` column; `buy_amounts` receives the amount on buy rows only and 0.0 otherwise.
- `has_cond` is true when `cond_json` exists; valid JSON is loaded into `cond_by_date` by date.
- `ma200` is `rolling(200, min_periods=200).mean()` over closes, so the first 199 values are null.

## Client Statistics
- `filterSeries` filters by start/end dates and defaults missing `buy_amounts` to 0.
- `simulateTradeStats` keeps only rows with `close > 0` in parallel arrays `vIdx`, `vClose`, `vBuy`, `vAmt`, and `vSell`.
- `simulateTradeStats` counts buys, accumulates `units`, `cash`, `totalBought`, and `totalUnitsBought`, and tracks NAV/flow arrays.
- `RISK_FREE_RATE` is 0.024 and `TRADING_DAYS` is 252.
- Positive buy amounts are sorted into `posAmts`, and add-on detection uses baseline `BUY_AMOUNT_BASE` with `isAdd = vAmt[k] > baseline`.

## Rendering
- `render()` filters the selected series, computes stats, builds chart data and text, updates stats/sample elements, and renders chart advice tips.
- `BUY_AMOUNT_BASE` is injected from `BUY_AMOUNT_DEFAULT`, and advice amount is `Math.round(BUY_AMOUNT_BASE * data.mult)`.
- `changeMultiplierFromPct` returns 1 for null/NaN and clamps `1 - CHANGE_SENSITIVITY * pct` between `CHANGE_MIN_MULT` and `CHANGE_MAX_MULT`.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_file",
  "name": "backtest_html",
  "source_extraction_id": "43644dd0c2174e5d8fcd1be7b0c457dc",
  "version": 1,
  "memory_type": "entities"
}
-->