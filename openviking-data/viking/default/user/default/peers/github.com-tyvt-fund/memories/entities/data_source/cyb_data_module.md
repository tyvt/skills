# CYB Data Module
The CYB data module handles ChiNext index PE, PB, dividend, and price history sources in the repository.

## Sources
- `legulegu_pe` / `legulegu_cyb_pe_page` provide monthly Shenzhen-exchange-style ChiNext rolling PE via API `https://legulegu.com/api/stock-data/market-pe` and page `https://legulegu.com/stockdata/cybPE`; entry `cyb_data.fetch_cyb_pe_szse_official`.
- `legulegu_pb` provides daily ChiNext PB via `https://legulegu.com/api/stockdata/index-basic-pb`; entry `cyb_data.fetch_cyb_pb_history`.
- `legulegu_dividend` provides daily ChiNext dividend yield via `https://legulegu.com/api/stockdata/guxilv`; entry `cyb_data.fetch_cyb_dividend_history`.
- `sina_a_index` provides ChiNext daily K via `https://finance.sina.com.cn/realstock/company/sz399006/hisdata/klc_kl.js`; entry `ak.stock_zh_index_daily('sz399006')`.

## Processing And Cache
- Legulegu PE is published monthly; `cyb_data` converts it to daily PE using the index close.
- Legulegu APIs are accessed through akshare and require a CSRF cookie.
- `DATA_SOURCES.md` lists `cache/cyb/cyb_pe_szse.csv` (`date`, `index_close`, `pe`), `cache/cyb/cyb_pb.csv` (`date`, `pb`, `pb_equal`, `pb_median`), `cache/cyb/cyb_dividend.csv` (`date`, `dividend_yield`), and `cache/cyb/cyb_price.csv` (`date`, `close`).


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "data_source",
  "name": "cyb_data_module",
  "source_extraction_id": "132a0f23e2c143c39917756a077c8ac8",
  "version": 1,
  "memory_type": "entities"
}
-->