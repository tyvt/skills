# Signal Format Module
signal_format.py and related signal files format recommendation rows and action hints in the fund repository.

## Exposed Names
- `recommended` flags appear in `buy_amount_allocation.py`, `buy_amount_config.py`, `buy_amount_ranking.py`, and `us_index_signal.py`.
- On 2026-12-08 `signal_format.py` exposed `strength_tier_label`, `MARK_PASS`, `MARK_FAIL`, `format_date_label`, `panel_history_meta`, `merge_history_meta`, `format_data_meta_line`, `log_fetch_start`, `log_fetch_done`, `pct_text`, `make_criterion`, `resolve_action_hint`, `append_signal_block`, `join_index_sections`, `section_has_trade_signal`, and `filter_trade_signal_sections`.

## Formatting Rules
- `backtest_buy_signals.py` defines `EXCLUDED_RANKING_NOTE` as 'low return ranking, temporarily not recommended for buying or selling' (translated from Chinese).
- README recommends `output/vectorbt/reports/<run_id>/report.html` and `sync_market_duckdb.py` as the unified entry replacing `sync_data_cache`, `sync_stockdb`, and `import_cache`.
- `pct_text` keeps one extra decimal near integer boundaries so 99.01 is not shown as 99.0 and misread.
- `resolve_action_hint` defines module-specific action hints such as STAR 50 buy when spread and valuation are attractive and hold hints for dividend, ChiNext, NDX, and SPX.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_module",
  "name": "signal_format_module",
  "source_extraction_ids": [
    "2bad360c24cf4e58ab82b7dbffc46037",
    "90e429f55a9b48059dfbcf02caa6e214"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->