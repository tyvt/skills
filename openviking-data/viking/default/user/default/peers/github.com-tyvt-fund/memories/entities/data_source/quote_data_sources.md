# Quote Data Sources
The quote data sources provide real-time prices and ETF daily K data in the repository.

## Realtime Quotes
- `tencent_quote` provides index/stock real-time prices from `https://qt.gtimg.cn/q={code}` with comma-separated batch codes; entry `realtime_quote` covers H30269, 399006, NDX, SPX, and others.

## ETF History
- `akshare_etf_sina` provides ETF daily K through `ak.fund_etf_hist_sina`; it is used for ETFs tracking H30269 in spot checks.

## Akshare Wrapper
- `DATA_SOURCES.md` lists an Akshare wrapper layer for market data access.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "data_source",
  "name": "quote_data_sources",
  "source_extraction_id": "132a0f23e2c143c39917756a077c8ac8",
  "version": 1,
  "memory_type": "entities"
}
-->