# Stock Valuation Data Sources（记录）
Data sources and pipeline for PE/PB/ROE valuation history used by the stock K-line dashboard pages 600900 and 003816.

## Public Sources
- Baidu via akshare `stock_zh_valuation_baidu` supplies PE(TTM) and PB history (period "all"); its 股息率/dividend-yield indicator errors out and is unusable.
- Sina via akshare `stock_financial_analysis_indicator` supplies ROE history; both sources were confirmed working on akshare 1.18.74.
- The available local data cannot produce precise ROE/payout-ratio ladders or an exact rolling dividend yield.

## Pipeline and Output
- `fetch.py` was extended with `fetch_valuation` and `fetch_roe`; each key now fetches independently with old-payload fallback on failure.
- Output was written to `data/600900.js` and `data/003816.js`: 600900 valuation 601 rows and roe 47 rows; 003816 valuation 885 rows and roe 47 rows.
- The ROE series uses the source column `加权净资产收益率(%)` and is stored as key `roe_weighted` (weighted ROE, not deducted ROE).

## Data Caveats
- Missing `roe_weighted` values: 600900 has 1 row (2016-12-31); 003816 has 17 pre-IPO rows (2015 to 2019-03, before its 2019-08 listing).
- Browser caching of `data/*.js` required a fresh browser session to load the new `valuation` and `roe` keys.
- Local `kline` rows contain only date/open/close/high/low/vol/amount/turnover; `dividend` has only 7 ex-dividend records.

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "stock_valuation_sources",
  "source_extraction_id": "09800bab19f94c94af153fdd51caf0da",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "stock_valuation_sources",
  "source_extraction_id": "09800bab19f94c94af153fdd51caf0da",
  "version": 1,
  "memory_type": "entities"
}
-->