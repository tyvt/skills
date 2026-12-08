# Bond Yield Sources
The bond yield sources provide Chinese and US 10-year yield history for spread calculations in the repository.

## Sources
- `eastmoney_bond` provides Chinese 10Y yield via `https://datacenter.eastmoney.com/api/data/get` at daily frequency with `type=RPTA_WEB_TREASURYIELD`, field `EMM00166466`, and parameters `sty=ALL`, `st=SOLAR_DATE`, `sr=-1`, `p=1`, `ps=1`, `pageNo=1`, `pageNum=1`; entry `market_data.get_gov_bond_yield`.
- `fred_us10y` provides US 10Y DGS10 via `https://fred.stlouisfed.org/graph/fredgraph.csv?id=DGS10` at daily frequency; entry `us_index_data.fetch_us10y_history`.
- `sina_us_bond` is the US 10Y fallback through `ak.bond_zh_us_rate()` from Sina Finance when FRED fails.
- Chinese bond history gaps are backfilled by `config.network.BOND_YIELD_FALLBACK_BY_YEAR` by year.

## History And Cache
- Because the Eastmoney interface returns at most 500 records per call, `_fetch_gov_bond_yield_history` paginates up to `BOND_HISTORY_MAX_PAGES` with `ps=BOND_HISTORY_PAGE_SIZE` and `p` / `pageNo` / `pageNum` set to the page number.
- `_fetch_gov_bond_yield_history` deduplicates history by `SOLAR_DATE`, maps `SOLAR_DATE` to `date`, and maps the yield series to `bond_yield`.
- `cache/us/fred_DGS10.csv` uses FRED `observation_date` and the DGS10 series value.
- `cache/us/us10y_akshare.csv` uses `date` and `us10y`.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "data_source",
  "name": "bond_yield_sources",
  "source_extraction_id": "132a0f23e2c143c39917756a077c8ac8",
  "version": 1,
  "memory_type": "entities"
}
-->