---
decision_id: -2-0/zhi2-web-admin-87354741-bug_fix
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 87354741d57fb64ac6645ac2d46222e20d759232
created: 2026-01-14
dedup_key: bug_fix:1a4a8aeabd181569
memory_type: bug_fix
---

# feat(ZsCascader): 添加disableFunction属性支持动态禁用选项



为ZsCascader组件添加disableFunction属性，允许通过函数动态控制选项的禁用状态。同时修复SearchFormItem中region-select组件渲染问题，并更新维修页面使用新的级联选择功能。

主要修改：
1. 在ZsCascader组件中新增disableFunction属性
2. 修复SearchFormItem中region-select组件未正确渲染的问题
3. 更新维修页面的维修对象类别字段为级联选择器并配置禁用功能

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->