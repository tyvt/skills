# AppropriateTable（实体记录）


# AppropriateTable
AppropriateTable 是 zhi2-web-admin 的表格组件，供方案与方案变更详情页用于 ID 和删除接口。
## 详情 ID
- 2026-12-07，AppropriateTable.vue 被修改，新增 detailIdKey prop，默认值为 fundPlanDetailId。
- 该 prop 用于 zs-table 的行键、选择 ID 映射和删除 ID 查找，取代硬编码的 planDetailId；当单个 ID 为假值或 ID 数组为空时提前返回。
## 删除 URL
- AppropriateTable.vue 被修改，使删除 URL 可配置，从而 planChange 使用 /prefund/changedetail/delete，而不是硬编码的 delJhdetail 端点 /prefund/planDetail/delete，避免对冲突行发生错误端点的软删除。
- planChange/detail.vue 传入 detailIdKey: 'fundPlanChangeDetailId' 和 deleteUrl: '/prefund/changedetail/delete'。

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