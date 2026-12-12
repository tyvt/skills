---
decision_id: -2-0/zhi2-web-admin-8125bff5-bug_fix
source_repo: 园区物管2.0/zhi2-web-admin
commit_sha: 8125bff505f205a44b62085b6bfbd6b331279e47
created: 2026-01-06
dedup_key: bug_fix:1b5930f0d8e25f92
memory_type: bug_fix
---

# fix(评分验证): 添加评分验证逻辑确保未满分时填写说明



在contentDialog组件中添加validateScore方法，当评分未满分且未填写说明时显示警告并阻止提交。同时在finishScore方法中调用验证逻辑，确保数据完整性。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->