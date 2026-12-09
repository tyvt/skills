# fund repository
The `fund` repository is a DSH Web workspace located at `D:\repository\fund` that contains backtest HTML reports.

## Structure
- Backtest reports are stored under `output/backtest/`, including `trade_inception_present.html`.
- The backtest HTML files are standalone static HTML with inline JavaScript and no `package.json`, so no npm build applies.

## Key report details
- `trade_inception_present.html` uses inline helpers such as `formatPct`, `fwdReturn`, and `H6`.
- Its return-metric fields include `marginalReturn6m`, `marginalReturn12m`, and `marginalValidCount`.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "repository",
  "name": "fund_repository",
  "source_extraction_id": "138a1e8b4dfa4ad3b68ef3aec427703e",
  "version": 1,
  "memory_type": "entities"
}
-->