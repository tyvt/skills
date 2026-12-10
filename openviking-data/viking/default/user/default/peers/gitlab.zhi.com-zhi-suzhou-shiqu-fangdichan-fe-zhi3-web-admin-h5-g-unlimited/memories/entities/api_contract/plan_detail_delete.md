
# 方案详情删除
预付方案详情删除流程使用 delJhdetail 将资金方案详情 ID 提交到 /prefund/planDetail/delete。

## 前端流程
- AppropriateTable.vue 使用 row-key planDetailId；handleSelectionChange 映射 item.planDetailId；handleDelete 调用 delJhdetail(row.planDetailId || this.ids)。
- AppropriateTable.vue 被 plan/detail.vue 和 planChange/detail.vue 使用。
- PlanDetailsTable.vue 使用 row-key detailId、primaryKey detailId，映射 item.detailId，并调用 delJhdetail(row.detailId || this.ids)。
- delJhdetail(planDetailId) 将 POST 数据设为 Array.isArray(planDetailId) ? planDetailId : [planDetailId].

## 数据模型
- T_JG_FUND_PLAN_DETAIL 的主键是 PLAN_DETAIL_ID。
- 该表还包含 FUND_PLAN_ID, BUILDING_ID, BUILDING_NO, DELIVER_TYPE, VERSION_ID, NODE_DATE1 through NODE_DATE12, CREATE_USER, CREATE_TIME, UPDATE_USER, UPDATE_TIME, RECORD_USER, RECORD_TIME, THE_STATE, BIZ_STATE, APPROVE_STATE, DEPT_ID, REMARK, EXTERNAL_ID, 和 RECORD_DATE。

## 历史
- 提交 98151e3f4 将 /prefund/planDetail/delete 的数据从 { fundPlanDetailIds: Array.isArray(planDetailId) ? planDetailId : [planDetailId] } 改为裸数组。
- 更早的提交 20b8d8bc7 曾将其从裸数组改为 { fundPlanDetailIds: Array.isArray(planDetailId) ? planDetailId : [planDetailId] }.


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