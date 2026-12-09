# Advice Panel Generation
The fund repository's advice panel generation chain embeds report basis in backtest HTML and can refresh only the daily advice section.

## Description
- The working repository is `D:\repository\fund`, used for fund index backtesting and reporting.
- `live_snapshot.py` overlays live quotes onto daily snapshots and recalculates price-related indicators.
- `price_position.py` provides price-position fields such as `pct_above_low` and `year_range_position`, used by backtesting and signal code.
- `report.py` fetches live quotes with `realtime_quote.fetch_live_quotes` and passes them to CN broad, CYB, and US report generators.

## Advice Data
- `backtest_html.py` builds by-code advice data from report sections, including signal class, reason, parsed conditions, price display, and Tencent symbol.
- `export_advice_sqlite.py` builds inline HTML payloads from in-memory sections and does not read SQLite.
- When sections come from backtest memory, `export_advice_sqlite.py` skips `generate_reports` to avoid a second full backtest.
- Generated HTML stores `window.__ADVICE_INLINE__` with generated time, schema version, basis, and config.

## Refresh
- `refresh_daily_advice` refreshes only the daily advice block in backtest HTML, preserves chart data, and writes atomically.
- `write_advice_sidecar` writes a JSON sidecar containing `generatedAt` and `byCode`.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "software_workflow",
  "name": "advice_panel_generation",
  "source_extraction_id": "50cb320381124048b7a409538fd44531",
  "version": 1,
  "memory_type": "entities"
}
-->