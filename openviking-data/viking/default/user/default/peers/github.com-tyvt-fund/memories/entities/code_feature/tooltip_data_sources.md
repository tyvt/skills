# Tooltip Daily Metric Data Sources
This card records the verified data sources and wiring constraints for true daily metrics in chart tooltips.

## Panel Sources
- Historical metric data sources were confirmed available: `backtest_buy_signals.py` `BacktestPanels` (L133-205) includes `dividend_panel`, `cn_broad_panel` (L156), `us_index_panel` (L169), and `cyb_panel` (L177-205, with `attach_historical_growth_series` L202, `attach_pct_above_low`, `attach_pct_below_high`, `attach_year_range_position`, and `attach_ma_trend`).
- Daily fields listed at `backtest_buy_signals.py` L484-505 include `pe_percentile`, `pb_percentile`, `dividend_percentile`, `spread_percentile`, `forward_pe_percentile`, `trailing_pe_percentile`, `us10y_percentile`, and `ma_slope_pct`; `buy_fn` uses these panel metrics, so "all conditions were met on the buy day" can be rebuilt from the same indicators.
- `BacktestPanels` preloaded government-bond history and cached dividend, CN broad, US, and CYB panels; `cyb_panel()` attaches price history, percentiles, pct-above-low, pct-below-high, year-range position, MA trend, and historical growth series.

## Data Gaps and Wiring
- `build_daily_table_range` (`backtest_buy_signals.py:829`) currently produces only `date/close/buy/buy_amount` and lacks daily metric columns, so the implementation needs either extended table columns or a code+date panel lookup to generate condition detail and pass state.
- The call chain is `backtest_trade_signals.py:1381 collect_trade_chart_tables` to `build_daily_table_range` to `save_backtest_html` to `render_backtest_html` to `build_advice_by_date`.
- `export_advice_sqlite.py` `_recompute_meta` (L103) and `build_inline_payload` (L185) produce `basis`, not `byCode`; frontend `loadDb` reads `inline.basis`, the actual `__ADVICE_INLINE__` structure is `basis`, and the old `byCode` wording was wrong.
- Multiplier equivalence is `buy_amount_change.py::change_multiplier` (L36) and JS `changeMultiplierFromPct`.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_feature",
  "name": "tooltip_data_sources",
  "source_extraction_ids": [
    "2bad360c24cf4e58ab82b7dbffc46037",
    "90e429f55a9b48059dfbcf02caa6e214"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->