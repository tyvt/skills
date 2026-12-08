# export_advice_sqlite.py
export_advice_sqlite.py is a fund repository helper for exporting advice payload data.

## Payload
- `_build_payload()` at `export_advice_sqlite.py:135-171` produces a by_code-plus-config payload including `baseClose`, `recompute`, and `config`.
- The inline-data plan's `build_inline_payload()` was intended to reuse `_build_payload()` with in-memory backtest sections.

## Output
- The intended inline payload was `{generated_at, schema_version, basis, config}`.
- It was not to read SQLite or old export artifacts.
- It was not to be a direct result of `backtest_html.py`; the sections source and advice-block insertion point had to be grep-verified before implementation.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_module",
  "name": "export_advice_sqlite",
  "source_extraction_id": "5f929588a4984ffe9767b741e3aaa2bf",
  "version": 1,
  "memory_type": "entities"
}
-->