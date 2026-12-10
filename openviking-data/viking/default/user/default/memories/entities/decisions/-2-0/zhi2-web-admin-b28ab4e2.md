---
decision_id: -2-0/zhi2-web-admin-b28ab4e2
source_repo: 产品2.0/zhi2-web-admin
commit_sha: b28ab4e2e3ca8c08cbbd14c1f3e91d1f5c0c9859
created: 2026-01-19
dedup_key: bb0bb1e320c3ec5d
---

# refactor(权限管理): 移除permsMixins中的extraPerms并迁移至OperationBtnGroup组件



将extraPerms从全局mixins移除，改为通过props传递给OperationBtnGroup组件
在evaluationRepair和evaluationAppeal视图中实现extraPerms计算属性

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->