# Dota2Helper Chinese Name Table Wipe
The Dota2Helper database lost its original 3710 Chinese names when `upsert_names` ran a full DELETE instead of a merge.

## Root Cause
- `upsert_names` used full DELETE semantics, removing 127 original Chinese hero names (category `hero`) and 3583 name entries (category `name`) from the database.
- The `.bad` backup database still held the original names, confirming the wipe had occurred.
- After the wipe, `name_map` contained only ability and item id mappings, with no Chinese hero names left.

## Fix
- Replaced the full-delete behavior in `refresh_hero_builds` with `merge_names` semantics so refreshes cannot wipe the name table again.
- Restored names from backup to a total of 7440 entries: 3710 original plus 3730 id mappings.
- Updated the GUI dropdown to read Chinese names from the `hero` category; `to_zh('Anti-Mage')` correctly returns `敌法师`, and the console mojibake was only an encoding artifact.

## Project Context
- Project: Dota2Helper at D:/plan/dota2-helper/, chain_id Dota2HelperHeroBuild.

<!-- MEMORY_FIELDS
{
  "category": "defect_fix",
  "name": "dota2helper_names_wipe",
  "source_extraction_id": "1168a8e0e0cc415f904e49a4bbf28ac3",
  "version": 1,
  "memory_type": "entities"
}
-->