---
decision_id: estate-manage/zhi2-maintenance-7e22a505
source_repo: estate-manage/zhi2-maintenance
commit_sha: 7e22a505862219efa7a0389bc8598c5c6e4a7b89
created: 2026-07-08
dedup_key: d472c1cbb186b566
---

# feat(workorder): 添加维修申请表单状态字段并优化工单状态计算逻辑



- 在RepairAppDetailDto和RepairAppListDto中新增maintenanceApplyBizState字段
- 修改RepairAppInternalController批量查询维修申请时同时获取bizState信息
- 更新工单状态计算方法computeRepairOrderStatus，增加维修申请备案状态判断
- 优化工作流服务实现，将私有方法改为公共接口方法
- 修复工单详情页面中维修申请状态展示逻辑


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->