# Fund Backtest Workflow
The fund repository uses trade_inception_present.md/html as the trade-mode backtest output and shared advice panel.

## Regeneration
- The trade table covers `trade_inception_present.md/html` from 2015-01-01 to latest using buy/sell criteria.
- README states metrics/threshold changes require a full trade-mode backtest and HTML regeneration: `python backtest.py -m trade` or `-m inception`.
- The output is `trade_inception_present.html`, and the daily advice panel points to the same file.
- `python push.py` remains the independent manual panel refresh.
- `inception_present` is a legacy artifact and is no longer generated.

## Automation
- After every successful `backtest.py` run, the daily advice card is automatically refreshed to `trade_inception_present.html`, equivalent to a `push.py` panel refresh.
- There is no skip switch; refresh failure only warns and does not affect backtest results.
- `export_advice_sqlite.py` is read-only and uses `report.generate_reports` plus `build_advice_by_code`, with no new data source.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "workflow",
  "name": "fund_backtest_workflow",
  "source_extraction_id": "9fc4bc9c4099418fb3cbee9369aedd7b",
  "version": 1,
  "memory_type": "entities"
}
-->