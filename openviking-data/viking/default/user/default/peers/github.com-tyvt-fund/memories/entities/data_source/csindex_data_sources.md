# CSIndex Data Sources
The CSIndex data sources provide index indicators, performance history, and reserved component weights for the repository.

## Indicator And Perf
- `csindex_indicator` provides PE and dividend yield for about the last 20 trading days from `https://oss-ch.csindex.com.cn/static/html/csindex/public/uploads/file/autofile/indicator/{code}indicator.xls` at daily frequency; entry `market_data.read_indicator_history`.
- `csindex_perf` provides close, rolling PE, and trading value from `https://www.csindex.com.cn/csindex-home/perf/index-perf` at daily frequency; entry `market_data.get_index_perf_history`.
- `csindex_closeweight` is reserved for constituent weights from `…/closeweight/{code}closeweight.xls` on rebalance days and is not directly called.
- `DATA_SOURCES.md` lists covered index examples `H30269` and `000688`; env vars include `CSINDEX_INDICATOR_BASE_URL` and `INDEX_PERF_URL`.

## Perf History Code
- `_fetch_index_perf_history` calls `INDEX_PERF_URL` with `indexCode`, `startDate`, and `endDate`, then maps `tradeDate` to `date`, `peg` to `rolling_pe`, `close` to `close`, and `tradingValue` to `trading_value`.
- `load_index_perf_history` caches full history, returns cached data when fresh, and fills missing segments from `get_index_base_date(index_code) or 19900101` before the cached minimum and after the cached maximum.
- `get_index_perf_history(index_code, start_date=None, end_date=None, years=10)` prefers the full local cache and filters by `start_date`, `years`, or `end_date`.
- `config/network.py` sets `INDEX_PERF_URL` with `_env_str("INDEX_PERF_URL", _DEFAULT_INDEX_PERF_URL)`, while `data_sources.py` defines `INDEX_PERF_URL` as `https://www.csindex.com.cn/csindex-home/perf/index-perf`.

## API Fields
- Observed perf response keys include `tradeDate`, `indexCode`, `indexNameCnAll`, `indexNameCn`, `indexNameEnAll`, `indexNameEn`, `open`, `high`, `low`, `close`, `change`, `changePct`, `tradingVol`, `tradingValue`, `consNumber`, and `peg`; no PB field was observed.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "data_source",
  "name": "csindex_data_sources",
  "source_extraction_id": "132a0f23e2c143c39917756a077c8ac8",
  "version": 1,
  "memory_type": "entities"
}
-->