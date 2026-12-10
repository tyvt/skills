# 摘要
# Plan Detail Delete
The prefund plan detail delete flow posts fund plan detail IDs to `/prefund/planDetail/delete` through `delJhdetail`.

## Frontend Flow
- Uses `row-key planDetailId`.
- `handleSelectionChange` maps `item.planDetailId`.
- `handleDelete` calls `delJhdetail(row.planDetailId || this.ids)`.

## Endpoint and Components
- `delJhdetail` is the function that submits the IDs.
- The endpoint is `/prefund/planDetail/delete`.
- `AppropriateTable.vue` is used by `plan/detail.vue` and a truncated `planChange/deta...` path.



（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "code_flow",
  "name": "plan_detail_delete",
  "source_extraction_id": "e21add7b7ff341e4bf29a414675dace2",
  "version": 1,
  "memory_type": "entities"
}
-->