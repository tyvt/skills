# CSI All Share Free Cash Flow Index (932365)（记录）
The CSI All Share Free Cash Flow Index (中证全指自由现金流指数, short name 中证现金流 / CSI Cash Flow) is a CSI-published free-cash-flow stock index, code 932365.

## Identity
- Index code 932365; English name "CSI All Share Free Cash Flow Index", short name "CSI Cash Flow".
- Belongs to the CSI (中证) index system, distinct from the CNI (国证) 980092 free-cash-flow index.

## Valuation Data Availability
- akshare 1.18.74 `stock_zh_index_value_csindex('932365')` returns 20 rows (2026-11-09 to 2026-12-04) of valuation data.
- Source is the CSI official indicator.xls at `https://oss-ch.csindex.com.cn/static/html/csindex/public/uploads/file/autofile/indicator/{symbol}indicator.xls`.
- Fields: PE1 and PE2 (two PE algorithms), dividend-yield1 and dividend-yield2 (two dividend-yield algorithms); no PB field.
- Latest row 2026-12-04: PE1 12.89, PE2 12.31, dividend-yield1 4.26, dividend-yield2 4.12.

## Data Caveats And Open Issues
- indicator.xls has only PE1/PE2 and dividend-yield1/2, no PB, and retains only a rolling ~20 trading days.
- Guessed CSI web API endpoints `/csindex-home/index/indexValuation` and `/csindex-home/indices/indexValuation` both returned HTTP 404.
- Inspecting the 932365 detail page via agent-browser timed out after 25000 ms; PB and longer history remain unresolved for backtesting.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "stock_index",
  "name": "csi_cash_flow_932365",
  "source_extraction_id": "446947fd1a8d4cd1bc8e14e49809afbb",
  "version": 1,
  "memory_type": "entities"
}
-->