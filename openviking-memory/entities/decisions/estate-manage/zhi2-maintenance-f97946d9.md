---
decision_id: estate-manage/zhi2-maintenance-f97946d9
source_repo: estate-manage/zhi2-maintenance
commit_sha: f97946d96a65da511a002b706321c535e63242d5
created: 2026-07-08
dedup_key: bbb16edcd6ee1115
---

# feat(work-order): 新增工单撤回功能和维修分类备注



- 添加WITHDRAWN工单状态用于标识已撤回的工单
- 实现工单撤回功能，将关闭状态改为撤回状态
- 为共用部分、共用设备、共用设施添加默认备注信息
- 在报修应用列表中增加逻辑删除状态字段
- 修改定时任务注释以禁用在线支付任务调度
- 优化工单状态显示逻辑，已删除的工单显示为已撤回
- 更新工单进度描述填充逻辑，支持撤回进度类型


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->