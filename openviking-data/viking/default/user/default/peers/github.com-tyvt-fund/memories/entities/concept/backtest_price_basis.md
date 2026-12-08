# Fund Backtest Price Basis
The fund backtest codebase at D:\repository\fund distinguishes price-index `close` from total-return `total_return_close` across its backtest and chart paths.
## Price Columns
- `close` is the price-index close; `total_return_close` is the total-return-adjusted close.
- `dividend_data.py` attaches `total_return_close` to panels via `attach_total_return_close`.
## Backtest Paths
- `backtest_buy_signals.py` `_simulate_dca_returns` defaults to `price_col="close"`, `valuation_price_col=None`, and values positions with `close`.
- The DCA call in `backtest_buy_signals.py` does not pass `valuation_price_col`, so it uses the price-index `close`.
- `backtest_trade_signals.py` and `buy_amount_ranking.py` use `valuation_price_col="total_return_close"`; `backtest_break_even.py` selects `total_return_close` when present.
## Chart Display
- `collect_daily_tables` builds daily tables with a `close` column from `price_col="close"`.
- `backtest_html.py` `_table_to_series` plots the table's `close` column, so charts show price-index `close` rather than total return.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "concept",
  "name": "backtest_price_basis",
  "source_extraction_id": "e5f974c2ff5a41eca1ce8dd3e750200e",
  "version": 1,
  "memory_type": "entities"
}
-->