# H30269 Backtest HTML Handoff
This handoff chain records the 2026-11-30 backtest HTML rerun, data verification, and H30269 chart-dropdown fix.

## Goal And Acceptance
- chain_id=回测HTML重跑数据拉到上一交易日, hop=1; the document reported maxHops=10, but AGENTS.md P0 makes section 4 clearance, not hop count, the termination condition.
- Acceptance required data through the last trading day, a full `python backtest.py --mode trade` rerun, regenerated HTML and daily panel with date/granularity/index-dropdown checks, and validation evidence in session.
- Explicit do-not-redo items were the prior dividend-low-volatility code restore (commit `e07b7db`, local only, unpushed), completed entry/call-chain work, baseline pytest, and smoke backtest.

## Data And Rerun
- `scripts/run_sync_then_optimize.py` was absent; `sync_market_duckdb.py` was confirmed as the unified sync entry and `sync_data_cache.py:221` points to it.
- CSV caches, DuckDB `max trade_date`, and the existing HTML were already at 2026-11-27, the true previous trading day before 2026-11-30 because 11-28/29 were weekend; live sync was skipped to avoid pulling 11-30 data.
- The existing output was `trade_inception_present.html`, not the stale `2015-01-01_present.html` from memory.
- Full backtest reruns succeeded with exit 0; H30269 results showed 379 buys and +103.5%, and the daily panel auto-refreshed through 2026-11-27.

## Dropdown Gap And Fix
- Initial HTML contained H30269 in the result table, page meta, and daily advice panel, but the chart dropdown had only NDX/399006/000688.
- Root cause: `collect_trade_chart_tables` had no dividend-index loop, while `backtest_all` backtested H30269 through `panels.dividend_panel()` on a separate buy-only dividend path.
- After plan review and user confirmation, a +16-line patch before `backtest_trade_signals.py:940` added the dividend loop using `dividend_panel`, `is_buy_signal_row`, and `total_return_close`, with missing columns skipped.
- `python -m py_compile` passed, the full rerun exited 0, and assertions confirmed dropdown options NDX/H30269/399006/000688, a 2893-row H30269 payload, and no regression for the original three indices.

## Validation And Closeout
- Browser validation showed H30269 selected as 中证红利低波动 with day granularity, date through 2026-11-27, a rendered line chart, and green buy markers; switching back to NDX showed no regression.
- The verification screenshot `backtest-h30269-verify-20261130-174817.png` was embedded as evidence and then cleaned as a temp artifact.
- The user chose local commit only; commit `14cf519` contained only `backtest_trade_signals.py` (+16 lines) and was not pushed, while `e07b7db` remained local and unpushed.
- HTML/MD outputs were gitignored; `.plan/`, `.task-state/`, and `_review.json` were pre-existing untracked items and were not touched.
- Section 4 was cleared and the chain terminated with no next hop or pending item.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "tech_doc",
  "name": "h30269_backtest_handoff",
  "source_extraction_id": "27cf470d18b946a39f4173d8e9d79ec9",
  "version": 1,
  "memory_type": "entities"
}
-->