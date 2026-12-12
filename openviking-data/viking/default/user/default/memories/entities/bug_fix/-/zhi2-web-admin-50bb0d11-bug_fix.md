---
decision_id: -/zhi2-web-admin-50bb0d11-bug_fix
source_repo: 宜兴公共收益/zhi2-web-admin
commit_sha: 50bb0d115645ae0b427c649de43524685a0448e3
created: 2025-12-18
dedup_key: bug_fix:58966cb757a6ea3a
memory_type: bug_fix
---

# fix(注册): 使用路由跳转替代直接修改location.href



使用Vue Router的replace方法进行页面跳转，避免页面刷新带来的体验问题

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->