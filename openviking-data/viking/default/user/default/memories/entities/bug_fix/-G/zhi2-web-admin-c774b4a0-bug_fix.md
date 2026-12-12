---
decision_id: -G/zhi2-web-admin-c774b4a0-bug_fix
source_repo: 苏住房G/zhi2-web-admin
commit_sha: c774b4a0c6258c7510bb4805158e1b38e4421bc7
created: 2026-09-24
dedup_key: bug_fix:fa220b8d00ebed52
memory_type: bug_fix
---

# fix: 统一首页 canonical 路径，避免侧栏重复打开首页标签



将 /index/home 等别名归一到 /index，并扩展动态路由剥离与 E2E 覆盖。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->