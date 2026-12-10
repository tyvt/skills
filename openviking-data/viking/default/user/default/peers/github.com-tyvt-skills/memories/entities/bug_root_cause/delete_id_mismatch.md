# delete id mismatch（实体记录）


# delete_id_mismatch

技术记忆（delete_id_mismatch）。

# Delete ID Mismatch
In planChange, deletion sends `[null]` because the selected row ID field does not match the backend field, so the row remains.

## Root Cause
- `AppropriateTable.vue` reads `planDetailId` from the selected row.
- The backend returns `fundPlanDetailId` instead.
- The delete operation therefore sends `[null]` and does not remove the row.

## Code Location
- `src/views/supervision/unblock/planChange/detail.vue:92` binds `<AppropriateTable>` with `v-bind="planChangeTableApis"`.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "bug_root_cause",
  "name": "delete_id_mismatch",
  "source_extraction_id": "dcb8fa0b6b8042968028f6322cb50683",
  "version": 1,
  "memory_type": "entities"
}
-->