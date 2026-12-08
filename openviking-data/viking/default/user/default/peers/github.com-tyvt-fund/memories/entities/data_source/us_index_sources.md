# US Index Sources
The US index sources provide NDX and SPX price, PE, dividend-yield proxy, and FRED data in the repository.

## Price And PE
- `hom_ndx_forward_pe` supplies Nasdaq 100 TTM/forward PE from `https://historyofmarket.com/api/ndx/forward-pe.json` at TTM daily and forward monthly frequency; entry `us_index_data.fetch_pe_payload`.
- `fred_nasdaq100` supplies the Nasdaq 100 price index from FRED CSV at daily frequency; entry `us_index_data.fetch_price_history`.
- `sina_us_ndx` supplies Nasdaq 100 daily K from `…/staticdata/us/NDX` for cross-checking and recent gap filling.
- `nasdaq_qqq_summary` supplies QQQ dividend yield as an NDX proxy from `https://api.nasdaq.com/api/quote/QQQ/summary?assetclass=etf` at daily frequency.

## Cache And Config
- Local cache includes `cache/us/*_forward_pe.json` and `*_price_*.csv`.
- `cache/us/ndx_forward_pe.json` and `cache/us/spx_forward_pe.json` use `current`, `trailing`, and `forward`; historical records use `date` and `value`.
- `cache/us/ndx_price_akshare.csv` and `cache/us/spx_price_akshare.csv` use `date` and `close`; `cache/us/fred_NASDAQ100.csv` and `cache/us/fred_DGS10.csv` use FRED `observation_date` plus series values.
- `cache/us/us10y_akshare.csv` uses `date` and `us10y`; `cache/us/ndx_qqq_dividend_yield.json` and `cache/us/spx_spy_dividend_yield.json` store raw NASDAQ QQQ/SPY summary JSON.
- Relevant env vars are `NDX_FORWARD_PE_URL`, `SPX_FORWARD_PE_URL`, and `FRED_CSV_BASE_URL`.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "data_source",
  "name": "us_index_sources",
  "source_extraction_id": "132a0f23e2c143c39917756a077c8ac8",
  "version": 1,
  "memory_type": "entities"
}
-->