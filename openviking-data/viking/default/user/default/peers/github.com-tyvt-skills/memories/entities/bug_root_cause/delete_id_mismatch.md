# Delete ID Mismatch（记录）
In planChange, deletion sends `[null]` because the selected row ID field does not match the backend field, so the row remains.

## Root Cause
- `AppropriateTable.vue` reads `planDetailId` from the selected row.
- The backend returns `fundPlanDetailId` instead.
- The delete operation therefore sends `[null]` and does not remove the row.

## Code Location
- `src/views/supervision/unblock/planChange/detail.vue:92` binds `<AppropriateTable>` with `v-bind="planChangeTableApis"`.


<!-- MEMORY_FIELDS
{
  "category": "bug_root_cause",
  "name": "delete_id_mismatch",
  "source_extraction_id": "3278ed5e7ced499980e0c7bf55374399",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->