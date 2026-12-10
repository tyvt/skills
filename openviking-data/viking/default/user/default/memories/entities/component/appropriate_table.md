# 摘要
# AppropriateTable
AppropriateTable is a zhi2-web-admin table component used by plan and plan-change detail pages for IDs and delete endpoints.

## Purpose
- It supplies the zs-table row key, selection ID mapping, and delete ID lookup for detail pages.
- The `detailIdKey` prop defaults to `fundPlanDetailId`.
- planChange/detail.vue passes `detailIdKey: 'fundPlanChangeDetailId'`.

## Delete Behavior
- The delete URL is configurable.
- planChange uses `/prefund/changedetail/delete` instead of the hardcoded `/prefund/planDetail/delete`.
- The configured endpoint avoids wrong-endpoint soft deletion of a colliding row.
- Empty ID arrays and falsy single IDs cause an early return.


（正文技术细节保留英文。）

<!-- MEMORY_FIELDS
{
  "category": "component",
  "name": "appropriate_table",
  "source_extraction_id": "eb40d64555464553b511e1aa0731ae5f",
  "version": 1,
  "memory_type": "entities"
}
-->