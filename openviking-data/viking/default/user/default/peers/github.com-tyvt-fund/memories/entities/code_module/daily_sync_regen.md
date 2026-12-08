# daily_sync_and_regen.py
daily_sync_and_regen.py is the fund repository daily synchronization and regeneration script.

## Advice Export
- At `daily_sync_and_regen.py:115-125` it called the old `export_advice_sqlite.py` export, and failure only produced a warning.
- The inline-data plan required deleting that old export call.

## Cleanup
- If `export_advice_sqlite.py` were reused, its DB write, wasm copy, and engine copy steps had to be removed.
- If it were not reused, `export_advice_sqlite.py` was to be deleted.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_module",
  "name": "daily_sync_regen",
  "source_extraction_id": "5f929588a4984ffe9767b741e3aaa2bf",
  "version": 1,
  "memory_type": "entities"
}
-->