# CSIndex 数据源
CSIndex 数据源为该代码仓库提供指数指标、历史表现以及预留的成分权重。

## 指标与 Perf
- `csindex_indicator` 以每日频率从 `https://oss-ch.csindex.com.cn/static/html/csindex/public/uploads/file/autofile/indicator/{code}indicator.xls` 提供最近约 20 个交易日的 PE 和股息率；入口为 `market_data.read_indicator_history`。
- `csindex_perf` 以每日频率从 `https://www.csindex.com.cn/csindex-home/perf/index-perf` 提供收盘价、滚动 PE 和成交额；入口为 `market_data.get_index_perf_history`。
- `csindex_closeweight` 预留用于从 `…/closeweight/{code}closeweight.xls` 获取调仓日的成分权重，不会被直接调用。
- `DATA_SOURCES.md` 列出了涵盖的指数示例 `H30269` 和 `000688`；环境变量包括 `CSINDEX_INDICATOR_BASE_URL` 和 `INDEX_PERF_URL`。

## Perf 历史代码
- `_fetch_index_perf_history` 使用 `indexCode`、`startDate` 和 `endDate` 调用 `INDEX_PERF_URL`，然后将 `tradeDate` 映射为 `date`，将 `peg` 映射为 `rolling_pe`，将 `close` 映射为 `close`，将 `tradingValue` 映射为 `trading_value`。
- `load_index_perf_history` 缓存完整历史，在数据未过期时返回缓存数据，并使用 `get_index_base_date(index_code) or 19900101` 填充缓存最小值之前和缓存最大值之后的缺失片段。
- `get_index_perf_history(index_code, start_date=None, end_date=None, years=10)` 优先使用完整的本地缓存，并按 `start_date`、`years` 或 `end_date` 进行筛选。
- `config/network.py` 通过 `_env_str("INDEX_PERF_URL", _DEFAULT_INDEX_PERF_URL)` 设置 `INDEX_PERF_URL`，而 `data_sources.py` 将 `INDEX_PERF_URL` 定义为 `https://www.csindex.com.cn/csindex-home/perf/index-perf`。

## API 字段
- 观察到的 perf 响应键包括 `tradeDate`、`indexCode`、`indexNameCnAll`、`indexNameCn`、`indexNameEnAll`、`indexNameEn`、`open`、`high`、`low`、`close`、`change`、`changePct`、`tradingVol`、`tradingValue`、`consNumber` 和 `peg`；未观察到 PB 字段。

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