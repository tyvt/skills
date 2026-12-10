# Tooltip 每日指标数据源
这张卡片记录了图表 Tooltip 中真实每日指标的已验证数据源和接入约束。

## Panel 数据源
- 已确认历史指标数据源可用：`backtest_buy_signals.py` 的 `BacktestPanels` (L133-205) 包含 `dividend_panel`、`cn_broad_panel` (L156)、`us_index_panel` (L169) 和 `cyb_panel` (L177-205，包含 `attach_historical_growth_series` L202、`attach_pct_above_low`、`attach_pct_below_high`、`attach_year_range_position` 和 `attach_ma_trend`)。
- `backtest_buy_signals.py` L484-505 列出的每日字段包括 `pe_percentile`、`pb_percentile`、`dividend_percentile`、`spread_percentile`、`forward_pe_percentile`、`trailing_pe_percentile`、`us10y_percentile` 和 `ma_slope_pct`；`buy_fn` 使用这些 panel 指标，因此可以从相同指标重建“买入当天满足所有条件”。
- `BacktestPanels` 预加载了 government-bond history，并缓存了 dividend、CN broad、US 和 CYB panel 数据；`cyb_panel()` 会附加 price history、percentiles、pct-above-low、pct-below-high、year-range position、MA trend 和 historical growth series。

## 数据缺口与接入
- `build_daily_table_range` (`backtest_buy_signals.py:829`) 目前只生成 `date/close/buy/buy_amount`，缺少每日指标列，因此实现时需要扩展 table 列，或者使用 code+date panel lookup 来生成 condition detail 并传递 state。
- 调用链是 `backtest_trade_signals.py:1381 collect_trade_chart_tables` → `build_daily_table_range` → `save_backtest_html` → `render_backtest_html` → `build_advice_by_date`。
- `export_advice_sqlite.py` 的 `_recompute_meta` (L103) 和 `build_inline_payload` (L185) 生成的是 `basis`，不是 `byCode`；前端 `loadDb` 读取 `inline.basis`，实际的 `__ADVICE_INLINE__` 结构是 `basis`，旧的 `byCode` 表述是错误的。
- 乘数等价逻辑是 `buy_amount_change.py::change_multiplier` (L36) 和 JS `changeMultiplierFromPct`。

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