# Fund Data Cache
The fund data cache is the local storage and validation workflow for the repository's index-investment data.

## Sync Workflow
- `DATA_SOURCES.md` says first or daily online updates run `python sync_data_cache.py`.
- Sync retries each data item once, continues processing other indices, lists failures at the end, and returns nonzero status if any item is missing.
- `python sync_data_cache.py --check-local` checks only the current cache without network access, through the same data-reading functions used by reports/evaluations; it checks CSIndex, government bond, ChiNext, and US data.
- `--check-local` validates through formal data readers, and the command's listed missing items are authoritative.

## Cache Rules
- CSIndex `code` is a six-digit index code.
- Empty cache files are not acceptable; caches must contain corresponding data rows.
- ChiNext and US files are read by the functions used by the sync entry, and missing items cause `--check-local` to print paths.

## CN Cache
- `cache/cn/index_perf_<code>.csv` fields are `date`, `close`, `rolling_pe`, and `trading_value`.
- `cache/cn/indicator_<code>.csv` fields are `date`, `pe`, and `dividend_yield`; total-return indices have no such file.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "software_component",
  "name": "fund_data_cache",
  "source_extraction_id": "132a0f23e2c143c39917756a077c8ac8",
  "version": 1,
  "memory_type": "entities"
}
-->