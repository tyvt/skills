---
decision_id: -2-0/zhi2-web-admin-db5e2236-config
source_repo: 园区物管2.0/zhi2-web-admin
commit_sha: db5e223672b4d5797d2f8b65a6c5548e928ff2c8
created: 2026-01-08
dedup_key: config:7d7f24346e573444
memory_type: config
---

# refactor(表格组件): 统一表格列配置为计算属性



将多个组件中直接写在模板中的表格列配置提取为计算属性，使用v-for动态渲染，提高代码可维护性和复用性

修改涉及多个视图组件中的表格列配置，包括商业销售许可、自治公示、二手房交易等模块

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->