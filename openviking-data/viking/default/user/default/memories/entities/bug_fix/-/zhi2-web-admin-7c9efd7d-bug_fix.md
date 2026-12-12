---
decision_id: -/zhi2-web-admin-7c9efd7d-bug_fix
source_repo: 宜兴公共收益/zhi2-web-admin
commit_sha: 7c9efd7d10981a4c3f3bdce93ab5121c8e93560a
created: 2025-12-18
dedup_key: bug_fix:50507786be697dc7
memory_type: bug_fix
---

# fix(property): 修复二维码生成和房屋列表获取问题



修复二维码生成时直接使用canvas元素获取dataURL，避免不必要的图片加载过程
修复房屋列表获取时未检查$refs.houseTable是否存在的问题

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->