# Fund Index Configuration
The fund index configuration defines tracked indices and selection behavior in `config/indices.py`.

## Indices
- Dividend price indices are `H30269` 中证红利低波动, `000922` 中证红利, and `930955` 红利低波100; total-return counterparts are `H20269`, `H00922`, and `H20955` via `get_dividend_total_return_code`.
- `KC50_INDEX` is `000688` 科创50 and `CYB_INDEX` is `399006` 创业板指.
- `NDX_INDEX` is `NDX` 纳斯达克100 with market data starting 2010-01-01; `SPX_INDEX` is `SPX` 标普500 with market data starting 2013-01-01.
- `CN_BROAD_INDICES` is 科创50; `US_INDEX_KEYS` is `("ndx", "spx")`.

## Selection
- `select_indices(codes=None)` returns all `INDICES` when no codes are given, otherwise returns known entries in the requested order and raises `ValueError` for unknown codes.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "software_component",
  "name": "fund_index_configuration",
  "source_extraction_id": "132a0f23e2c143c39917756a077c8ac8",
  "version": 1,
  "memory_type": "entities"
}
-->