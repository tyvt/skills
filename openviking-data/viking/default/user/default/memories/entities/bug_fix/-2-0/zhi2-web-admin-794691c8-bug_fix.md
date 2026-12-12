---
decision_id: -2-0/zhi2-web-admin-794691c8-bug_fix
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 794691c8318ad1aec6fbeb24ae58b495efa49631
created: 2026-01-20
dedup_key: bug_fix:bb6e9a301c9c3e15
memory_type: bug_fix
---

# fix(信用评估): 修复评估统计数据从错误路径获取的问题



从response.summary获取评估统计数据，而不是response.rows[0]，确保数据来源正确

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->