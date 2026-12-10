# CYB 数据模块
CYB 数据模块处理仓库中创业板指数的 PE、PB、股息和价格历史数据源。

## 数据源
- `legulegu_pe` / `legulegu_cyb_pe_page` 通过 API `https://legulegu.com/api/stock-data/market-pe` 和页面 `https://legulegu.com/stockdata/cybPE` 提供深交所风格的创业板月度滚动 PE；入口 `cyb_data.fetch_cyb_pe_szse_official`。
- `legulegu_pb` 通过 `https://legulegu.com/api/stockdata/index-basic-pb` 提供创业板日度 PB；入口 `cyb_data.fetch_cyb_pb_history`。
- `legulegu_dividend` 通过 `https://legulegu.com/api/stockdata/guxilv` 提供创业板日度股息率；入口 `cyb_data.fetch_cyb_dividend_history`。
- `sina_a_index` 通过 `https://finance.sina.com.cn/realstock/company/sz399006/hisdata/klc_kl.js` 提供创业板日 K 数据；入口 `ak.stock_zh_index_daily('sz399006')`。

## 处理与缓存
- Legulegu PE 按月发布；`cyb_data` 使用指数收盘价将其转换为日度 PE。
- Legulegu APIs 通过 akshare 访问，并且需要 CSRF cookie。
- `DATA_SOURCES.md` 列出了 `cache/cyb/cyb_pe_szse.csv`（`date`、`index_close`、`pe`）、`cache/cyb/cyb_pb.csv`（`date`、`pb`、`pb_equal`、`pb_median`）、`cache/cyb/cyb_dividend.csv`（`date`、`dividend_yield`）和 `cache/cyb/cyb_price.csv`（`date`、`close`）。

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