---
decision_id: estate-manage/common-framework-8474b9e0-bug_fix
source_repo: estate-manage/common-framework
commit_sha: 8474b9e0af12230415c55b189b0f4a2032ea06b1
created: 2026-06-01
dedup_key: bug_fix:d64a12bd30337a4a
memory_type: bug_fix
---

# fix(maintenance): 修复房屋信息获取逻辑



- 使用houseCode替换externalId作为房屋标识符
- 优化空值检查逻辑，提高代码可读性
- 确保请求参数设置正确的房屋ID值

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->