---
decision_id: -/zhi2-web-admin-d4ee46bc-bug_fix
source_repo: 江阴公共收益/zhi2-web-admin
commit_sha: d4ee46bc909dc4681a3221fce0f6aafc59746345
created: 2026-03-02
dedup_key: bug_fix:109725e929ccc383
memory_type: bug_fix
---

# fix(路由匹配): 修复路径匹配可能返回null的问题



当路由路径不匹配正则表达式时，直接访问匹配结果会导致错误。现在添加null检查并设置默认值'/'，避免潜在的错误。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->