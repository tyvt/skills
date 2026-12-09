# OpenDota API Integration Notes
Practical OpenDota API gotchas found while adding hero-build recommendations to Dota2Helper.

## Match Data Fields
- Recent match player objects do not contain `ability_upgrades`; the actual field is `ability_upgrades_arr` with numeric ability IDs.
- The local `abilities` constant has no numeric `id` field, so ability_id-to-slug mapping must come from the dedicated `ability_ids` endpoint.
- The `heroStats` endpoint supplies the 127-hero list used for the dropdown.

## Access and Throttling
- Supplying a User-Agent header resolves the HTTP 403 previously returned by OpenDota.
- Per-hero throttling is required to avoid rate limits; the earlier delay only applied on retries.

## Verified Outcome
- Recommendations served from stored OpenDota tables are tagged `source=opendota_builds`; hero 1 (Anti-Mage) verified with 12 items, 6 skills, and a lane.

<!-- MEMORY_FIELDS
{
  "category": "api_integration",
  "name": "opendota_api_notes",
  "source_extraction_id": "1168a8e0e0cc415f904e49a4bbf28ac3",
  "version": 1,
  "memory_type": "entities"
}
-->