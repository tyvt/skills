# Holding Average Cost Panel Update（记录）
The investment-push project started the session-holding-avg-cost work item on 2026-12-07 to add a holding average cost field (持仓成本均价 / avgCost) to the backtest HTML panel.

## Plan And Approval
- Plan file `D:\plan\fund\session-holding-avg-cost-20261207.md` passed review at 84/100 with no P0 blockers, approved SHA 749a3f8f5d7298b7df3fb4e6a95fb3dc146e87f48a46166fe959eb32c0125bbb, version 1.
- An orchestrator gate required a todo_write plan and a clean baseline before the first edit in any project or cwd.
- Baseline was clean: py_compile COMPILE_OK and 14 pytest tests passing.
- The user confirmed implementation after review; plan frontmatter was finalized before edits.

## Implementation And Validation
- Three template edits were applied to `D:\repository\fund\backtest_html.py` and one update to `tests/test_backtest_html.py`.
- The HTML template gained a "持仓成本均价" label and an `avgCost` field, asserted by the new test.
- After changes, py_compile stayed COMPILE_OK and pytest rose to 15 passed (one new test).
- Reviewer refinements to apply: set `result.avgCost=null` when `totalUnitsBought<=0`, assert the numeric avgCost value with a fixed buy/sell sequence, share the same avgCost with the discount-rate display, and decide whether the regenerated HTML is committed.

## Remaining Work
- CSS/JS templates are inlined, so HTML must be fully regenerated via `python backtest.py -m trade` (or `-m inception`), writing `trade_inception_present.html` and auto-refreshing the panel every successful run.
- Manual panel refresh still uses `python push.py`; no skip switch exists and refresh failure only warns.
- Per the frontend-task exception, commit/push questions come after browser verification; nothing was committed or pushed at session end.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "project",
  "name": "holding_avg_cost",
  "source_extraction_id": "f3da241c07594ceca12dfde130dd599a",
  "version": 1,
  "memory_type": "entities"
}
-->