---
decision_id: estate-manage/common-framework-59998091-bug_fix
source_repo: estate-manage/common-framework
commit_sha: 5999809115ea58c39b1b60ff4c82876661e4341f
created: 2026-06-25
dedup_key: bug_fix:1e64214a9aba676d
memory_type: bug_fix
---

# feat(workOrder): 添加工单进度业主可见性控制功能



- 在CategoryListVo中为id和facilityDefinitionId字段添加ToStringSerializer序列化
- 修复部门树构建逻辑，过滤掉上级是73的32类型节点
- 在ProgressVo中新增visibleToOwner字段用于控制业主可见性
- 在WorkOrderAppServiceImpl和WorkOrderServiceImpl中设置进度的业主可见性属性
- 完善工单进度显示逻辑，支持业主端查看相关操作记录


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->