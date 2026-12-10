---
decision_id: -2-0/zhi2-web-admin-3a0fa752
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 3a0fa7522eecfd260e5d4020a72252f7d013ec3d
created: 2025-11-20
dedup_key: 460e6f7230b52df2
---

# refactor(table): 将表格列的index属性统一改为function属性

决策背景：命中决策信号 改为。

统一将zs-table-column组件的:index属性改为:function属性，保持代码一致性。修改涉及多个视图文件中的表格列配置。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->