---
decision_id: -G/zhi2-web-admin-682bac27-config
source_repo: 无锡市区G/zhi2-web-admin
commit_sha: 682bac276e268747cf5d679c3e55ec5ca3d2abec
created: 2025-11-27
dedup_key: config:60e615c4fe249cb2
memory_type: config
---

# feat(regulation): 在创建模式下自动加载模板内容



在详情组件中添加created钩子，当处于添加模式时自动从系统配置获取对应类型的模板内容并填充表单

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->