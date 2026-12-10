---
decision_id: -2-0/zhi2-web-admin-0cd70608
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 0cd70608a051477de9267bcc0e1cb57685a34012
created: 2025-12-09
dedup_key: 63af848e419aac70
---

# refactor(property/bill): 使用枚举优化路由路径生成



将硬编码的路由路径改为基于FILE_PATH枚举动态生成，提高代码可维护性
移除不再使用的routeName计算属性

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->