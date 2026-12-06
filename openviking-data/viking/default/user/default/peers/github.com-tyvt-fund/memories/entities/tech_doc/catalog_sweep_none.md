# Catalog Sweep None Bug
`build_signal_param_catalog()` had a pre-existing failure at `signal_param_catalog.py:151`, where `_sweep(None)` was reached because H30269 had `buy_max_above_low_pct=None`.

## Cause
- The `buy_max_above_low_pct=None` value was already in HEAD and was introduced by the earlier A/B3 change.
- The failure occurred before the newly added 930955 catalog block was reached; that block mirrored 000922 and added exactly five parameters.

## Scope
- `build_signal_param_catalog()` was only self-referenced inside `signal_param_catalog.py` CLI helpers.
- Backtest did not call `build_signal_param_catalog()`, so this bug did not affect the 930955 backtest task.

## Status
- On 2026-12-05, the issue was identified during post-change verification and left unchanged because it was outside the task scope.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "tech_doc",
  "name": "catalog_sweep_none",
  "source_extraction_id": "a5c9590d7d7d4d0dbf4c8b96d6c5ce8e",
  "version": 1,
  "memory_type": "entities"
}
-->