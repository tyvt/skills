# user store（实体记录）
The user store persists session and selected-project state for the property handheld H5 app.

## Persistence
- The user store persists to uni storage key `user` via `$subscribe`.
- The `last-selected-projects` key is associated with selected-project state.

## Scope
- The store covers session state and selected-project state for the property handheld H5 app.

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "user_store",
  "source_extraction_id": "eb40d64555464553b511e1aa0731ae5f",
  "version": 1,
  "memory_type": "entities"
}
-->