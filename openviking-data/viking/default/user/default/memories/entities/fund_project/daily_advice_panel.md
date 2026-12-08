# Fund Daily Advice Panel
The fund daily advice panel exports recommendation basis data to SQLite and recomputes cards in the browser with live Tencent quotes.

## Architecture
- D:/repository/fund/export_advice_sqlite.py writes D:/repository/fund/output/backtest/advice_history.sqlite with meta, basis, and config tables and schema version 1.
- The exporter forces FUND_OFFLINE=1, uses report.generate_reports and build_advice_by_code, and stores per-code basis including tencentSymbol, baseClose, signal, reason, and conditions.
- web/advice_engine.js loads advice_history.sqlite with sql.js, reads config and basis, fetches https://qt.gtimg.cn/q= quotes, and falls back to baseClose when quotes are unavailable.
- Generated HTML embeds the daily advice block with inline ADVICE_SQLITE_FILE plus the advice-live-line and advice-card-host elements.

## Source Reference Decision
- On 2026-12-07, the chosen design references web/advice_engine.js directly as ../../web/advice_engine.js from generated reports instead of using a copied engine file.
- The engine script is placed after {advice_block} so the inline ADVICE_SQLITE_FILE assignment runs before the engine loads.
- The no-data branch intentionally keeps no engine reference because it has no inline advice object.
- The chosen design removes the exporter step that copied advice_engine.js into output/backtest; vendor/sql-wasm.js and vendor/sql-wasm.wasm remain the expected relative WASM assets.

## Integration
- backtest.py refreshes the daily advice panel only when a backtest returns rc==0; refresh failures print a warning without failing the backtest.
- refresh_daily_advice writes a sidecar with build_advice_by_code and replaces only the marked daily advice block.
- In file:// pages the engine tells users to run serve_advice.bat and open http://localhost:8000/trade_inception_present.html.


<!-- MEMORY_FIELDS
{
  "category": "fund_project",
  "name": "daily_advice_panel",
  "source_extraction_id": "80f40fed30cd4a0ca4f12bcac6307ae2",
  "version": 1,
  "memory_type": "entities"
}
-->