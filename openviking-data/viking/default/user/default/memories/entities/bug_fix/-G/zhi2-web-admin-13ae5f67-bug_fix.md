---
decision_id: -G/zhi2-web-admin-13ae5f67-bug_fix
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 13ae5f674a1bfd2c9a2ee86d4e09d14b9757de17
created: 2026-09-24
dedup_key: bug_fix:03350c635d21587a
memory_type: bug_fix
---

# fix(home): 超级管理员 terminalType 为空时结束首页 loading



GetInfo 不返回 terminalType 的 G 端账号在 roles 就绪后分流至 v2，避免永久转圈。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->