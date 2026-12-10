# Advice Buy Cap（记录）
The fund repository's advice buy-cap cleanup removes visible buy upper-limit wording from index signal output and adjusts trend and detail rendering.

## Scope and Gate
- An initial scan found three buy-cap messages in `D:\repository\fund\price_position.py` at lines 287, 319, and 351 using `买入需≤` with max_close/min_close values.
- On 2026-12-07 an orchestrator gate blocked the first write to `D:\plan\fund\1fb867e188a5.md` because no todo_write plan had been listed; a todo list was then updated before the plan file was created.
- The first review rejected the plan with score 0/100 and P0 because only a local path was supplied; the reviewer asked for the plan body, changed files, dependencies, edge handling, and per-step verification.
- The assistant retried with `plan_path`; review passed with score 73/100, approved_sha256 `21dfff602a37b65763af27b6da07bd41fa24ef391308451c957d9e9731390b2e`, approved_version 1, and no P0 blockers.
- Review P1 warnings concerned buy-cap value source for display_rows, `export_advice_sqlite.py` duplicate 收盘 text and trend_aux JS, and missing assertions for NDX/SPX caps, threshold boundaries, ⓘ rule text, and all-index consistency.
- The assistant stated the user had already chosen the simplified recommended scope and bound the approval before implementation.

## Implementation
- Before edits, a baseline test run in `D:\repository\fund` passed 9 tests in 0.63 seconds with exit code 0.
- A scan located regeneration guidance: `python backtest.py -m trade` or `-m inception` regenerates `trade_inception_present.html` after metric/threshold changes.
- On 2026-12-07 `us_index_signal.py` was updated twice, `backtest_html.py` once, and `web/advice_engine.js` twice.
- The displayed `build_advice_by_code` imported `tencent_symbol_for_index` and added `tencentSymbol` from `realtime_quote` to each `by_code` entry.
- Work paused before regeneration with tests and JavaScript syntax checking as the next step.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "project",
  "name": "advice_buy_cap",
  "source_extraction_id": "9fc4bc9c4099418fb3cbee9369aedd7b",
  "version": 1,
  "memory_type": "entities"
}
-->