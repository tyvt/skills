# 摘要
# Summary
On 2026-12-07, AppropriateTable.vue was changed to add a `detailIdKey` prop defaulting to `fundPlanDetailId`, used for the zs-table row key, selection ID mapping, and delete ID lookup instead of hardcoded `planDetailId`, with early returns for falsy single IDs or empty ID arrays.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ===== IDX 290 =====
# AppropriateTable
AppropriateTable is a zhi2-web-admin table component used by plan and plan-change detail pages for IDs and delete endpoints.
## Detail ID
- On 2026-12-07, AppropriateTable.vue was changed to add a detailIdKey prop defaulting to fundPlanDetailId.
- The prop is used for the zs-table row key, selection ID mapping, and delete ID lookup instead of hardcoded planDetailId, with early return for falsy single IDs or empty ID arrays....


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "event_name": "appropriate_detail_id",
  "goal": "Record prop change",
  "summary": "On 2026-12-07, AppropriateTable.vue was changed to add a `detailIdKey` prop defaulting to `fundPlanDetailId`, used for the zs-table row key, selection ID mapping, and delete ID lookup instead of hardcoded `planDetailId`, with early returns for falsy single IDs or empty ID arrays.",
  "ranges": "6-8",
  "source_extraction_id": "eb40d64555464553b511e1aa0731ae5f",
  "version": 1,
  "memory_type": "events"
}
-->