# Fund Report Workflow
The fund repository uses shared report notes, HTML regeneration, and a common plan template for backtest updates.

## Backtest Notes
- `backtest_buy_signals.py:122-126` `BACKTEST_BUY_ONLY_NOTE` says the buy-only backtest adds buys on signal days and holds, excludes take-profit/valuation sells, and points to the full strategy with staged take-profit + valuation sell points in `trade_inception_present.md` from `backtest_trade_signals.py`.
- `backtest_buy_signals.py:127-130` `BACKTEST_AMOUNT_NOTE` says listed amounts are fixed backtest baselines × daily change scaling, independent of signal count; amount size does not change buy count.

## HTML Regeneration
- `backtest.py:15` labels "trade" as index buy/sell swing backtest output `trade_inception_present.md/html`; `backtest_buy_signals.py:125` references `trade_inception_present.md`.
- `backtest_buy_signals.py:1475` sets `write_html=True`; `:1495` generates HTML only when `write_html and chart_tables`.
- `backtest_html.py:1384` derives `const stem` from `location.pathname`, defaults to `trade_inception_present.html`, and strips `.html?`.
- `backtest_trade_signals.py:1308` defines `save_result(markdown, filename=None, write_html=True, **html_kwargs)`; `:1317` writes HTML when `write_html` and `daily_tables`; `:1403-1404` save `trade_inception_present.md` with `write_html=not args.no_html`.

## Daily Regeneration
- `daily_sync_and_regen.py:10-11` documents normal sync → decision → conditional regeneration and `--dry-run` judging/printing without sync or backtest.
- `daily_sync_and_regen.py:13` writes `output/daily_sync_and_regen.log` by append under gitignored `output/`; `push.py:2` refreshes the daily advice card into `trade_inception_present.html`, sharing the HTML with historical charts.

## Plan Template
- `D:\plan\TEMPLATE.md:1-8` frontmatter requires `status: draft`, `human_confirmed: false`, `risk: low`, `review_override: false`, `session: <sessionId>`, and `title: <one-line task name>`.
- `D:\plan\TEMPLATE.md:10-35` requires sections for background, verified facts with file:line evidence, implementation steps, risks/rollback, verification, and scope with involved files and explicit non-goals; validation must state "not executed" when not run and include quantitative acceptance criteria when present.
- `D:\plan\TEMPLATE.md:32` requires front-end tasks to include agent-browser real-device verification with recording/screenshot evidence and user confirmation before commit/push/ZenDAO write-back when a link exists; submission questions must not appear in the plan-confirmation round.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "software_workflow",
  "name": "fund_report_workflow",
  "source_extraction_id": "f149cda2ea534446b64ba47855221454",
  "version": 1,
  "memory_type": "entities"
}
-->