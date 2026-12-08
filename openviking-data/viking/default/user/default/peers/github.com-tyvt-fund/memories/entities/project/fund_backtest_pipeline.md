# Backtest Pipeline
The fund repository's backtest pipeline maps mode dispatch, panel refresh, and daily regeneration behavior as of 2026-12-07.

## Mode Dispatch
- `backtest.py` defaults to `--mode trade`, maps it to `backtest_trade_signals`, and treats `--mode inception` as an alias of `trade`.
- `--mode break-even` is dynamically mapped to `backtest_break_even` through `MODE_MODULES` and `importlib.import_module`.
- After a successful run, `backtest.py` imports `push.refresh_panel` and only warns if panel refresh fails.

## Panel Refresh
- `push.py` refreshes the daily buy/sell advice card in `trade_inception_present.html` via `refresh_daily_advice`.
- The original WeChat push was discontinued in favor of HTML panel generation.
- The panel is validated for advice-card markers and absence of the generation-failure marker.

## Daily Regeneration
- `daily_sync_and_regen.py` syncs data and regenerates HTML only when `max(ts_point.trade_date)` after sync is strictly greater than before; `should_regenerate(before, after)` is pure.
- `--dry-run` only decides/prints; the log is `output/daily_sync_and_regen.log`; `_run()` uses the same Python interpreter with a fixed cwd at the repository root and returns rc.
- On 2026-12-07 the main path used `sync_market_duckdb.py --skip-stockdb` followed by `backtest.py --mode trade` when regeneration was needed.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "project",
  "name": "fund_backtest_pipeline",
  "source_extraction_id": "54a512b53e8b4877933a468176d71384",
  "version": 1,
  "memory_type": "entities"
}
-->