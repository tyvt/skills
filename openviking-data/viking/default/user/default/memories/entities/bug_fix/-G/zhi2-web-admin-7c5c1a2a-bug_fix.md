---
decision_id: -G/zhi2-web-admin-7c5c1a2a-bug_fix
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 7c5c1a2a9573d62d0e499694ade97c205515d4ca
created: 2026-08-10
dedup_key: bug_fix:1896449b938da0ef
memory_type: bug_fix
---

# fix(api): 移除接口路径中重复的 v2.0 前缀



baseURL 已包含 api/v2.0，接口路径不应再写 /v2.0，避免请求 404。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->