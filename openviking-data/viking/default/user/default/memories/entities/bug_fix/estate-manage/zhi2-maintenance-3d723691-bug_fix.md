---
decision_id: estate-manage/zhi2-maintenance-3d723691-bug_fix
source_repo: estate-manage/zhi2-maintenance
commit_sha: 3d7236915221995237bebd6a4fbfed4d074950b2
created: 2026-07-03
dedup_key: bug_fix:c208996e0796e0e1
memory_type: bug_fix
---

# feat(workOrder): 新增工单状态并实现维修项目状态跟踪



- 在OrderStatus枚举中新增SURVEYED(已踏勘)和REPAIRING(维修中)状态
- 在报修应用DTO中添加hasSurvey和maintenanceProjectState字段
- 实现批量填充报修列表状态信息功能，包括踏勘记录和维修项目状态
- 实现单条填充报修详情状态信息功能
- 添加工单分类图标自动上传功能，在系统启动后异步执行
- 实现设施设备报修状态实时计算逻辑，根据业务状态、踏勘情况和维修项目状态动态确定工单状态
- 在数据库字典表中新增已踏勘和维修中状态的数据记录
- 优化SecurityUtils.getUsername调用方式，移除异常捕获逻辑

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->