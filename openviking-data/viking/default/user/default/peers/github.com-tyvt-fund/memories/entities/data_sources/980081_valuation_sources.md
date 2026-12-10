# 980081 Valuation Data Source Findings（记录）
These findings come from a 2026-12-07 investigation in `D:\repository\fund` into obtaining per-index P/E and dividend-yield data for index 980081.

## Working Sources
- Eastmoney search API works and confirms `0.980081` as the correct quote ID for 价值100.
- akshare 1.18.74 exposes `stock_zh_index_value_csindex`, which returns 20 rows of P/E and dividend-yield history for CSI indices H30269 (CSI Dividend Low Volatility) and 000922 (CSI Dividend).
- CNIndex `getIndexDailyData` returns full daily price history for 980081 (indexEName `CNIV100`) back to 2013-01-01, but no per-index valuation.

## Blocked Or Missing Sources
- Eastmoney push2/push2his quote APIs return empty responses for every index (including 000001) even with full browser headers and a ut token; bare domains return 404, so the endpoint is blocked in this environment rather than missing data.
- `stock_zh_index_value_csindex` returns HTTP 404 for 980081 because it is a CNIndex (国证) index outside CSI coverage.
- akshare 1.18.74 has no `index_value_hist_funddb` attribute.
- CNIndex valuation pages/APIs return 404 for 980081; the homepage P/E(static)/P/E(TTM)/P/B columns are industry P/E (证监会/国证行业市盈率), not per-index valuation.
- legulegu (乌龟量化), guorn, and Eastmoney datacenter valuation report endpoints all return 404 or report-configuration errors.

## Outcome
- No tested free source provides per-index P/E or dividend yield for 980081; only price history is directly available, plus third-party reported valuation snapshots.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "data_sources",
  "name": "980081_valuation_sources",
  "source_extraction_id": "318fecae89714982a0d9f47d80b487aa",
  "version": 1,
  "memory_type": "entities"
}
-->