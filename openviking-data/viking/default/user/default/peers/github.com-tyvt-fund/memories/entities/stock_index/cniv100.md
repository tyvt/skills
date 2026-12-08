# 价值100 (CNIV100)
价值100 is a CNI (国证) stock index with code 980081 and English name CNIV100.

## Identity
- Index code: 980081; Chinese name: 价值100; English name: CNIV100.
- Belongs to the 国证 CNI index system, not the 中证 CSI system.

## Price data
- The CNIndex official endpoint `getIndexDailyDataWithDataFormat?indexCode=980081` returns 3381 daily rows through 2026-12-04.
- Available fields are price-only: timestamp, current, high, open, low, close, chg, percent, amount, volume, avg.

## Valuation data
- No PE or dividend-yield valuation API exists on the CNIndex site; earlier guessed paths such as `hq.cnindex.com.cn/api/v1/...` were wrong.
- 中证 indicator.xls covers only CSI indexes, and the local DuckDB table `cn_index_indicator` has no 980081 row.
- Eastmoney push2/push2his was unreachable in this environment even for known index 000922, so this is not specific to 980081.
- Eastmoney fields f162/f167/f173 are stock-level valuation fields; index-level dividend yield/PE are not provided there.
- 980081 was deferred on 2026-12-05 because its dividend-yield/PE history could not be obtained, and this still held on 2026-12-07.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "stock_index",
  "name": "cniv100",
  "source_extraction_id": "e136ad03ce204df4a360d5e2e469f6e7",
  "version": 1,
  "memory_type": "entities"
}
-->