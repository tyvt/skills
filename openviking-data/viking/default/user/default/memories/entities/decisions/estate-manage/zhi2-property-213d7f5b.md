---
decision_id: estate-manage/zhi2-property-213d7f5b
source_repo: estate-manage/zhi2-property
commit_sha: 213d7f5b43343fb5482817421f19beb771390d2c
created: 2026-06-16
dedup_key: c29457f320978054
---

# feat(workOrder): 重构工单服务接口并新增数据传输对象



- 新增 BatchReplyDto、ContentDto、RejectDto、TransferDto 和 UrgeDto 数据传输对象
- 修改控制器方法参数从 RequestParam 改为 RequestBody 接收 DTO 对象
- 更新服务层方法签名以使用新的 DTO 对象进行参数传递
- 移除 OnlinePaySchedule 中的定时任务注解
- 优化操作对象获取逻辑，使用适用对象辅助类替代角色信息获取
- 在工单进度记录中添加业主操作对象常量

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->