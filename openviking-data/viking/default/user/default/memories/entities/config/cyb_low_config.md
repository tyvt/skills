# cyb low config（实体记录）
Investment push configuration controlling the 创业板指 (399006) buy low filter window.

## Current Settings
- `config/cyb.py:28` `CYB_BUY_LOW_LOOKBACK_DAYS` currently defaults to 30 days, changed from 90.
- `above_low` remains 6%, and the environment override name is unchanged.

## Ownership
- Project: investment push.

<!-- MEMORY_FIELDS
{
  "category": "config",
  "name": "cyb_low_config",
  "source_extraction_id": "620985e91c96493da70874475b933199",
  "version": 1,
  "memory_type": "entities"
}
-->