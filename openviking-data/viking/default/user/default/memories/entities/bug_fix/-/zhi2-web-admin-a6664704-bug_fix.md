---
decision_id: -/zhi2-web-admin-a6664704-bug_fix
source_repo: 江阴公共收益/zhi2-web-admin
commit_sha: a666470448fabd07b0912882c35fb57e2a8f0961
created: 2026-02-11
dedup_key: bug_fix:03e52851a62a636f
memory_type: bug_fix
---

# fix: 修复请求URL中缺少ID参数的问题



修改getDetail和getList方法中的请求URL，添加动态ID参数以确保正确获取指定数据

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->