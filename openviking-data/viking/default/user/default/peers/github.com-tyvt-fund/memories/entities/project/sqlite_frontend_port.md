# SQLite Frontend Port
The fund repository port work uses SQLite data/history and frontend buy/sell calculation after the 2026-12-07 pipeline mapping.

## Data Contract
- For SQLite portability, `backtest_html.py:406` serializes `payload` as `data_json` and `backtest_html.py:480` injects `const ALL_DATA = {data_json};`.
- JavaScript consumes `ALL_DATA` at `backtest_html.py:941`, `:1181`, `:1190`, `:1194`, `:1200`, and `:1204`.
- The generated HTML showed a list of dates and a `closes` array in that payload.

## Requested Direction
- On 2026-12-07 the user deleted the trading-hours 5-minute `push.py` task and requested a pure-frontend port using SQLite for data/history and frontend buy/sell calculation.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "project",
  "name": "sqlite_frontend_port",
  "source_extraction_id": "54a512b53e8b4877933a468176d71384",
  "version": 1,
  "memory_type": "entities"
}
-->