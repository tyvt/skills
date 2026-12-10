# 摘要
# Summary
AppropriateTable.vue was changed to make the delete URL configurable, and planChange/detail.vue passed `detailIdKey: 'fundPlanChangeDetailId'` and `deleteUrl: '/prefund/changedetail/delete'` so planChange uses `/prefund/changedetail/delete` instead of the hardcoded `/prefund/planDetail/delete` endpoint.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ===== IDX 290 =====
# AppropriateTable
AppropriateTable is a zhi2-web-admin table component used by plan and plan-change detail pages for IDs and delete endpoints.
## Detail ID
- On 2026-12-07, AppropriateTable.vue was changed to add a detailIdKey prop defaulting to fundPlanDetailId.
- The prop is used for the zs-table row key, selection ID mapping, and delete ID lookup instead of hardcoded planDetailId, with early return for falsy single IDs or empty ID arrays.
## Delete URL
- AppropriateTable.vue was changed to make the delete URL configurable so planChange uses /prefund/changedetail/delete instead of the hardcoded delJhdetail endpoint to /prefund/planDetail/delete, avoiding wrong-endpoint soft deletion of a colliding row.
- planChange/detail.vue passes detailIdKey: 'fundPlanChangeDetailId' and deleteUrl: '/prefund/changedetail/delete'.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "event_name": "appropriate_delete_url",
  "goal": "Record endpoint change",
  "summary": "AppropriateTable.vue was changed to make the delete URL configurable, and planChange/detail.vue passed `detailIdKey: 'fundPlanChangeDetailId'` and `deleteUrl: '/prefund/changedetail/delete'` so planChange uses `/prefund/changedetail/delete` instead of the hardcoded `/prefund/planDetail/delete` endpoint.",
  "ranges": "6-10",
  "source_extraction_id": "eb40d64555464553b511e1aa0731ae5f",
  "version": 1,
  "memory_type": "events"
}
-->