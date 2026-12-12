---
decision_id: -2-0/zhi2-web-admin-3925d939-bug_fix
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 3925d939f02fd8b4c112fba7222f68bcb5d62b1a
created: 2026-01-20
dedup_key: bug_fix:89b886d099d6cd4c
memory_type: bug_fix
---

# refactor(全局): 重构表单模式处理逻辑并优化样式



将分散在各组件中的formMode计算属性统一移至main.js的Vue.mixin中
移除多个组件中重复的router导入和formMode计算属性
调整表单禁用状态的样式规则作用域至.is-disabled-form类下
修复部分组件中文件路径引用错误问题

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->