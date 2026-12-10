---
decision_id: -G/zhi2-web-admin-d40d26e9
source_repo: 惠山二期G/zhi2-web-admin
commit_sha: d40d26e9746a82bb111caa6dfda668d0b0d3b16d
created: 2026-11-11
dedup_key: 89f792b08745b38b
---

# refactor(permission): 调整表决结果展示权限逻辑为管理员可见



- 统一调整多个决策详情页中表决结果的显示条件，改为仅管理员可见
- 删除 DecisionRangeTable 内部基于角色的权限判定，改由外部传入 showVoteResult 属性控制
- 在多个组件中引入并使用 resultViewPermissionMixins，实现纯前端的管理员身份判断
- 明确区分表决结果列表列的权限判断与图表展示权限，避免权限控制混用导致显示异常
- 通过 isAdmin 计算属性替代原有的 canViewResult 标志，提升权限判断一致性和可维护性

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->