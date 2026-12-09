# AppropriateTable
AppropriateTable is a zhi2-web-admin table component used by plan and plan-change detail pages for IDs and delete endpoints.
## Detail ID
- On 2026-12-07, AppropriateTable.vue was changed to add a detailIdKey prop defaulting to fundPlanDetailId.
- The prop is used for the zs-table row key, selection ID mapping, and delete ID lookup instead of hardcoded planDetailId, with early return for falsy single IDs or empty ID arrays.
## Delete URL
- AppropriateTable.vue was changed to make the delete URL configurable so planChange uses /prefund/changedetail/delete instead of the hardcoded delJhdetail endpoint to /prefund/planDetail/delete, avoiding wrong-endpoint soft deletion of a colliding row.
- planChange/detail.vue passes detailIdKey: 'fundPlanChangeDetailId' and deleteUrl: '/prefund/changedetail/delete'.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "view_component",
  "name": "appropriate_table",
  "source_extraction_id": "e89af3197010451c82e4f951e0c5fd15",
  "version": 1,
  "memory_type": "entities"
}
-->