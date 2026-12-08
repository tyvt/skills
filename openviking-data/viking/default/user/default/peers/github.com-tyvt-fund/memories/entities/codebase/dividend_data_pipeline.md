# Dividend Data Pipeline
The dividend data pipeline builds PE, dividend-yield, spread, and rolling-percentile signal history for the fund investment push repository at D:\repository\fund.

## Signal History
- `dividend_data.py` `build_signal_history(...)` builds PE, dividend-yield, spread, and rolling-percentile history: official PE/dividend values from `read_indicator_history` are preferred via backward `merge_asof`; missing PE falls back to `rolling_pe`; missing dividend yield falls back to calibrated mean of `dividend_yield * PE` divided by PE; rows missing PE, dividend yield, or bond yield are dropped.
- The history adds `spread = dividend_yield - bond_yield`, PE and spread rolling percentiles, 10-year spread statistics, low/high/range position fields, dividend sustainability fields, and total-return close.

## Data Sources
- `data_sources.py` registers `csindex_indicator` at `https://oss-ch.csindex.com.cn/static/html/csindex/public/uploads/file/autofile/indicator/{code}indicator.xls` for official indicators, consumed by `market_data.read_indicator_history` and `dividend_data`; `csindex_perf` uses `https://www.csindex.com.cn/csindex-home/perf/index-perf`, supplies close, rolling PE (`peg`), and turnover, and is consumed by `market_data.get_index_perf_history` and `dividend_data.build_signal_history`.

## DuckDB State
- On 2026-12-07 DuckDB tables were `cn_index_indicator`, `kv_snapshot`, `sync_meta`, `ts_point`, and `ts_series`; `cn_index_indicator` columns were `index_code`, `trade_date`, `pe`, `pe2`, `dividend_yield`, and `dividend_yield2`.
- On 2026-12-07 `cn_index_indicator` had codes `000688`, `000906`, `H30269`, `000922`, and `930955`; `980081` and `480081` had count 0, there were no `980081` cache files, and the CNIndex HTTP probe returned 404, so `980081` lacks PE/dividend-yield history required by the dividend buy strategy.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "codebase",
  "name": "dividend_data_pipeline",
  "source_extraction_id": "05e028802ccf48278cc688c650096073",
  "version": 1,
  "memory_type": "entities"
}
-->