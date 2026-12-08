# HTML Refresh Workflow
The HTML refresh workflow regenerates trading-panel HTML artifacts from Python backtest outputs.

## Entry Points
- `backtest_html.py:1190 save_backtest_html` (called by `backtest_buy_signals.py:1332`, `backtest_trade_signals.py:1307`), `backtest_html.py:416` reads `web/advice_engine.js`, `backtest_html.py:211 refresh_daily_advice` refreshes only the daily-advice block, `push.py:19 refresh_panel`.
- Refresh via `python push.py`, not `python backtest_trade_signals.py` (reuses old `DAILY_ADVICE` block); `DAILY_ADVICE_BY_CODE` never declared, `syncAdviceCard`/`refreshAdviceSidecar` dead code; `file://` blocks sidecar fetch, use local HTTP server.

## Staleness
- HTML artifacts do not auto-update after Python changes (recurring stale HTML issue); after 2026-12-08 changes panel HTML had 0 `盘中预警` occurrences until refreshed.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "build_workflow",
  "name": "html_refresh",
  "source_extraction_id": "5f525b22d87344c29df159da8e92b6d5",
  "version": 1,
  "memory_type": "entities"
}
-->