---
decision_id: -G/zhi2-web-admin-44332162-bug_fix
source_repo: 惠山二期G/zhi2-web-admin
commit_sha: 44332162a96e5a67f0429f27bee91ed99ed0cc1a
created: 2025-12-12
dedup_key: bug_fix:7c94f23c08c33d2e
memory_type: bug_fix
---

# fix(table): 修复删除按钮在未选择行时未禁用的问题



当未选择表格行时，删除按钮应禁用以防止误操作。此次修改添加了disabled属性判断，当selection长度为0时禁用按钮。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->