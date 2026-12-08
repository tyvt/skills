# Summary
On 2026-12-07, `backtest_html.py` was updated in three surgical template-wiring edits to connect the backtest panel to AdviceEngine by removing the legacy `DAILY_ADVICE_BY_CODE` declaration and adding two script tags in `<head>`. Legacy JavaScript functions guard on `typeof DAILY_ADVICE_BY_CODE === 'undefined'`, so removing the declaration made them return early and avoided the `setInterval` double-write. `py_compile` then passed.
# 2026-12-07 (Monday) ChatLog:
**assistant [peer=github.com-tyvt-fund]**: I have enough facts. The engine (`window.AdviceEngine`) auto-loads on DOMContentLoaded, owns the card host, and is already "完成" per the handoff — so my job is strictly the template wiring (item 1) without redesigning the engine. Making three surgical edits to `backtest_html.py`:
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\backtest_html.py has been updated successfully.
**assistant [peer=github.com-tyvt-fund]**: The edit already short-circuits the old JS: every legacy function guards on `typeof DAILY_ADVICE_BY_CODE === 'undefined'` (lines 1067/1102/1160/1174), so removing the declaration makes them return early and prevents the `setInterval` double-write — no need to delete 150 lines. Now adding the two script tags in `<head>`:
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\backtest_html.py has been updated successfully.
**assistant [peer=github.com-tyvt-fund]**: Cost climbing — narrowing to essential actions only. Syntax-checking the edited Python file (no npm build; Python project) and reading the `daily_sync_and_regen.py` target in parallel:
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
PY_COMPILE_OK

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "advice_engine_wiring",
  "goal": "Wire AdviceEngine template",
  "summary": "On 2026-12-07, `backtest_html.py` was updated in three surgical template-wiring edits to connect the backtest panel to AdviceEngine by removing the legacy `DAILY_ADVICE_BY_CODE` declaration and adding two script tags in `<head>`. Legacy JavaScript functions guard on `typeof DAILY_ADVICE_BY_CODE === 'undefined'`, so removing the declaration made them return early and avoided the `setInterval` double-write. `py_compile` then passed.",
  "ranges": "165-170",
  "source_extraction_id": "b67e26fa3a8b4068af19a61cbc437b2a",
  "version": 1,
  "memory_type": "events"
}
-->