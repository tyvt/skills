# Fund Data Artifacts
The fund repository stores CSV caches, charting dependencies, SQLite advice state, and generated chart artifacts.

## CSV Caches
- On 2026-12-09 `cache\cn\index_perf_000688.csv` has columns `date`, `change_pct`, `close`, `high`, `low`, `open`, `rolling_pe`, `trading_value`, `trading_vol`, `tradeDate`, `indexCode`, `indexNameCnAll`, `indexNameCn`, `indexNameEnAll`, `indexNameEn`, `change`, `changePct`, `tradingVol`, `tradingValue`, `consNumber`, and `peg`.
- On 2026-12-09 `cache\cn\indicator_000688.csv` has `date`, `pe`, `pe2`, `dividend_yield`, `dividend_yield2`, plus five garbled Chinese-labelled metadata columns for `Index Code`, `Chinese Name(Full)`, Chinese short name, `English Name(Full)`, and English short name; normalized usable fields are `date/close/high/low/open/change_pct/rolling_pe/trading_vol/trading_value/peg/pe/dividend_yield`.

## Charting and Storage
- `DATA_SOURCES.md:179`: on 2026-12-07 ECharts switched from jsDelivr to `https://cdn.bootcdn.net/ajax/libs/echarts/5.6.0/echarts.min.js` for inline charts in `backtest_html.py`/`backtest_report.py`; the CDN changed again that day during the Canvas self-draw migration.
- `advice_history.sqlite` is 36,864 bytes, with basis 7 rows/5,225 JSON bytes, config 8 rows/2,096 JSON bytes, and meta 2 rows/66 JSON bytes; about 7.4KB core JSON in about 830KB HTML is negligible.
- On 2026-12-08 `output/backtest/trade_inception_present.html` uses custom Canvas `SelfChart`; `setOption` takes `title`, `labels`, `closes`, `ma200`, `buyPoints`, and `sellPoints`.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "data_artifacts",
  "name": "fund_data_artifacts",
  "source_extraction_id": "f149cda2ea534446b64ba47855221454",
  "version": 1,
  "memory_type": "entities"
}
-->