# Plan Detail Delete
The prefund plan detail delete flow uses delJhdetail to post fund plan detail IDs to /prefund/planDetail/delete.

## Frontend Flow
- AppropriateTable.vue uses row-key planDetailId; handleSelectionChange maps item.planDetailId; handleDelete calls delJhdetail(row.planDetailId || this.ids).
- AppropriateTable.vue is used by plan/detail.vue and planChange/detail.vue.
- PlanDetailsTable.vue uses row-key detailId, primaryKey detailId, maps item.detailId, and calls delJhdetail(row.detailId || this.ids).
- delJhdetail(planDetailId) sets POST data to Array.isArray(planDetailId) ? planDetailId : [planDetailId].

## Data Model
- T_JG_FUND_PLAN_DETAIL primary key is PLAN_DETAIL_ID.
- The table also contains FUND_PLAN_ID, BUILDING_ID, BUILDING_NO, DELIVER_TYPE, VERSION_ID, NODE_DATE1 through NODE_DATE12, CREATE_USER, CREATE_TIME, UPDATE_USER, UPDATE_TIME, RECORD_USER, RECORD_TIME, THE_STATE, BIZ_STATE, APPROVE_STATE, DEPT_ID, REMARK, EXTERNAL_ID, and RECORD_DATE.

## History
- Commit 98151e3f4 changed /prefund/planDetail/delete from data { fundPlanDetailIds: Array.isArray(planDetailId) ? planDetailId : [planDetailId] } to a bare array.
- Earlier commit 20b8d8bc7 had changed it from a bare array to { fundPlanDetailIds: Array.isArray(planDetailId) ? planDetailId : [planDetailId] }.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "api_contract",
  "name": "plan_detail_delete",
  "source_extraction_id": "8267b81602ee40e1830f18083d94b6ac",
  "version": 1,
  "memory_type": "entities"
}
-->