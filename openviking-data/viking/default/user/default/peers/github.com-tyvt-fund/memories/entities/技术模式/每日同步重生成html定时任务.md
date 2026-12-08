# Daily Sync And Regenerate HTML Task
The investment-push project has a DSH scheduled task that syncs trading data every day at 00:00 Asia/Shanghai and regenerates the backtest HTML only when the data advances.

## Task Configuration
- Scheduler: DSH `dsh-schedule-task`, `new` mode with a new session each day, triggered at 00:00 Asia/Shanghai.
- Task ID: `schedule-5d62b849-f834-4898-bd0c-36a2a585a6bc`; first trigger 2026-12-01 00:00 +08:00; `FREQ=DAILY`; visible in the Web list.
- Script: `D:\repository\fund\daily_sync_and_regen.py`; supports `--dry-run`; logs append to `output/daily_sync_and_regen.log`.
- "12:00" means fetching the day that just ended (at 00:00, fetch the previous day); implementation does not hardcode dates.
- As of 2026-12-07, status was `active`, next local run was 2026-12-08 00:00 +08:00, and the last delivery was at 2026-12-06 16:00:15.847 UTC; the prompt requires reporting sync-before/after `max(trade_date)`, whether new data was fetched, whether HTML was regenerated, and the log path, and on nonzero exit to report the failure reason without rerunning completed steps.

## Execution Logic
- Sync: `python sync_market_duckdb.py --skip-stockdb`; stage 2 StockDB is skipped because `stock_sdk` is missing, retaining stage 1 public fetch plus stage 3 CSV-to-DuckDB.
- New-data check: compare `SELECT max(trade_date) FROM ts_point` before and after sync; regenerate only when `after > before`, reusing `sync_meta.max_date` / `ts_point.trade_date`.
- Regeneration: `python backtest.py --mode trade`; rc==0 automatically refreshes the panel to produce HTML.
- The decision logic was extracted as pure function `should_regenerate`, with five branch unit tests passing.

## Validation And State
- `py_compile` passed; end-to-end run returned rc=0 and correctly skipped regeneration on "no new data".
- Plan `D:\plan\fund\session-fe236c75-48f3-4f77-a29d-2dc5933c0c16.md` passed plan_review (84/100), was confirmed by the user, and was implemented.
- Local commit `c0810e5`; `git push origin master` failed twice with `Connection was reset`, so a manual push was needed after network recovery.
- DB(11-28) vs HTML(11-27) mismatch was a validation side effect; artifacts are gitignored under `output/`.


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "每日同步重生成HTML定时任务",
  "source_extraction_id": "2cc94bbe46c74f3798472ace074812e9",
  "peer_id": "github.com-tyvt-fund",
  "version": 2,
  "memory_type": "entities"
}
-->