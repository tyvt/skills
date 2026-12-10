# Fund Data Layout（记录）
The fund repository at D:\repository\fund has index metadata, market-data helpers, and cached CSV panels used by offline backtests.

## Index Configuration
- config/indices.py defines INDICES as H30269 (中证红利低波动), 000922 (中证红利), and 930955 (红利低波100), and maps dividend price indices to total-return indices H30269→H20269, 000922→H00922, and 930955→H20955.
- Other configured indices include KC50_INDEX 000688 (科创50), CYB_INDEX 399006 (创业板指), NDX_INDEX NDX (纳斯达克100) with start 2010-01-01, and SPX_INDEX SPX (标普500) with start 2013-01-01; CN_BROAD_INDICES includes KC50_INDEX and US_INDEX_KEYS is ("ndx", "spx").
- index_meta.py:17-28 sets INDEX_BASE_DATES: H30269/H20269 20081231, 000922/H00922 20041231, 930955/H20955 20051230, 000906 20070115, 000688 20200723, 399006 20100601; NDX and SPX use their market data starts with hyphens removed.
- get_index_base_date(code) looks up uppercase codes in INDEX_BASE_DATES; get_index_base_date_iso(code) returns ISO dates.

## Data Helpers
- market_data.py has get_index_perf_history(index_code, start_date=None, end_date=None, years=10), _fetch_gov_bond_yield_history(), get_gov_bond_yield_history(), and get_gov_bond_yield().
- price_position.py has attach_ma_trend(panel, ma_days=200, slope_lookback=60, close_col="close"); market_data.py has attach_bond_yield(panel, bond_history=None) around line 344.
- Government bond history uses BOND_YIELD_FIELD EMM00166466, deduplicates on SOLAR_DATE, divides the raw field by 100, caches under bond_yield_history in the cn subdirectory, and upgrades old cached histories shorter than 2000 rows before returning normalized data.

## Cache Panels
- cache/cyb/cyb_price.csv has 4011 lines including header and columns date, close, high, low, open, volume; the first data row is 2010-06-01.
- cache/cn/index_perf_H20269.csv has 4357 lines including header and columns date, change_pct, close, rolling_pe, trading_value, trading_vol; the first data row is 2008-12-31.
- cache/cn/index_perf_000906.csv has 4837 lines including header and columns date, change_pct, close, high, low, open, rolling_pe, trading_value, trading_vol; the first data row is 2007-01-15.
- On 2026-12-07, cache/cn contained index_perf_000688.csv, index_perf_000906.csv, index_perf_000922.csv, index_perf_930955.csv, index_perf_H00922.csv, index_perf_H20269.csv, index_perf_H20955.csv, index_perf_H30269.csv, and indicator_930955.csv.

## Dividend Price And Total-Return Samples
- cache/cn/index_perf_930955.csv has columns date, change_pct, close, high, low, open, rolling_pe, trading_value, trading_vol; its first data row is 2005-12-30 with close 1011.17 and its 2026-12-04 close is 11739.67.
- cache/cn/index_perf_H20955.csv has columns date, change_pct, close, rolling_pe, trading_value, trading_vol; its first data row is 2005-12-30 with close 1000.0 and its 2026-12-04 close is 23682.32.
- The 2026-12-07 environment reported Python 3.10.0 and pandas 2.3.3, with TEMP set to C:\Users\ADMINI~1\AppData\Local\Temp.

<!-- MEMORY_FIELDS
{
  "category": "repository",
  "name": "fund_data_layout",
  "source_extraction_id": "d5ca2fab094f44ceb2d2dae2544ec237",
  "peer_id": "github.com-tyvt-fund",
  "version": 2,
  "memory_type": "entities"
}
-->